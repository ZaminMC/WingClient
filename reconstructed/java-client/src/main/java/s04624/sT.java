package net.badlion.a;
import mc.*;


class sT implements net.badlion.clientcommon.util.cx<Float> {
   public void update(Float var1) {
      this.a(var1);
   }
   public void update(Object var1) {
      this.a((Float)var1);
   }

   private final sA NK;
   sT(sA var1) {
      this.NK = var1;
   }

   public void a(Float var1) {
      db.getInstance().fC().ayt().v((long)(var1 * 1000.0F));
   }
}
