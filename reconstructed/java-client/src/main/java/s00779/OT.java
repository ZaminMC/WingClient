package net.badlion.a;
import mc.*;


import com.google.common.base.Function;

final class OT implements Function<Nd, Nd> {
   public Nd apply(Nd var1) {
      return this.a(var1);
   }
   public Nd apply(Object var1) {
      return this.a((Nd)var1);
   }

   public Nd a(Nd var1) {
      db.jm.a(var1, Nc.b.TEXTURE, Nc.c.COLOR, new Nc.a(33069, 9728), 0);
      db.jm.a(var1, Nc.b.TEXTURE, Nc.c.MC_DEPTH, new Nc.a(33069, 9728), 0);
      return var1;
   }
}
