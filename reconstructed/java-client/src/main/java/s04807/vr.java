package net.badlion.a;
import mc.*;


import java.util.ArrayList;

class vr implements net.badlion.clientcommon.util.cx<String> {
   public void update(String var1) {
      this.av(var1);
   }
   public void update(Object var1) {
      this.av((String)var1);
   }

   private final vq Qe;
   vr(vq var1) {
      this.Qe = var1;
   }

   public void av(String var1) {
      if (!uT.i(this.Qe.PZ).containsKey(var1)) {
         uT.i(this.Qe.PZ).put(var1, new ArrayList());
         uT.b(this.Qe.PZ, var1);
         db.getInstance().fB();
      }
   }
}
