package net.badlion.a;
import mc.*;


import java.util.Comparator;

class La implements Comparator<aGa> {
   public int compare(aGa var1, aGa var2) {
      return this.a(var1, var2);
   }
   public int compare(Object var1, Object var2) {
      return this.a((aGa)var1, (aGa)var2);
   }

   private final KV aqT;
   La(KV var1) {
      this.aqT = var1;
   }

   public int a(aGa var1, aGa var2) {
      if (var1.bxo() == aGe.OFFLINE && var2.bxo() != aGe.OFFLINE) {
         return 1;
      } else {
         return var1.bxo() != aGe.OFFLINE && var2.bxo() == aGe.OFFLINE ? -1 : var1.getUsername().compareTo(var2.getUsername());
      }
   }
}
