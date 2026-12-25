package net.badlion.a;
import mc.*;


class adE implements adM<acx.a> {


   public void accept(net.badlion.a.acx.a var1) {
      this.b(var1);
   }
   public void accept(Object var1) {
      this.b((net.badlion.a.acx.a)var1);
   }

   private final adz aWM;
   adE(adz var1) {
      this.aWM = var1;
   }

   public void b(acx.a var1) {
      var1.h(this.aWM.atW()).j(var1.ab("tipsHover"), this.aWM.atY(), this.aWM.aua()).send();
   }
}
