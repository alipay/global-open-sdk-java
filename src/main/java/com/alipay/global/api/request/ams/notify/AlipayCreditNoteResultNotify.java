package com.alipay.global.api.request.ams.notify;

import com.alipay.global.api.model.ams.CreditNoteNotificationInfo;
import com.alipay.global.api.model.ams.NotifyInvoiceInfo;
import lombok.Data;
import lombok.EqualsAndHashCode;

/** CREDIT_NOTE_RESULT payload. Delivery notify_id belongs to the outer envelope. */
@Data
@EqualsAndHashCode(callSuper = true)
public class AlipayCreditNoteResultNotify extends AlipayNotify {

  /**
   * Merchant credit note creation request ID shared by all events for a credit note. Deduplicate
   * deliveries using outer notify_id.
   */
  private String creditNoteRequestId;

  /** Lifecycle event: CREATED, VOIDED, REFUND_SUCCEEDED, or REFUND_FAILED. */
  private String creditNoteNotificationType;

  /** Customer ID associated with the credit note. */
  private String customerId;

  /** Credit note notification projection. Detail-only merchant metadata is not included. */
  private CreditNoteNotificationInfo creditNote;

  /** Associated invoice context and cumulative credit note amounts, captured at the event time. */
  private NotifyInvoiceInfo invoice;
}
