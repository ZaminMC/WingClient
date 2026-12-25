package net.badlion.a;
import mc.*;


import com.google.gson.JsonObject;

final class BP extends Ch {
   public void accept(aCU var1) {
      this.d(var1);
   }
   public void accept(Object var1) {
      this.d((aCU)var1);
   }

   private final aCU BS;
   BP(aCU var1) {
      this.BS = var1;
   }

   public void d(aCU var1) {
      if (this.BS.bry() == null) {
         this.BS.q(new JsonObject());
      }

      db.getInstance().fI().a(new kb(this.BS.bry(), LC.b("Location Settings"), LC.b("Face Location"), this.BS), true);
   }
}
