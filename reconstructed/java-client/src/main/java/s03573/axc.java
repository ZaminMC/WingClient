package net.badlion.a;
import mc.*;


class axc implements net.badlion.clientcommon.util.cx<Float> {
   public void update(Float var1) {
      this.a(var1);
   }
   public void update(Object var1) {
      this.a((Float)var1);
   }

   private final axb clw;
   axc(axb var1) {
      this.clw = var1;
   }

   public void a(Float var1) {
      db.jA.cq((int)(1024.0F * var1));
   }
}
