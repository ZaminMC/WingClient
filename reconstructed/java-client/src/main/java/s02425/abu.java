package net.badlion.a;
import mc.*;


import org.apache.commons.lang3.mutable.MutableBoolean;

class abu implements net.badlion.clientcommon.util.cx<MutableBoolean> {
   public void update(MutableBoolean var1) {
      this.g(var1);
   }
   public void update(Object var1) {
      this.g((MutableBoolean)var1);
   }

   private final abq aUT;
   abu(abq var1) {
      this.aUT = var1;
   }

   public void g(MutableBoolean var1) {
      abq.a(this.aUT).setValue(var1.getValue());
      if (var1.getValue()) {
         db.jz.SC();
      }
   }
}
