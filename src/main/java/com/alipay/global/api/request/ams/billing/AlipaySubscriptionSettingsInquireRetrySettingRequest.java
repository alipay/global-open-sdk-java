package com.alipay.global.api.request.ams.billing;

import com.alipay.global.api.request.AlipayRequest;
import com.alipay.global.api.response.ams.billing.AlipaySubscriptionSettingsInquireRetrySettingResponse;
import lombok.*;

/** AlipaySubscriptionSettingsInquireRetrySettingRequest */
@EqualsAndHashCode(callSuper = true)
@Data
public class AlipaySubscriptionSettingsInquireRetrySettingRequest
    extends AlipayRequest<AlipaySubscriptionSettingsInquireRetrySettingResponse> {

  public AlipaySubscriptionSettingsInquireRetrySettingRequest() {
    this.setPath("/ams/api/v1/billing/subscriptionSettings/inquireRetrySetting");
  }

  @Override
  public Class<AlipaySubscriptionSettingsInquireRetrySettingResponse> getResponseClass() {
    return AlipaySubscriptionSettingsInquireRetrySettingResponse.class;
  }
}
