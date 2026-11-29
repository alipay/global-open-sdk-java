package com.alipay.global.api.request.ams.notify;

import com.alipay.global.api.model.ams.CreditNoteInfo;
import com.alipay.global.api.model.ams.NotifyInvoiceInfo;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Legacy notification entry. Use {@link AlipayCreditNoteResultNotify} for the current payload
 * contract.
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class AlipayCreditNoteNotify extends AlipayNotify {

  /**
   * Legacy notification ID property. Current delivery notify_id belongs to the outer envelope, not
   * the payload.
   */
  private String notifyId;

  /**
   * The merchant-assigned idempotency key from credit note creation. Same across all lifecycle
   * events for the same credit note. Maximum length: 64 characters.
   */
  private String creditNoteRequestId;

  /**
   * The lifecycle event type. Valid values: CREATED, VOIDED, REFUND_SUCCEEDED, REFUND_FAILED.
   * Maximum length: 32 characters.
   */
  private String creditNoteNotificationType;

  /** The customer ID associated with this credit note. Maximum length: 64 characters. */
  private String customerId;

  /**
   * The full credit note object containing status, amounts, refund details, reason, and line items.
   */
  private CreditNoteInfo creditNote;

  /** The associated invoice summary providing context and full amount breakdown. */
  private NotifyInvoiceInfo invoice;
}
