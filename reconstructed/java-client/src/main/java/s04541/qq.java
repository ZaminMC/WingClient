package net.badlion.a;
import mc.*;


class qq implements At.a {
   private final qp Lt;
   private final net.badlion.clientcommon.util.cx Ls;
   qq(qp var1, net.badlion.clientcommon.util.cx var2) {
      this.Lt = var1;
      this.Ls = var2;
   }

   @Override
   public void onClick() {
      if (this.Ls != null) {
         this.Ls.update(qp.a(this.Lt));
      }

      this.Lt.close(true);
   }
}
