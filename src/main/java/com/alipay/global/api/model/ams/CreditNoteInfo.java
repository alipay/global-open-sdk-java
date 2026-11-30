package com.alipay.global.api.model.ams;

import java.util.List;
import lombok.*;

/**
 * Full credit note object for notifyCreditNote. Contains status, amounts, refund details, and line
 * items.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreditNoteInfo {

  /** The credit note ID. Maximum length: 64 characters. */
  private String creditNoteId;

  /**
   * The credit note type. Valid values: POST_PAYMENT, PRE_PAYMENT. Maximum length: 32 characters.
   */
  private String type;

  /**
   * The current status. Valid values: ISSUED, PROCESSING, REFUNDED, REFUND_FAILED, VOIDED. Maximum
   * length: 32 characters.
   */
  private String status;

  /** The total credit note amount. */
  private Amount totalAmount;

  /**
   * Saved planned original-method refund amount for refund-bearing POST_PAYMENT. Absent/null for
   * note-only POST_PAYMENT and PRE_PAYMENT. Does not prove completion.
   */
  private Amount refundAmount;

  /**
   * Saved progress: REFUND_INITIATED, REFUND_SUCCEEDED, or REFUND_FAILED. Absent/null before
   * progress and for note-only notes. PRE_PAYMENT uses NOT_APPLICABLE where represented.
   */
  private String refundStatus;

  /**
   * Saved payment-system reference when obtained. Absent/null beforehand, for note-only
   * POST_PAYMENT and PRE_PAYMENT. Does not prove refund success.
   */
  private String refundId;

  /** Original-method routing REFUND. Present when supplied at creation; absent/null otherwise. */
  private String refundDestination;

  /**
   * The structured reason code: DUPLICATE, FRAUDULENT, ORDER_CHANGE, PRODUCT_UNSATISFACTORY,
   * PRICE_ADJUSTMENT, or OTHER. Maximum length: 32 characters.
   */
  private String reason;

  /** The free-text description of the reason. Maximum length: 512 characters. */
  private String reasonDescription;

  /** The customer-visible memo shown on the credit note PDF. Maximum length: 512 characters. */
  private String memo;

  /** The effective date of the credit note. ISO 8601 format. Maximum length: 29 characters. */
  private String effectiveDate;

  /** The issuance timestamp. ISO 8601 format. Maximum length: 29 characters. */
  private String issuedAt;

  /**
   * The refund timestamp. Present when status is REFUNDED. ISO 8601 format. Maximum length: 29
   * characters.
   */
  private String refundedAt;

  /**
   * The void timestamp. Present when status is VOIDED. ISO 8601 format. Maximum length: 29
   * characters.
   */
  private String voidedAt;

  /**
   * The creation timestamp in ISO 8601 text. Not a lifecycle event ordering key. Maximum length: 29
   * characters.
   */
  private String createdAt;

  /** The line items. Maximum 100 elements. */
  private List<LineItem> items;
}
