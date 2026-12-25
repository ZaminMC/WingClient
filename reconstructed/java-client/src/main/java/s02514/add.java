package net.badlion.a;
import mc.*;


import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;

public class add extends acY<adQ> {
   public JsonElement serialize(adQ var1) {
      return this.c(var1);
   }
   public JsonElement serialize(Object var1) {
      return this.c((adQ)var1);
   }

   public adQ d(JsonElement var1) {
      return this.i(var1);
   }

   public adQ i(JsonElement var1) {
      return new adQ(var1.getAsString());
   }

   public JsonElement c(adQ var1) {
      return new JsonPrimitive(var1.get());
   }
}
