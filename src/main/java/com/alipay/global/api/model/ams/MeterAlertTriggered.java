package com.alipay.global.api.model.ams;

import lombok.Data;

@Data
public class MeterAlertTriggered {

  /** Identifier of the trigger event. */
  private String triggerEventId;

  /** Identifier of the meter alert. */
  private String alertId;

  /** Title of the meter alert. */
  private String title;

  /** Threshold configured for the meter alert. */
  private Long threshold;

  /** ISO 8601 timestamp of the trigger event. */
  private String triggerTime;

  /** Meter data for the trigger event. */
  private MeterAlertTriggeredPayload payload;
}
