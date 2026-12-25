package net.badlion.a;
import mc.*;


class QK implements Ui<Integer> {
   public void onChange(Integer var1) {
      this.j(var1);
   }
   public void onChange(Object var1) {
      this.j((Integer)var1);
   }

   private final Qw aHM;
   QK(Qw var1) {
      this.aHM = var1;
   }

   public void j(Integer var1) {
      db.getInstance().fK().k("ofVignette", var1);
   }
}
