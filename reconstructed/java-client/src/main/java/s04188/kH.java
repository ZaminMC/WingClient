package net.badlion.a;
import mc.*;


class kH implements At.a {
   private final kB Dc;
   private final String De;
   kH(kB var1, String var2) {
      this.Dc = var1;
      this.De = var2;
   }

   @Override
   public void onClick() {
      if (!kB.b(this.Dc).remove(this.De)) {
         kB.b(this.Dc).add(this.De);
      }

      kB.a(this.Dc, 20L);
   }
}
