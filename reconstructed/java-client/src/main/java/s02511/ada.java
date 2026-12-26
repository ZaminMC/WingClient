package net.badlion.a;
import mc.*;


import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.util.Locale;

public class ada extends acY<Locale> {





   public Locale d(JsonElement var1) {
      return this.f(var1);
   }

   public Locale f(JsonElement var1) {
      return Locale.forLanguageTag(var1.getAsString());
   }

   public JsonElement serialize(Locale var1) {
      return new JsonPrimitive(var1.toLanguageTag());
   }
}
