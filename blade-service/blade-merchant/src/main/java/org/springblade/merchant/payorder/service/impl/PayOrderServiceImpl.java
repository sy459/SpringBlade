/**
 * Copyright (c) 2018-2028, Chill Zhuang 庄骞 (smallchill@163.com).
 * <p>
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 * <p>
 * http://www.apache.org/licenses/LICENSE-2.0
 * <p>
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package org.springblade.merchant.payorder.service.impl;

import cn.hutool.core.date.DateUtil;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import jdk.nashorn.internal.ir.CallNode;
import org.springblade.core.log.exception.ServiceException;
import org.springblade.core.mp.base.BaseServiceImpl;
import org.springblade.core.tool.api.R;
import org.springblade.merchant.entity.MchApp;
import org.springblade.merchant.entity.MchInfo;
import org.springblade.merchant.entity.PayPassage;
import org.springblade.merchant.model.MchAppConfigContext;
import org.springblade.merchant.model.config.SpringBeansUtil;
import org.springblade.merchant.model.params.NormalMchParams;
import org.springblade.merchant.payorder.channel.IPaymentService;
import org.springblade.merchant.payorder.dto.UnifiedOrder;
import org.springblade.merchant.payorder.entity.PayOrder;
import org.springblade.merchant.payorder.mapper.PayOrderMapper;
import org.springblade.merchant.payorder.rqrs.AbstractRS;
import org.springblade.merchant.payorder.rqrs.msg.ChannelRetMsg;
import org.springblade.merchant.payorder.rqrs.payorder.UnifiedOrderRQ;
import org.springblade.merchant.payorder.rqrs.payorder.UnifiedOrderRS;
import org.springblade.merchant.payorder.service.IPayOrderService;
import org.springblade.merchant.payorder.utils.SeqKit;
import org.springblade.merchant.service.IPayPassageService;
import org.springblade.merchant.tools.AmountUtil;
import org.springblade.merchant.tools.SypayKit;
import org.springblade.oss.constant.CS;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.Date;

/**
 * 服务实现类
 *
 * @author Chill
 */
@Service
public class PayOrderServiceImpl extends BaseServiceImpl<PayOrderMapper, PayOrder> implements IPayOrderService {

	@Autowired
	IPayPassageService payPassageService;

	@Autowired
	ConfigContextQueryService configContextQueryService;

	@Override
	public R pay(UnifiedOrderRQ rq) {
		//1)根据前端传值，判断当前支付具体渠道是啥，用SypayKit工具类中的getPayWayCodeByBarCode()方法获取支付渠道；验证当前支付渠道是否支持
		final UnifiedOrderRQ bizRQ = buildBizRQ(rq);
		//2)判断当前订单号是否存在，存在报错
		//3)获取支付参数 (缓存数据) 和商户信息
		//4)根据支付方式，查询出该商户可用的支付接口
		//5)获取支付接口
		//6)生成支付订单
		//7)调起支付接口（payway 里面有）
		//8)处理返回的渠道信息，并更新订单状态
		//9)统一封装订单数据返回
		return unifiedOrder(bizRQ);
	}

	/**
	 * 统一下单
	 * 1：如果存在则返回订单已经存在
	 * 2：如果不存在则创建新订单
	 * @param bizRQ
	 */
	private R unifiedOrder(UnifiedOrderRQ bizRQ) {
		UnifiedOrderRS rs = null;
		// 判断是否存在，存在则结束
		if (this.getOne(PayOrder.gw()
			.eq(PayOrder::getMchOrderNo, bizRQ.getMchOrderNo())
			.eq(PayOrder::getAppId, bizRQ.getAppId())
			.eq(PayOrder::getMchNo, bizRQ.getMchNo())
		) != null) {
			throw new ServiceException("当前订单已存在");
		}
		//订单不存在创建新订单
		final MchAppConfigContext mchAppConfigContext = configContextQueryService.queryMchInfoAndAppInfo(bizRQ.getMchNo(), bizRQ.getAppId());
		if (mchAppConfigContext == null){
			throw new ServiceException("商户与应用信息不存在");
		}
		final MchApp mchApp = mchAppConfigContext.getMchApp();
		final MchInfo mchInfo = mchAppConfigContext.getMchInfo();
		//4)根据支付方式，查询出该商户可用的支付接口
		final PayPassage mchPayPassage = payPassageService.findMchPayPassage(bizRQ.getMchNo(), bizRQ.getAppId(), bizRQ.getWayCode());
		if (mchPayPassage == null){
			throw new ServiceException("商户支付渠道不存在");
		}
		//获取支付接口
		final IPaymentService paymentService = checkMchWayCodeAndGetService(mchAppConfigContext, mchPayPassage);

		//生成订单
		PayOrder payOrder = genPayOder(bizRQ, mchInfo, mchApp, mchPayPassage);
		this.save(payOrder);
		try {
			//调用支付接口
			rs =(UnifiedOrderRS) paymentService.pay(bizRQ, payOrder, mchAppConfigContext);
			this.processChannelMsg(rs.getChannelRetMsg(),payOrder);
			//处理支付后的逻辑
		} catch (Exception exception) {
			exception.printStackTrace();
		}
		return rsPayOrder(bizRQ,payOrder,rs);
		//支付成功，通知商家
		// mq 发送一个消息
		//商家系统，接收到生产者消息，产生消息的消费

	}

