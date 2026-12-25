package net.badlion.a;
import mc.*;


class hb implements net.badlion.clientcommon.util.cx<Boolean> {
   public void update(Boolean var1) {
      this.f(var1);
   }
   public void update(Object var1) {
      this.f((Boolean)var1);
   }

   private final gQ Af;
   hb(gQ var1) {
      this.Af = var1;
   }

   public void f(Boolean var1) {
      db.minecraft.getGameSettings().ep(var1);
   }
}
