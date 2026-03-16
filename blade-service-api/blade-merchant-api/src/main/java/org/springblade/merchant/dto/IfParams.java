package org.springblade.merchant.dto;

import lombok.Data;

@Data
public class IfParams {

	private String alipayPublicKey;
	private String appId;
	private String privateKey;
	private int sandbox;
	private String signType;
	private String useCert;

}
