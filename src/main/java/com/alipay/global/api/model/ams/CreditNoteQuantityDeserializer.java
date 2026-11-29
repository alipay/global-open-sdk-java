package com.alipay.global.api.model.ams;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonMappingException;
import java.io.IOException;

/** Reads integer quantities while preserving the legacy string property. */
public class CreditNoteQuantityDeserializer extends JsonDeserializer<String> {
  @Override
  public String deserialize(JsonParser parser, DeserializationContext context) throws IOException {
    if (parser.hasToken(JsonToken.VALUE_NUMBER_INT)) {
      return Integer.toString(parser.getIntValue());
    }
    if (parser.hasToken(JsonToken.VALUE_STRING)) {
      String value = parser.getText();
      try {
        Integer.valueOf(value);
        return value;
      } catch (NumberFormatException exception) {
        throw JsonMappingException.from(parser, "Quantity must be an integer", exception);
      }
    }
    if (parser.hasToken(JsonToken.VALUE_NULL)) {
      return null;
    }
    throw JsonMappingException.from(parser, "Quantity must be an integer or an integer string");
  }
}
