package net.badlion.a;
import mc.*;


class afV implements Runnable {
   private final afR bcC;
   private final agB bcF;
   afV(afR var1, agB var2) {
      this.bcC = var1;
      this.bcF = var2;
   }

   @Override
   public void run() {
      if (this.bcF.cx) {
         db.getInstance().getWrapper().getActiveModProfile().getReplay().azn().cT(false);
      } else {
         this.bcC.ayo();
      }
   }
}
