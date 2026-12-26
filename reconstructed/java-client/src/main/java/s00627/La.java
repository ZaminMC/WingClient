package net.badlion.a;
import mc.*;


import java.util.Comparator;

class La implements Comparator<aGa> {





   private final KV aqT;
   La(KV var1) {
      this.aqT = var1;
   }

   public int compare(aGa var1, aGa var2) {
      if (var1.bxo() == aGe.OFFLINE && var2.bxo() != aGe.OFFLINE) {
         return 1;
      } else {
         return var1.bxo() != aGe.OFFLINE && var2.bxo() == aGe.OFFLINE ? -1 : var1.getUsername().compareTo(var2.getUsername());
      }
   }
}