	private R rsPayOrder(UnifiedOrderRQ bizRQ, PayOrder payOrder, UnifiedOrderRS rs) {
		rs.setPayOrderId(payOrder.getPayOrderId());
		rs.setOrderState(payOrder.getStatus());
		rs.setMchOrderNo(payOrder.getMchOrderNo());
		if (payOrder.getStatus() == PayOrder.STATE_FAIL) {
			ChannelRetMsg channelRetMsg = rs.getChannelRetMsg();
			rs.setErrCode(channelRetMsg != null ? channelRetMsg.getChannelErrCode() : null);
			rs.setErrMsg(channelRetMsg != null ? channelRetMsg.getChannelErrMsg() : null);
		}
		return R.data(rs);

	}

	private void processChannelMsg(ChannelRetMsg channelRetMsg, PayOrder payOrder) {
		if (channelRetMsg == null) {
			return;
		}
		// 支付成功的处理
		if (ChannelRetMsg.ChannelState.CONFIRM_SUCCESS == channelRetMsg.getChannelState()) {
			this.updateInitOrder(PayOrder.STATE_SUCCESS,payOrder,channelRetMsg);

		} else if (ChannelRetMsg.ChannelState.CONFIRM_FAIL == channelRetMsg.getChannelState()) {
			// 支付失败
			this.updateInitOrder(PayOrder.STATE_FAIL,payOrder,channelRetMsg);
		} else if (ChannelRetMsg.ChannelState.WAITING == channelRetMsg.getChannelState()
			|| ChannelRetMsg.ChannelState.UNKNOWN == channelRetMsg.getChannelState()
			|| ChannelRetMsg.ChannelState.API_RET_ERROR == channelRetMsg.getChannelState()
		) {
			// 处理中，处理失败，不知道的情况
			this.updateInitOrder(PayOrder.STATE_ING,payOrder,channelRetMsg);
		}else {
			throw  new ServiceException("支付状态异常");
		}
	}

	private void updateInitOrder(int stateSuccess, PayOrder payOrder, ChannelRetMsg channelRetMsg) {
		payOrder.setStatus(stateSuccess);
		payOrder.setChannelOrderNo(channelRetMsg.getChannelOrderId());
		payOrder.setErrCode(channelRetMsg.getChannelErrCode());
		payOrder.setErrMsg(channelRetMsg.getChannelErrMsg());
		boolean ret = this.updateOrder2successOrFail(payOrder, channelRetMsg);
		if (!ret) {
			throw new ServiceException("更新订单异常");
		}
	}

	private boolean updateOrder2successOrFail(PayOrder payOrder, ChannelRetMsg channelRetMsg) {
		if (payOrder.getStatus() == PayOrder.STATE_SUCCESS){
			return updateOrder2success(payOrder,channelRetMsg);
		}else if (payOrder.getStatus() == PayOrder.STATE_FAIL){
			return updateOrder2Fail(payOrder,channelRetMsg);
		}
		return false;
	}

	private boolean updateOrder2Fail(PayOrder payOrder, ChannelRetMsg channelRetMsg) {
		final PayOrder failOrder = new PayOrder();
		failOrder.setStatus(payOrder.getStatus());
		failOrder.setChannelOrderNo(channelRetMsg.getChannelOrderId());
		failOrder.setErrMsg(channelRetMsg.getChannelErrMsg());
		failOrder.setErrCode(channelRetMsg.getChannelErrCode());
		return this.update(failOrder,new LambdaUpdateWrapper<PayOrder>()
			.eq(PayOrder::getPayOrderId,failOrder.getPayOrderId())
			.eq(PayOrder::getStatus,PayOrder.STATE_INIT)
		);
	}

