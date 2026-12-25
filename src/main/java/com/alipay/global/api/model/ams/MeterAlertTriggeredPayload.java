package com.alipay.global.api.model.ams;

import lombok.Data;

@Data
public class MeterAlertTriggeredPayload {

  /** Identifier of the customer whose usage triggered the alert. */
  private String customerId;

  /** Identifier of the meter tracking usage. */
  private String meterId;

  /** Metered usage reported with the alert. */
  private String value;
}
