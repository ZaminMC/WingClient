package net.badlion.a;
import mc.*;


class ro implements net.badlion.clientcommon.util.ac<Yl> {
   public void accept(Yl var1) {
      this.f(var1);
   }
   public void accept(Object var1) {
      this.f((Yl)var1);
   }

   private final ri Mc;
   ro(ri var1) {
      this.Mc = var1;
   }

   public void f(Yl var1) {
      ri.c(this.Mc, var1.getModProfileInfo());
   }
}
