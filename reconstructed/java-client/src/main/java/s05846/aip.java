package mc;
import com.google.common.cache.LoadingCache;
import java.util.Random;
import net.badlion.client.Wrapper;

public class aip extends ahj {
   public static final amm<cq.a> a = amm.a("axis", cq.a.class, new cq.a[]{cqNames.A, cqNames.C});

   public aip() {
      super(arm.E, false);
      this.j(this.M.b().a(a, cqNames.A));
      this.a(true);
   }

   public void b(adm var1, cj var2, alz var3, Random var4) {
      super.b(var1, var2, var3, var4);
      if (var1.t.d() && var1.Q().b("doMobSpawning") && var4.nextInt(2000) < var1.aa().a()) {
         int var5 = var2.o();
         cj var6 = var2;

         while (!adm.a(var1, var6) && var6.o() > 0) {
            var6 = var6.b();
         }

         if (var5 > 0 && !var1.p(var6.a()).c().v()) {
            pk var7 = aax.a(var1, 57, var6.n() + 0.5, var6.o() + 1.1, var6.p() + 0.5);
            if (var7 != null) {
               var7.aj = var7.aq();
            }
         }
      }
   }

   public aug a(adm var1, cj var2, alz var3) {
      return null;
   }

   public void a(adq var1, cj var2) {
      cq.a var3 = (cq.a)var1.p(var2).b(a);
      float var4 = 0.125F;
      float var5 = 0.125F;
      if (var3 == cqNames.A) {
         var4 = 0.5F;
      }

      if (var3 == cqNames.C) {
         var5 = 0.5F;
      }

      this.a(0.5F - var4, 0.0F, 0.5F - var5, 0.5F + var4, 1.0F, 0.5F + var5);
   }

   public static int a(cq.a var0) {
      return var0 == cqNames.A ? 1 : (var0 == cqNames.C ? 2 : 0);
   }

   public boolean d() {
      return false;
   }

   public boolean e(adm var1, cj var2) {
      aip.a var3 = new aip.a(var1, var2, cqNames.A);
      if (var3.d() && var3.e == 0) {
         var3.e();
         return true;
      } else {
         aip.a var4 = new aip.a(var1, var2, cqNames.C);
         if (var4.d() && var4.e == 0) {
            var4.e();
            return true;
         } else {
            return false;
         }
      }
   }

   public void a(adm var1, cj var2, alz var3, afh var4) {
      cq.a var5 = (cq.a)var3.b(a);
      if (var5 == cqNames.A) {
         aip.a var6 = new aip.a(var1, var2, cqNames.A);
         if (!var6.d() || var6.e < var6.h * var6.g) {
            var1.a(var2, afi.a.Q());
         }
      } else if (var5 == cqNames.C) {
         aip.a var7 = new aip.a(var1, var2, cqNames.C);
         if (!var7.d() || var7.e < var7.h * var7.g) {
            var1.a(var2, afi.a.Q());
         }
      }
   }

   public boolean a(adq var1, cj var2, cq var3) {
      cq.a var4 = null;
      alz var5 = var1.p(var2);
      if (var1.p(var2).c() == this) {
         var4 = (cq.a)var5.b(a);
         if (var4 == null) {
            return false;
         }

         if (var4 == cqNames.C && var3 != cq.f && var3 != cq.e) {
            return false;
         }

         if (var4 == cqNames.A && var3 != cq.d && var3 != cq.c) {
            return false;
         }
      }

      boolean var6 = var1.p(var2.e()).c() == this && var1.p(var2.f(2)).c() != this;
      boolean var7 = var1.p(var2.f()).c() == this && var1.p(var2.g(2)).c() != this;
      boolean var8 = var1.p(var2.c()).c() == this && var1.p(var2.d(2)).c() != this;
      boolean var9 = var1.p(var2.d()).c() == this && var1.p(var2.e(2)).c() != this;
      boolean var10 = var6 || var7 || var4 == cqNames.A;
      boolean var11 = var8 || var9 || var4 == cqNames.C;
      return var10 && var3 == cq.e ? true : (var10 && var3 == cq.f ? true : (var11 && var3 == cq.c ? true : var11 && var3 == cq.d));
   }

   public int a(Random var1) {
      return 0;
   }

   public adf m() {
      return adf.d;
   }

   public void a(adm var1, cj var2, alz var3, pk var4) {
      if (var4.m == null && var4.l == null) {
         var4.d(var2);
      }
   }

   public void c(adm var1, cj var2, alz var3, Random var4) {
      if (var4.nextInt(100) == 0) {
         var1.a(var2.n() + 0.5, var2.o() + 0.5, var2.p() + 0.5, "portal.portal", 0.5F, var4.nextFloat() * 0.4F + 0.8F, false);
      }

      if (!Wrapper.getInstance().getActiveModProfile().getBetterframesConfig().getDisablePortalTextures().booleanValue()) {
         for (int var5 = 0; var5 < 4; var5++) {
            double var6 = var2.n() + var4.nextFloat();
            double var8 = var2.o() + var4.nextFloat();
            double var10 = var2.p() + var4.nextFloat();
            double var12 = (var4.nextFloat() - 0.5) * 0.5;
            double var14 = (var4.nextFloat() - 0.5) * 0.5;
            double var16 = (var4.nextFloat() - 0.5) * 0.5;
            int var18 = var4.nextInt(2) * 2 - 1;
            if (var1.p(var2.e()).c() != this && var1.p(var2.f()).c() != this) {
               var6 = var2.n() + 0.5 + 0.25 * var18;
               var12 = var4.nextFloat() * 2.0F * var18;
            } else {
               var10 = var2.p() + 0.5 + 0.25 * var18;
               var16 = var4.nextFloat() * 2.0F * var18;
            }

            var1.a(cy.y, var6, var8, var10, var12, var14, var16);
         }
      }
   }

