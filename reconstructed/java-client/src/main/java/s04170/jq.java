package net.badlion.a;
import mc.*;


import com.google.gson.JsonObject;

class jq extends Ch {





   private final jn BR;
   private final aCU BS;
   jq(jn var1, aCU var2) {
      this.BR = var1;
      this.BS = var2;
   }

   public void accept(aCU var1) {
      if (this.BS.bry() == null) {
         this.BS.q(new JsonObject());
      }

      db.getInstance().fI().a(new jZ(this.BS.bry(), LC.b("Bow Settings"), LC.b("Bow Location"), this.BS), true);
   }
}
