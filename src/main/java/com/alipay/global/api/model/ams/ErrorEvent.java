package com.alipay.global.api.model.ams;

import lombok.*;

/** ErrorEvent */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ErrorEvent {

  /** The error code. */
  private String errorCode;

  /** The idempotency key. Maximum length: 128 characters. */
  private String idempotencyKey;

  /**
   * The optional original event time in ISO 8601 UTC format with second precision, for example
   * 2026-12-30T06:00:00Z. Omitted if the time is missing or cannot be parsed.
   */
  private String eventTimestamp;

  private EventPayload payload;
}
