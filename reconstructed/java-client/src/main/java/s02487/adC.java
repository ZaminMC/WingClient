package net.badlion.a;
import mc.*;


class adC implements adM<acx.a> {


   public void accept(net.badlion.a.acx.a var1) {
      this.b(var1);
   }
   public void accept(Object var1) {
      this.b((net.badlion.a.acx.a)var1);
   }

   private final adz aWM;
   private final String aWN;
   private final ady aWO;
   adC(adz var1, String var2, ady var3) {
      this.aWM = var1;
      this.aWN = var2;
      this.aWO = var3;
   }

   public void b(acx.a var1) {
      var1.h(this.aWN, this.aWO.atQ()).j(var1.ab("coinsHover"), this.aWN, this.aWO.atS(), this.aWO.atU()).send();
   }
}
