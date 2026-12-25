package net.badlion.a;
import mc.*;


import org.jetbrains.annotations.Nullable;

class Tw implements Ui<Ql> {
   public void onChange(Ql var1) {
      this.d(var1);
   }
   public void onChange(Object var1) {
      this.d((Ql)var1);
   }

   private final Tr aKk;
   private final Qd aKm;
   Tw(Tr var1, Qd var2) {
      this.aKk = var1;
      this.aKm = var2;
   }

   public void d(@Nullable Ql var1) {
      if (!var1.getDisplayName().equals(db.jV.bGz().cRw)) {
         db.jV.bGz().bGG();
         db.jV.nb(var1.getDisplayName());
         Tr.a(this.aKk, this.aKm);

         try {
            db.jV.bGz().bGF();
         } catch (Exception var3) {
            Tr.LC().error("Error while reloading {}", db.jV.bGz().cRw, var3);
         }
      }
   }
}
