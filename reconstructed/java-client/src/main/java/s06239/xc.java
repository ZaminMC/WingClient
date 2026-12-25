package mc;
import java.util.List;

public class xc extends wy {
   public zx c;

   public xc(adm var1) {
      super(var1);
   }

   public xc(adm var1, pr var2, int var3) {
      this(var1, var2, new zx(zy.bz, 1, var3));
   }

   public xc(adm var1, pr var2, zx var3) {
      super(var1, var2);
      this.c = var3;
   }

   public xc(adm var1, double var2, double var4, double var6, int var8) {
      this(var1, var2, var4, var6, new zx(zy.bz, 1, var8));
   }

   public xc(adm var1, double var2, double var4, double var6, zx var8) {
      super(var1, var2, var4, var6);
      this.c = var8;
   }

   protected float m() {
      return 0.05F;
   }

   protected float j() {
      return 0.5F;
   }

   protected float l() {
      return -20.0F;
   }

   public void a(int var1) {
      if (this.c == null) {
         this.c = new zx(zy.bz, 1, 0);
      }

      this.c.b(var1);
   }

   public int o() {
      if (this.c == null) {
         this.c = new zx(zy.bz, 1, 0);
      }

      return this.c.i();
   }

   protected void a(auh var1) {
      if (!this.o.D) {
         List var2 = zy.bz.h(this.c);
         if (var2 != null && !var2.isEmpty()) {
            aug var3 = this.aR().b(4.0, 2.0, 4.0);
            List var4 = this.o.a(pr.class, var3);
            if (!var4.isEmpty()) {
               for (pr var6 : (Iterable<pr>)(var4)) {
                  double var7 = this.h(var6);
                  if (var7 < 16.0) {
                     double var9 = 1.0 - Math.sqrt(var7) / 4.0;
                     if (var6 == var1.d) {
                        var9 = 1.0;
                     }

                     for (pf var12 : (Iterable<pf>)(var2)) {
                        int var13 = var12.a();
                        if (pe.a[var13].b()) {
                           pe.a[var13].a(this, this.n(), var6, var12.c(), var9);
                        } else {
                           int var14 = (int)(var9 * var12.b() + 0.5);
                           if (var14 > 20) {
                              var6.c(new pf(var13, var14, var12.c()));
                           }
                        }
                     }
                  }
               }
            }
         }

         this.o.b(2002, new cj(this), this.o());
         this.J();
      }
   }

   public void a(dn var1) {
      super.a(var1);
      if (var1.b("Potion", 10)) {
         this.c = zx.a(var1.m("Potion"));
      } else {
         this.a(var1.f("potionValue"));
      }

      if (this.c == null) {
         this.J();
      }
   }

   public void b(dn var1) {
      super.b(var1);
      if (this.c != null) {
         var1.a("Potion", this.c.b(new dn()));
      }
   }
}
