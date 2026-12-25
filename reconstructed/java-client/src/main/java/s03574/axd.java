package net.badlion.a;
import mc.*;


class axd implements net.badlion.clientcommon.util.cx<Float> {
   public void update(Float var1) {
      this.a(var1);
   }
   public void update(Object var1) {
      this.a((Float)var1);
   }

   private final axb clw;
   axd(axb var1) {
      this.clw = var1;
   }

   public void a(Float var1) {
      db.jA.m(var1.floatValue() * 16.0);
   }
}
