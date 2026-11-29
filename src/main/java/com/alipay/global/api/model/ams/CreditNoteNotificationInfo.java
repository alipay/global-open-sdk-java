package com.alipay.global.api.model.ams;

import java.util.List;
import lombok.Data;

/** Credit note projection for current lifecycle notifications. */
@Data
public class CreditNoteNotificationInfo {

  /** Antom credit note identifier. */
  private String creditNoteId;

  /**
   * Credit note type: PRE_PAYMENT against an OPEN invoice, or POST_PAYMENT against a PAID invoice.
   */
  private String type;

  /** Credit note state: ISSUED, PROCESSING, REFUNDED, REFUND_FAILED, or VOIDED. */
  private String status;

  /** Total credit amount in minor currency units. */
  private Amount totalAmount;

  /**
   * Saved planned original-method refund for refund-bearing POST_PAYMENT; absent/null for note-only
   * POST_PAYMENT and PRE_PAYMENT. This amount does not prove completion.
   */
  private Amount refundAmount;

  /**
   * Saved refund progress: REFUND_INITIATED, REFUND_SUCCEEDED, or REFUND_FAILED. Absent/null before
   * progress or for note-only notes; PRE_PAYMENT uses NOT_APPLICABLE where represented.
   */
  private String refundStatus;

  /**
   * Saved payment-system refund reference when obtained; absent/null beforehand, for note-only
   * POST_PAYMENT and PRE_PAYMENT. A reference alone does not prove success.
   */
  private String refundId;

  /**
   * Original-method refund routing REFUND. Present when provided at creation; otherwise
   * absent/null.
   */
  private String refundDestination;

  /**
   * Structured reason: DUPLICATE, FRAUDULENT, ORDER_CHANGE, PRODUCT_UNSATISFACTORY,
   * PRICE_ADJUSTMENT, or OTHER.
   */
  private String reason;

  /** Merchant-authored free-text reason; may contain merchant-controlled PII. */
  private String reasonDescription;

  /**
   * Merchant-authored customer-visible credit note PDF note; may contain merchant-controlled PII.
   */
  private String memo;

  /** Effective date as ISO 8601 UTC midnight text. */
  private String effectiveDate;

  /** ISO 8601 timestamp when the credit note was issued. */
  private String issuedAt;

  /** ISO 8601 timestamp when refund was confirmed, present when status is REFUNDED. */
  private String refundedAt;

  /** ISO 8601 timestamp when voided, present when status is VOIDED. */
  private String voidedAt;

  /**
   * ISO 8601 creation timestamp shared by all events for a credit note. Order lifecycle events
   * using outer notify_time.
   */
  private String createdAt;

  /** Credit note line items; [] when none, maximum 100. */
  private List<CreditNoteNotificationItem> items;
}
