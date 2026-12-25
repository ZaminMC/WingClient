package net.badlion.a;
import mc.*;


class Rj implements Um<Integer> {
   public String format(Integer var1) {
      return this.i(var1);
   }
   public String format(Object var1) {
      return this.i((Integer)var1);
   }

   private final QX aIh;
   private final QX.a aIg;
   Rj(QX var1, QX.a var2) {
      this.aIh = var1;
      this.aIg = var2;
   }

   public String i(Integer var1) {
      return this.aIg + ": " + this.aIg.getSettings()[var1];
   }
}
