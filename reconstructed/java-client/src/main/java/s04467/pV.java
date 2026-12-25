package net.badlion.a;
import mc.*;


class pV implements At.a {
   private final pL KM;
   private final aeR KQ;
   private final aHW KN;
   pV(pL var1, aeR var2, aHW var3) {
      this.KM = var1;
      this.KQ = var2;
      this.KN = var3;
   }

   @Override
   public void onClick() {
      this.KQ.t(this.KN.getUuid());
      db.getInstance().fI().e(this.KM);
   }
}
