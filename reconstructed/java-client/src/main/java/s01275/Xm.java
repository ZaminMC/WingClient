package net.badlion.a;
import mc.*;


import java.util.Iterator;

class Xm implements Iterable<Xl> {
   private final Xl aNK;
   private final boolean aNJ;
   Xm(Xl var1, boolean var2) {
      this.aNK = var1;
      this.aNJ = var2;
   }

   @Override
   public Iterator<Xl> iterator() {
      Xl var1 = this.aNK;
      return Xl.b(null, var1, this.aNJ && !var1.ajn() && Xl.aNG);
   }
}
