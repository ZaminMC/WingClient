package net.badlion.a;
import mc.*;


import java.util.concurrent.atomic.AtomicReference;
import org.jetbrains.annotations.Nullable;

class Tv implements Ui<String> {
   public void onChange(String var1) {
      this.dx(var1);
   }
   public void onChange(Object var1) {
      this.dx((String)var1);
   }

   private final Tr aKk;
   private final AtomicReference aKl;
   Tv(Tr var1, AtomicReference var2) {
      this.aKk = var1;
      this.aKl = var2;
   }

   public void dx(@Nullable String var1) {
      Tr.a(this.aKk).d(null);
      new SZ(db.jV.bGz(), ((PO)this.aKl.get()).dd());
   }
}
