package net.badlion.a;
import mc.*;


class hA implements net.badlion.clientcommon.util.co<gN> {
   public gN get() {
      return this.oY();
   }

   private final hm Ap;
   hA(hm var1) {
      this.Ap = var1;
   }

   public gN oY() {
      return hm.d(this.Ap).isRecording() ? gP.xh : gP.xg;
   }
}
