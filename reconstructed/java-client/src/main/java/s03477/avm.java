package net.badlion.a;
import mc.*;


import org.apache.commons.lang3.mutable.MutableBoolean;

class avm implements net.badlion.clientcommon.util.cx<MutableBoolean> {
   public void update(MutableBoolean var1) {
      this.g(var1);
   }
   public void update(Object var1) {
      this.g((MutableBoolean)var1);
   }

   private final net.badlion.a.ava civ;
   avm(net.badlion.a.ava var1) {
      this.civ = var1;
   }

   public void g(MutableBoolean var1) {
      if (var1.booleanValue()) {
         this.civ.lock();
      } else {
         this.civ.unlock();
      }
   }
}
