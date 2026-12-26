package net.badlion.a;
import mc.*;


class abA implements net.badlion.clientcommon.util.cx<aHf> {





   private final abq aUT;
   abA(abq var1) {
      this.aUT = var1;
   }

   public void update(aHf var1) {
      if (var1 instanceof abq.a) {
         abq.d(this.aUT).remove(var1);
         this.aUT.refreshSettingsPage();
      }
   }
}
