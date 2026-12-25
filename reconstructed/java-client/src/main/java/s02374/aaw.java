package net.badlion.a;
import mc.*;


class aaw implements net.badlion.clientcommon.util.cx<String> {
   public void update(String var1) {
      this.av(var1);
   }
   public void update(Object var1) {
      this.av((String)var1);
   }

   private final aav aTh;
   private final aas.a aTg;
   aaw(aav var1, aas.a var2) {
      this.aTh = var1;
      this.aTg = var2;
   }

   public void av(String var1) {
      aas.a.a(this.aTg, var1);
      this.aTg.setName(var1);
   }
}
