package com.alipay.global.api.model.ams;

import lombok.*;

/**
 * Invoice summary object embedded in notifyCreditNote. Provides invoice context and amount
 * breakdown.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class NotifyInvoiceInfo {

  /** The invoice ID adjusted by this credit note. Maximum length: 64 characters. */
  private String invoiceId;

  /**
   * The invoice status at the time of the credit note event. Valid values: OPEN, PAID, VOID,
   * UNCOLLECTIBLE, DRAFT. Maximum length: 32 characters.
   */
  private String invoiceStatus;

  /**
   * The original invoice total amount before any credit notes. Immutable since invoice
   * finalization.
   */
  private Amount originalAmount;

  /** The cumulative amount of all PRE_PAYMENT credit notes applied to this invoice. */
  private Amount prePaymentCreditNotesAmount;

  /**
   * Cumulative non-voided POST_PAYMENT credit note amount, including processing and failed refunds
   * until voided; not the successfully refunded amount. Quoted zero when none.
   */
  private Amount postPaymentCreditNotesAmount;

  /** The current invoice total after all PRE_PAYMENT credit note adjustments. */
  private Amount adjustedAmount;
}