   public zw c(adm var1, cj var2) {
      return null;
   }

   public alz a(int var1) {
      return this.Q().a(a, (var1 & 3) == 2 ? cqNames.C : cqNames.A);
   }

   public int c(alz var1) {
      return a((cq.a)var1.b(a));
   }

   protected ama e() {
      return new ama(this, a);
   }

   public amd.b f(adm var1, cj var2) {
      cq.a var3 = cqNames.C;
      aip.a var4 = new aip.a(var1, var2, cqNames.A);
      LoadingCache var5 = amd.a(var1, true);
      if (!var4.d()) {
         var3 = cqNames.A;
         var4 = new aip.a(var1, var2, cqNames.C);
      }

      if (!var4.d()) {
         return new amd.b(var2, cq.c, cq.b, var5, 1, 1, 1);
      } else {
         int[] var6 = new int[cq.values().length];
         cq var7 = var4.c.f();
         cj var8 = var4.f.b(var4.a() - 1);

                  for (cq.b var12:  (Iterable<cq.b>)(cq.b.values())) {
            amd.b var13 = new amd.b(var7.c() == var12 ? var8 : var8.a(var4.c, var4.b() - 1), cq.a(var12, var3), cq.b, var5, var4.b(), var4.a(), 1);

            for (int var14 = 0; var14 < var4.b(); var14++) {
               for (int var15 = 0; var15 < var4.a(); var15++) {
                  amc var16 = var13.a(var14, var15, 1);
                  if (var16.a() != null && var16.a().c().t() != arm.a) {
                     var6[var12.ordinal()]++;
                  }
               }
            }
         }

         cq.b var17 = cq.b.a;

                  for (cq.b var21:  (Iterable<cq.b>)(cq.b.values())) {
            if (var6[var21.ordinal()] < var6[var17.ordinal()]) {
               var17 = var21;
            }
         }

         return new amd.b(var7.c() == var17 ? var8 : var8.a(var4.c, var4.b() - 1), cq.a(var17, var3), cq.b, var5, var4.b(), var4.a(), 1);
      }
   }

   public static class a {
      private final adm a;
      private final cq.a b;
      private final cq c;
      private final cq d;
      private int e = 0;
      private cj f;
      private int g;
      private int h;

      public a(adm var1, cj var2, cq.a var3) {
         this.a = var1;
         this.b = var3;
         if (var3 == cqNames.A) {
            this.d = cq.f;
            this.c = cq.e;
         } else {
            this.d = cq.c;
            this.c = cq.d;
         }

         cj var4 = var2;

         while (var2.o() > var4.o() - 21 && var2.o() > 0 && this.a(var1.p(var2.b()).c())) {
            var2 = var2.b();
         }

         int var5 = this.a(var2, this.d) - 1;
         if (var5 >= 0) {
            this.f = var2.a(this.d, var5);
            this.h = this.a(this.f, this.c);
            if (this.h < 2 || this.h > 21) {
               this.f = null;
               this.h = 0;
            }
         }

         if (this.f != null) {
            this.g = this.c();
         }
      }

      protected int a(cj var1, cq var2) {
         int var3;
         for (var3 = 0; var3 < 22; var3++) {
            cj var4 = var1.a(var2, var3);
            if (!this.a(this.a.p(var4).c()) || this.a.p(var4.b()).c() != afi.Z) {
               break;
            }
         }

         afh var5 = this.a.p(var1.a(var2, var3)).c();
         return var5 == afi.Z ? var3 : 0;
      }

      public int a() {
         return this.g;
      }

      public int b() {
         return this.h;
      }

      protected int c() {
         label56:
         for (this.g = 0; this.g < 21; this.g++) {
            for (int var1 = 0; var1 < this.h; var1++) {
               cj var2 = this.f.a(this.c, var1).b(this.g);
               afh var3 = this.a.p(var2).c();
               if (!this.a(var3)) {
                  break label56;
               }

               if (var3 == afi.aY) {
                  this.e++;
               }

               if (var1 == 0) {
                  var3 = this.a.p(var2.a(this.d)).c();
                  if (var3 != afi.Z) {
                     break label56;
                  }
               } else if (var1 == this.h - 1) {
                  var3 = this.a.p(var2.a(this.c)).c();
                  if (var3 != afi.Z) {
                     break label56;
                  }
               }
            }
         }

         for (int var4 = 0; var4 < this.h; var4++) {
            if (this.a.p(this.f.a(this.c, var4).b(this.g)).c() != afi.Z) {
               this.g = 0;
               break;
            }
         }

         if (this.g <= 21 && this.g >= 3) {
            return this.g;
         } else {
            this.f = null;
            this.h = 0;
            this.g = 0;
            return 0;
         }
      }

      protected boolean a(afh var1) {
         return var1.J == arm.a || var1 == afi.ab || var1 == afi.aY;
      }

      public boolean d() {
         return this.f != null && this.h >= 2 && this.h <= 21 && this.g >= 3 && this.g <= 21;
      }

      public void e() {
         for (int var1 = 0; var1 < this.h; var1++) {
            cj var2 = this.f.a(this.c, var1);

            for (int var3 = 0; var3 < this.g; var3++) {
               this.a.a(var2.b(var3), afi.aY.Q().a(aip.a, this.b), 2);
            }
         }
      }
   }
}
