package net.badlion.a;
import mc.*;


import org.jetbrains.annotations.Nullable;

class QS implements Ui<Integer> {
   public void onChange(Integer var1) {
      this.j(var1);
   }
   public void onChange(Object var1) {
      this.j((Integer)var1);
   }

   private final Qw aHM;
   QS(Qw var1) {
      this.aHM = var1;
   }

   public void j(@Nullable Integer var1) {
      db.getInstance().fK().k("ofTrees", var1);
      db.jg.abH();
   }
}
