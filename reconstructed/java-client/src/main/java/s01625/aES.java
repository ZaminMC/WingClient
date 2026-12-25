package net.badlion.a;
import mc.*;


import java.util.concurrent.ThreadLocalRandom;

final class aES extends aEJ.a<Oy> {
   public Oy b(aFj var1) {
      return this.f(var1);
   }

   aES(Class var1) {
      super(var1);
   }

   public Oy f(aFj var1) {
      return (Oy)(ThreadLocalRandom.current().nextFloat() > 0.6F ? new Ox() : new Oz());
   }
}
