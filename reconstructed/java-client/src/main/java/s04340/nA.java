package net.badlion.a;
import mc.*;


class nA implements net.badlion.clientcommon.util.cx<String> {
   public void update(String var1) {
      this.av(var1);
   }
   public void update(Object var1) {
      this.av((String)var1);
   }

   private final nz He;
   nA(nz var1) {
      this.He = var1;
   }

   public void av(String var1) {
      nz.a(this.He).rE();
      nz.b(this.He);
      nz.a(this.He).l(nz.a(this.He, var1));
      nz.a(this.He).k(this.He);
      nz.a(this.He).Bl();
   }
}
