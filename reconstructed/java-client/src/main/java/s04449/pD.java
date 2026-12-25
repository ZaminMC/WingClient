package net.badlion.a;
import mc.*;


class pD implements At.a {
   private final py Kq;
   private final Go Kr;
   pD(py var1, Go var2) {
      this.Kq = var1;
      this.Kr = var2;
   }

   @Override
   public void onClick() {
      this.Kq.close();
      this.Kr.EX().connect();
   }
}
