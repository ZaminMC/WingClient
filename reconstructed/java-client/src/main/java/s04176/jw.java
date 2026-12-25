package net.badlion.a;
import mc.*;


import org.apache.commons.lang3.mutable.MutableBoolean;

class jw implements net.badlion.clientcommon.util.cx<Boolean> {
   public void update(Boolean var1) {
      this.f(var1);
   }
   public void update(Object var1) {
      this.f((Boolean)var1);
   }

   private final jn BR;
   private final MutableBoolean BV;
   jw(jn var1, MutableBoolean var2) {
      this.BR = var1;
      this.BV = var2;
   }

   public void f(Boolean var1) {
      if (var1) {
         if (this.BR.BL == aNG.SPRAYS) {
            this.BV.setValue(false);
         } else {
            this.BV.setValue(true);
         }
      }
   }
}
