package net.badlion.a;
import mc.*;


class acE implements adM<acx.a> {


   public void accept(net.badlion.a.acx.a var1) {
      this.b(var1);
   }
   public void accept(Object var1) {
      this.b((net.badlion.a.acx.a)var1);
   }

   private final acD aWm;
   private final acH aWl;
   acE(acD var1, acH var2) {
      this.aWm = var1;
      this.aWl = var2;
   }

   public void b(acx.a var1) {
      for (String var3 : this.aWl.a(aaN.aTx).auw()) {
         var1.i(var3);
      }
   }
}
