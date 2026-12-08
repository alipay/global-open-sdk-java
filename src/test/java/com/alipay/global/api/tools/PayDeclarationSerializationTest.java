package com.alipay.global.api.tools;

import com.alipay.global.api.model.ams.Order;
import com.alipay.global.api.request.ams.pay.AlipayPayRequest;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.Test;
import static org.junit.Assert.*;

public class PayDeclarationSerializationTest {
  @Test public void payUsesStringsAndPreservesCallerState() throws Exception {
    for (Boolean value : new Boolean[] { Boolean.TRUE, Boolean.FALSE, null }) {
      Order order = new Order();
      order.setNeedDeclaration(value);
      order.setSendReceipt(false);
      AlipayPayRequest request = new AlipayPayRequest();
      request.setOrder(order);
      JsonNode json = new ObjectMapper().readTree(JsonUtil.toJson(request));
      if (value == null) assertFalse(json.get("order").has("needDeclaration"));
      else {
        assertTrue(json.get("order").get("needDeclaration").isTextual());
        assertEquals(value.toString(), json.get("order").get("needDeclaration").asText());
      }
      assertEquals(value, order.getNeedDeclaration());
      assertFalse(json.get("order").get("sendReceipt").asBoolean());
      if (value != null) assertTrue(new ObjectMapper().readTree(JsonUtil.toJson(order)).get("needDeclaration").isBoolean());
    }
  }
  @Test public void unrelatedPathsRetainBooleanWireValues() throws Exception {
    Order order = new Order(); order.setNeedDeclaration(false);
    AlipayPayRequest request = new AlipayPayRequest(); request.setOrder(order);
    request.setPath("/ams/api/v1/payments/createPaymentSession");
    assertTrue(new ObjectMapper().readTree(JsonUtil.toJson(request)).get("order").get("needDeclaration").isBoolean());
    request.setPath("/ams/sandbox/api/v1/payments/pay");
    assertEquals("false", new ObjectMapper().readTree(JsonUtil.toJson(request)).get("order").get("needDeclaration").asText());
  }
}
