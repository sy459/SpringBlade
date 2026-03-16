package org.springblade.merchant.dto;

import lombok.Data;

@Data
public class PayInfoDto {

	private String infoId ;
	private String merchantNo;
	private String remark;
	private String ifCode;
	private int status;
	private IfParams ifParams;


}
