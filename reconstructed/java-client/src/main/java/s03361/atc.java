package net.badlion.a;
import mc.*;


import java.util.Comparator;

class atc implements Comparator<aeN> {
   public int compare(aeN var1, aeN var2) {
      return this.a(var1, var2);
   }
   public int compare(Object var1, Object var2) {
      return this.a((aeN)var1, (aeN)var2);
   }

   private final asZ bYr;
   atc(asZ var1) {
      this.bYr = var1;
   }

   public int a(aeN var1, aeN var2) {
      return Integer.compare(asZ.a(this.bYr, var2), asZ.a(this.bYr, var1));
   }
}
