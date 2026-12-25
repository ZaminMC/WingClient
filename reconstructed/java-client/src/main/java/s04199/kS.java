package net.badlion.a;
import mc.*;


class kS implements net.badlion.clientcommon.util.cx<String> {
   public void update(String var1) {
      this.av(var1);
   }
   public void update(Object var1) {
      this.av((String)var1);
   }

   private final kR Do;
   kS(kR var1) {
      this.Do = var1;
   }

   public void av(String var1) {
      kL.b(this.Do.Dm).setLabel(var1);
   }
}
