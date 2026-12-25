package net.badlion.a;
import mc.*;


import com.google.gson.JsonObject;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Lt {
   static org.apache.logging.log4j.Logger access$000() {
      return LOGGER;
   }


   private static final Logger LOGGER = LogManager.getLogger(Lt.class);

   public void a(No var1, JsonObject var2) {
      db.jp.l(new Lu(this, var1, var2));
   }

   public void b(String var1, JsonObject var2) {
      db.jp.l(new Lv(this, var1, var2));
   }
}
