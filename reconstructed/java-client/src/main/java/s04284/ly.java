package net.badlion.a;
import mc.*;


import java.util.ArrayList;

class ly implements net.badlion.clientcommon.util.cx<Boolean> {
   public void update(Boolean var1) {
      this.f(var1);
   }
   public void update(Object var1) {
      this.f((Boolean)var1);
   }

   private final net.badlion.a.lx DO;
   ly(net.badlion.a.lx var1) {
      this.DO = var1;
   }

   public void f(Boolean var1) {
      if (var1) {
         ArrayList var2 = new ArrayList();

         for (Yq var4 : db.getInstance().getWrapper().getActiveModProfile().getAllMods()) {
            if (var4 instanceof net.badlion.clientcommon.mods.render.bF) {
               var4.reset();
            } else if (var4 instanceof net.badlion.clientcommon.mods.render.aO) {
               var2.add(var4);
            }
         }

         for (Yq var6 : (Iterable<Yq>)(var2)) {
            var6.reset();
         }
      }
   }
}
