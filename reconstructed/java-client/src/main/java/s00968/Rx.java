package net.badlion.a;
import mc.*;


class Rx implements Um<Integer> {
   public String format(Integer var1) {
      return this.i(var1);
   }
   public String format(Object var1) {
      return this.i((Integer)var1);
   }

   private final Rq aIn;
   Rx(Rq var1) {
      this.aIn = var1;
   }

   public String i(Integer var1) {
      return Rq.a.CHUNK_UPDATES.toString() + ": " + var1;
   }
}
