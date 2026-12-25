package net.badlion.a;
import mc.*;


class CK implements adM<Void> {
   public void accept(Void var1) {
      this.b(var1);
   }
   public void accept(Object var1) {
      this.b((Void)var1);
   }

   private final CJ abt;
   private final String abs;
   private final aFS Dl;
   CK(CJ var1, String var2, aFS var3) {
      this.abt = var1;
      this.abs = var2;
      this.Dl = var3;
   }

   public void b(Void var1) {
      db.jl.d(CJ.a(this.abt), this.abs, true);
      this.Dl.bxj().put(this.abs, CJ.a(this.abt));
   }
}
