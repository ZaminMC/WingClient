package net.badlion.a;
import mc.*;


class td implements net.badlion.clientcommon.util.cx<String> {
   public void update(String var1) {
      this.av(var1);
   }
   public void update(Object var1) {
      this.av((String)var1);
   }

   private final sZ NY;
   td(sZ var1) {
      this.NY = var1;
   }

   public void av(String var1) {
      sZ.a(this.NY).gd(var1);
   }
}
