package net.badlion.a;
import mc.*;


class Ry implements Ui<Integer> {
   public void onChange(Integer var1) {
      this.j(var1);
   }
   public void onChange(Object var1) {
      this.j((Integer)var1);
   }

   private final Rq aIn;
   private final azX aHF;
   Ry(Rq var1, azX var2) {
      this.aIn = var1;
      this.aHF = var2;
   }

   public void j(Integer var1) {
      this.aHF.k(Rq.a.access$000(Rq.a.CHUNK_UPDATES), var1);
   }
}
