package net.badlion.a;
import mc.*;


import com.google.gson.JsonObject;

final class BQ extends Ch {





   private final aCU BS;
   BQ(aCU var1) {
      this.BS = var1;
   }

   public void accept(aCU var1) {
      if (this.BS.bry() == null) {
         this.BS.q(new JsonObject());
      }

      db.getInstance().fI().a(new jZ(this.BS.bry(), LC.b("Shield Settings"), LC.b("Shield Location"), this.BS), true);
   }
}
