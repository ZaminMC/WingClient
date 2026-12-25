package net.badlion.a;
import mc.*;


class avl implements net.badlion.clientcommon.util.cx<net.badlion.a.ava.a> {


   public void update(net.badlion.a.ava.a var1) {
      this.a(var1);
   }
   public void update(Object var1) {
      this.a((net.badlion.a.ava.a)var1);
   }

   private final net.badlion.a.ava civ;
   avl(net.badlion.a.ava var1) {
      this.civ = var1;
   }

   public void a(net.badlion.a.ava.a var1) {
      net.badlion.a.ava.a(this.civ, var1);

      for (net.badlion.a.avo var3 : net.badlion.a.ava.d(this.civ)) {
         var3.b(var1);
      }
   }
}
