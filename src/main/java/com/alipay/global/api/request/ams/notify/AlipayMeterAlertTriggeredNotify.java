package com.alipay.global.api.request.ams.notify;

import com.alipay.global.api.model.ams.MeterAlertTriggered;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class AlipayMeterAlertTriggeredNotify extends AlipayNotify {

  /** Details of the meter alert that triggered this notification. */
  private MeterAlertTriggered alertTriggered;
}
