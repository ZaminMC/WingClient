package net.badlion.a;
import mc.*;


import java.util.ArrayList;

class nF implements Runnable {
   private final nE Hl;
   private final ArrayList Hk;
   nF(nE var1, ArrayList var2) {
      this.Hl = var1;
      this.Hk = var2;
   }

   @Override
   public void run() {
      for (zu var2 : (Iterable<zu>) nB.b(nE.access_Hi(this.Hl)).getChildren()) {
         var2.rE();
      }

      nB.b(nE.access_Hi(this.Hl)).getChildren().clear();

      for (aeW var6 : (Iterable<aeW>) this.Hk) {
         Object var3 = var6.awB() != null ? nB.sS().format(var6.awB()) : "";
         zt var4 = new zt()
            .bT("popup-menu-anchor-no-space")
            .d(new zu[]{new Ah(" - " + var6.awA()).bT("popup-menu-label"), new Ah(WY.BOLD.toString() + var3).bT("popup-menu-label-right")});
         nB.b(nE.access_Hi(this.Hl)).y(var4);
         var4.k(nE.access_Hi(this.Hl));
      }

      nE.access_Hi(this.Hl).getElements().get(0).Bl();
   }
}
