package com.alipay.global.api.model.ams;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;
import java.io.IOException;

/** Serializes legacy quantity strings as native JSON integers. */
public class CreditNoteQuantitySerializer extends JsonSerializer<String> {
  @Override
  public void serialize(String value, JsonGenerator generator, SerializerProvider provider)
      throws IOException {
    try {
      generator.writeNumber(Integer.valueOf(value));
    } catch (NumberFormatException exception) {
      throw JsonMappingException.from(generator, "Quantity must be an integer", exception);
    }
  }
}
