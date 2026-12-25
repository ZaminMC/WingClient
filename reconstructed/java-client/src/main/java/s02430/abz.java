package net.badlion.a;
import mc.*;


import org.apache.commons.lang3.mutable.MutableBoolean;

class abz implements net.badlion.clientcommon.util.cx<MutableBoolean> {
   public void update(MutableBoolean var1) {
      this.g(var1);
   }
   public void update(Object var1) {
      this.g((MutableBoolean)var1);
   }

   private final abq aUT;
   abz(abq var1) {
      this.aUT = var1;
   }

   public void g(MutableBoolean var1) {
      abq.c(this.aUT).setValue(var1.getValue());
      this.aUT.refreshSettingsPage();
   }
}
