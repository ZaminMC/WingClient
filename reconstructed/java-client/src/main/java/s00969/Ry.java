package net.badlion.a;
import mc.*;


class Ry implements Ui<Integer> {





   private final Rq aIn;
   private final azX aHF;
   Ry(Rq var1, azX var2) {
      this.aIn = var1;
      this.aHF = var2;
   }

   public void onChange(Integer var1) {
      this.aHF.k(Rq.a.access$000((net.badlion.a.Rq.a)RqNames.CHUNK_UPDATES), var1);
   }
}
