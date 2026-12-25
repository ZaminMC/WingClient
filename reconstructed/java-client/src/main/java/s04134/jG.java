package net.badlion.a;
import mc.*;


import com.google.gson.JsonObject;

class jG extends Ch {
   public void accept(aCU var1) {
      this.d(var1);
   }
   public void accept(Object var1) {
      this.d((aCU)var1);
   }

   private final jn BR;
   private final aCU BS;
   jG(jn var1, aCU var2) {
      this.BR = var1;
      this.BS = var2;
   }

   public void d(aCU var1) {
      if (this.BS.bry() == null) {
         this.BS.q(new JsonObject());
      }

      db.getInstance().fI().a(new kb(this.BS.bry(), LC.b("Bandana Settings"), LC.b("Bandana Location"), this.BS), true);
   }
}
