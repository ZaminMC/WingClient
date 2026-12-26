package net.badlion.a;
import mc.*;


import org.apache.commons.lang3.mutable.MutableBoolean;

class abu implements net.badlion.clientcommon.util.cx<MutableBoolean> {





   private final abq aUT;
   abu(abq var1) {
      this.aUT = var1;
   }

   public void update(MutableBoolean var1) {
      abq.a(this.aUT).setValue(var1.getValue());
      if (var1.getValue()) {
         db.jz.SC();
      }
   }
}