	private boolean updateOrder2success(PayOrder payOrder, ChannelRetMsg channelRetMsg) {
		final PayOrder successOrder = new PayOrder();
		successOrder.setStatus(payOrder.getStatus());
		successOrder.setChannelOrderNo(channelRetMsg.getChannelOrderId());
		successOrder.setSuccessTime(new Date());
		return this.update(successOrder,new LambdaUpdateWrapper<PayOrder>()
			.eq(PayOrder::getPayOrderId,successOrder.getPayOrderId())
			.eq(PayOrder::getStatus,PayOrder.STATE_INIT)
		);
	}

	private PayOrder genPayOder(UnifiedOrderRQ rq, MchInfo mchInfo, MchApp mchApp, PayPassage mchPayPassage) {
		PayOrder payOrder = new PayOrder();
		payOrder.setPayOrderId(SeqKit.genPayOrderId());
		payOrder.setMchNo(mchInfo.getMerchantNo());
		payOrder.setIsvNo(mchInfo.getServerNo());
		payOrder.setMchName(mchInfo.getMerchantName());
		payOrder.setMchType(mchInfo.getType());
		payOrder.setAmount(rq.getAmount());
		payOrder.setMchOrderNo(rq.getMchOrderNo());
		payOrder.setIfCode(mchPayPassage.getIfCode());
		payOrder.setAppId(mchApp.getAppId());
		payOrder.setWayCode(rq.getWayCode());
		payOrder.setBody(rq.getBody());


		// 预下单 提前给个状态
		payOrder.setMchFeeAmount(
			AmountUtil.calPercentageFee(payOrder.getAmount(), BigDecimal.ZERO));
		payOrder.setCurrency(rq.getCurrency());
		payOrder.setStatus(PayOrder.STATE_INIT);
		Date date = new Date();
		// 设置订单过期时间
		if (rq.getExpiredTime() != null) {
			payOrder.setExpiredTime(DateUtil.offsetSecond(date, rq.getExpiredTime()));
		}else{
			// 订单过期时间，一小时过期
			payOrder.setExpiredTime(DateUtil.offsetHour(date, 1));
		}
		payOrder.setCreateTime(date);
		return payOrder;
	}

	/**
	 * 获取支付接口
	 * @param mchAppConfigContext
	 * @param mchPayPassage
	 * @return
	 */
	private IPaymentService checkMchWayCodeAndGetService(
		MchAppConfigContext mchAppConfigContext, PayPassage mchPayPassage) {
		String ifCode = mchPayPassage.getIfCode();
		IPaymentService paymentService = SpringBeansUtil.getBean(ifCode + "PaymentService",IPaymentService.class);

		if (paymentService == null) {
			throw new ServiceException("没有这个支付渠道");
		}
		if (!paymentService.isSupport(mchPayPassage.getWayCode())) {
			throw new ServiceException("该接口不支持该支付方式");
		}
		NormalMchParams mchParams = configContextQueryService.
			queryNormalMchParams(mchAppConfigContext.getMchNo(), mchAppConfigContext.getAppId(), mchPayPassage.getIfCode());
		if (mchParams == null){
			throw new ServiceException("商户支付渠道不存在");
		}
		return paymentService;
	}


	private UnifiedOrderRQ buildBizRQ(UnifiedOrderRQ rq) {
		// 获取前端传过来的支付方式
		String wayCode = rq.getWayCode();
		// 判断是否是自己公司收银台的支付
		if (CS.PAY_WAY_CODE.QR_CASHIER.equals(wayCode)) {
			// 处理收银台支付逻辑
		}
		//如果是自动识别条码
		if(CS.PAY_WAY_CODE.AUTO_BAR.equals(wayCode)){
			//判断是什么类型的支付(如果前端选择的不是具体类型的支付方式，那么获取到的还是自动支付)
			UnifiedOrderRQ bizRQ = rq.buildBizRQ();
			//需要通过条形码信息获取到具体支付的类型
			wayCode = SypayKit.getPayWayCodeByBarCode(bizRQ.getAuthCode());
			rq.setWayCode(wayCode);
		}
		// 判断当前的wayCode 是否已经配置支持
		if(payPassageService.count(PayPassage.gw().eq(PayPassage::getWayCode, wayCode)) <= 0){
			throw new ServiceException("当前支付渠道不支持");
		}
		return rq.buildBizRQ();
	}
}
