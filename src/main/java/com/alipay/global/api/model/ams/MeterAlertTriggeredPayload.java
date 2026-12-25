package com.alipay.global.api.model.ams;

import lombok.Data;

@Data
public class MeterAlertTriggeredPayload {

  /** Identifier of the customer associated with the alert. */
  private String customerId;

  /** Identifier of the meter associated with the alert. */
  private String meterId;

  /** Meter value reported for the trigger event. */
  private String value;
}
