package com.alipay.global.api.model.ams;

import lombok.Data;

/** Credit note line item for current lifecycle notifications. */
@Data
public class CreditNoteNotificationItem {

  /** Credit note item business identifier. */
  private String creditNoteItemId;

  /** Line item type: INVOICE_LINE_ITEM or CUSTOM_LINE_ITEM. */
  private String type;

  /** Referenced invoice item ID, present only for INVOICE_LINE_ITEM. */
  private String invoiceItemId;

  /** Line item description; required for CUSTOM_LINE_ITEM. */
  private String description;

  /** Quantity credited, from 1 to 999; present only in quantity mode. */
  private Integer quantity;

  /**
   * Money flow: C credits the customer; D debits the customer. Always populated; service defaults
   * to C at creation. D itemAmount is subtracted from the credit total.
   */
  private String direction;

  /**
   * Unit amount in quantity mode: system-resolved for INVOICE_LINE_ITEM, merchant-supplied for
   * CUSTOM_LINE_ITEM.
   */
  private Amount unitAmount;

  /**
   * Line item amount; quantity mode derives unitAmount times quantity. D items subtract this
   * magnitude from the credit total.
   */
  private Amount itemAmount;
}
