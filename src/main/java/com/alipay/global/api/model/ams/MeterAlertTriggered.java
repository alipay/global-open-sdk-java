package com.alipay.global.api.model.ams;

import lombok.Data;

@Data
public class MeterAlertTriggered {

  /** Identifier of this alert occurrence. */
  private String triggerEventId;

  /** Identifier of the meter alert. */
  private String alertId;

  /** Title of the meter alert. */
  private String title;

  /** Threshold configured for the meter alert. */
  private Long threshold;

  /** ISO 8601 time when the alert triggered. */
  private String triggerTime;

  /** Customer and meter usage associated with this occurrence. */
  private MeterAlertTriggeredPayload payload;
}
