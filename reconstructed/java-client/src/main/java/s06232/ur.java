package mc;

import java.util.Arrays;
import java.util.List;
import net.badlion.a.UN;
import net.badlion.a.UR;
import net.badlion.a.afB;
import net.badlion.a.ais;
import net.badlion.a.db;
import net.badlion.client.Wrapper;
import mc.zp.a;

public class ur extends pk {
   private static final List<us> d = Arrays.asList(
      new us(new zx(zy.T), 10).a(0.9F),
      new us(new zx(zy.aF), 10),
      new us(new zx(zy.aX), 10),
      new us(new zx(zy.bz), 10),
      new us(new zx(zy.F), 5),
      new us(new zx(zy.aR), 2).a(0.9F),
      new us(new zx(zy.z), 10),
      new us(new zx(zy.y), 5),
      new us(new zx(zy.aW, 10, zd.p.b()), 1),
      new us(new zx(afi.bR), 10),
      new us(new zx(zy.bt), 10)
   );
   private static final List<us> e = Arrays.asList(
      new us(new zx(afi.bx), 1),
      new us(new zx(zy.co), 1),
      new us(new zx(zy.aA), 1),
      new us(new zx(zy.f), 1).a(0.25F).a(),
      new us(new zx(zy.aR), 1).a(0.25F).a(),
      new us(new zx(zy.aL), 1).a()
   );
   private static final List<us> f = Arrays.asList(
      new us(new zx(zy.aU, 1, ZpNames.ca()), 60),
      new us(new zx(zy.aU, 1, ZpNames.cb()), 25),
      new us(new zx(zy.aU, 1, ZpNames.cc()), 2),
      new us(new zx(zy.aU, 1, ZpNames.cd()), 13)
   );
   private int g;
   private int h;
   private int i;
   private afh ar;
   private boolean as;
   public int a;
   public wn b;
   private int at;
   private int au;
   private int av;
   private int aw;
   private int ax;
   private float ay;
   public pk c;
   private int az;
   private double aA;
   private double aB;
   private double aC;
   private double aD;
   private double aE;
   private double aF;
   private double aG;
   private double aH;
   private boolean hasHitWater = false;
   private boolean hasHitGround;
   private boolean hasHitEntity;

   public static List<us> j() {
      return f;
   }

   public ur(adm var1) {
      super(var1);
      this.g = -1;
      this.h = -1;
      this.i = -1;
      this.a(0.25F, 0.25F);
      this.ah = true;
   }

   public ur(adm var1, double var2, double var4, double var6, wn var8) {
      this(var1);
      this.b(var2, var4, var6);
      this.ah = true;
      this.b = var8;
      if (this.isThePlayerAngler()) {
         ais.bhK.E(this.getBadlionEntity());
      }

      var8.bG = this;
   }

   public ur(adm var1, wn var2) {
      super(var1);
      this.g = -1;
      this.h = -1;
      this.i = -1;
      this.ah = true;
      this.b = var2;
      this.b.bG = this;
      this.a(0.25F, 0.25F);
      this.b(var2.s, var2.t + var2.aS(), var2.u, var2.y, var2.z);
      this.s = this.s - ns.b(this.y / 180.0F * (float) Math.PI) * 0.16F;
      this.t -= 0.1F;
      this.u = this.u - ns.a(this.y / 180.0F * (float) Math.PI) * 0.16F;
      this.b(this.s, this.t, this.u);
      float var3 = 0.4F;
      this.v = -ns.a(this.y / 180.0F * (float) Math.PI) * ns.b(this.z / 180.0F * (float) Math.PI) * var3;
      this.x = ns.b(this.y / 180.0F * (float) Math.PI) * ns.b(this.z / 180.0F * (float) Math.PI) * var3;
      this.w = -ns.a(this.z / 180.0F * (float) Math.PI) * var3;
      this.c(this.v, this.w, this.x, 1.5F, 1.0F);
   }

   @Override
   protected void h() {
   }

   @Override
   public boolean a(double var1) {
      double var3 = this.aR().a() * 4.0;
      if (Double.isNaN(var3)) {
         var3 = 4.0;
      }

      var3 *= 64.0;
      return var1 < var3 * var3;
   }

   public void c(double var1, double var3, double var5, float var7, float var8) {
      float var9 = ns.a(var1 * var1 + var3 * var3 + var5 * var5);
      var1 /= var9;
      var3 /= var9;
      var5 /= var9;
      var1 += this.V.nextGaussian() * 0.0075F * var8;
      var3 += this.V.nextGaussian() * 0.0075F * var8;
      var5 += this.V.nextGaussian() * 0.0075F * var8;
      var1 *= var7;
      var3 *= var7;
      var5 *= var7;
      this.v = var1;
      this.w = var3;
      this.x = var5;
      float var10 = ns.a(var1 * var1 + var5 * var5);
      this.A = this.y = (float)(ns.b(var1, var5) * 180.0 / (float) Math.PI);
      this.B = this.z = (float)(ns.b(var3, var10) * 180.0 / (float) Math.PI);
      this.at = 0;
   }

   @Override
   public void a(double var1, double var3, double var5, float var7, float var8, int var9, boolean var10) {
      this.aA = var1;
      this.aB = var3;
      this.aC = var5;
      this.aD = var7;
      this.aE = var8;
      this.az = var9;
      this.v = this.aF;
      this.w = this.aG;
      this.x = this.aH;
   }

   @Override
   public void i(double var1, double var3, double var5) {
      this.aF = this.v = var1;
      this.aG = this.w = var3;
      this.aH = this.x = var5;
   }

   @Override
   public void t_() {
      super.t_();
      if (this.az > 0) {
         double var1 = this.s + (this.aA - this.s) / this.az;
         double var3 = this.t + (this.aB - this.t) / this.az;
         double var5 = this.u + (this.aC - this.u) / this.az;
         double var7 = ns.g(this.aD - this.y);
         this.y = (float)(this.y + var7 / this.az);
         this.z = (float)(this.z + (this.aE - this.z) / this.az);
         this.az--;
         this.b(var1, var3, var5);
         this.b(this.y, this.z);
      } else {
         if (!this.o.D) {
            zx var28 = this.b.bZ();
            if (this.b.I || !this.b.ai() || var28 == null || var28.b() != zy.aR || this.h(this.b) > 1024.0) {
               this.J();
               this.b.bG = null;
               return;
            }

            if (this.c != null) {
               if (!this.c.I) {
                  this.s = this.c.s;
                  double var32 = this.c.K;
                  this.t = this.c.aR().b + var32 * 0.8;
                  this.u = this.c.u;
                  return;
               }

               this.c = null;
            }
         }

         if (this.a > 0) {
            this.a--;
         }

         if (this.as) {
            if (this.o.p(new cj(this.g, this.h, this.i)).c() == this.ar) {
               this.at++;
               if (this.at == 1200) {
                  this.J();
               }

               return;
            }

            this.as = false;
            this.v = this.v * (this.V.nextFloat() * 0.2F);
            this.w = this.w * (this.V.nextFloat() * 0.2F);
            this.x = this.x * (this.V.nextFloat() * 0.2F);
            this.at = 0;
            this.au = 0;
         } else {
            this.au++;
         }

         aui var29 = new aui(this.s, this.t, this.u);
         aui var2 = new aui(this.s + this.v, this.t + this.w, this.u + this.x);
         auh var33 = this.o.a(var29, var2);
         var29 = new aui(this.s, this.t, this.u);
         var2 = new aui(this.s + this.v, this.t + this.w, this.u + this.x);
         if (var33 != null) {
            var2 = new aui(var33.c.a, var33.c.b, var33.c.c);
         }

         pk var4 = null;
         List var34 = this.o.b(this, this.aR().a(this.v, this.w, this.x).b(1.0, 1.0, 1.0));
         double var6 = 0.0;

         for (int var8 = 0; var8 < var34.size(); var8++) {
            pk var9 = (pk)var34.get(var8);
            if (var9.ad() && (var9 != this.b || this.au >= 5)) {
               float var10 = 0.3F;
               aug var11 = var9.aR().b(var10, var10, var10);
               auh var12 = var11.a(var29, var2);
               if (var12 != null) {
                  double var13 = var29.g(var12.c);
                  if (var13 < var6 || var6 == 0.0) {
                     var4 = var9;
                     var6 = var13;
                  }
               }
            }
         }

         if (var4 != null) {
            var33 = new auh(var4);
         }

         if (var33 != null) {
            if (var33.d != null) {
               if (var33.d.a(ow.a(this, this.b), 0.0F)) {
                  this.c = var33.d;
               }

               if (this.o.D && !this.hasHitEntity) {
                  this.hasHitEntity = true;
                  Wrapper.getInstance().getActiveModProfile().getPvpInfo().a((UR)this.getBadlionEntity(), var33.d.getBadlionEntity());
               }
            } else {
               if (!this.hasHitGround && this.o.D) {
                  this.hasHitGround = true;
                  Wrapper.getInstance().getActiveModProfile().getPvpInfo().a((UR)this.getBadlionEntity());
               }

               this.as = true;
            }
         }

         if (!this.as) {
            this.d(this.v, this.w, this.x);
            float var35 = ns.a(this.v * this.v + this.x * this.x);
            this.y = (float)(ns.b(this.v, this.x) * 180.0 / (float) Math.PI);
            this.z = (float)(ns.b(this.w, var35) * 180.0 / (float) Math.PI);

            while (this.z - this.B < -180.0F) {
               this.B -= 360.0F;
            }

            while (this.z - this.B >= 180.0F) {
               this.B += 360.0F;
            }

            while (this.y - this.A < -180.0F) {
               this.A -= 360.0F;
            }

            while (this.y - this.A >= 180.0F) {
               this.A += 360.0F;
            }

            this.z = this.B + (this.z - this.B) * 0.2F;
            this.y = this.A + (this.y - this.A) * 0.2F;
            float var36 = 0.92F;
            if (this.C || this.D) {
               var36 = 0.5F;
            }

            byte var37 = 5;
            double var38 = 0.0;

            for (int var39 = 0; var39 < var37; var39++) {
               aug var14 = this.aR();
               double var15 = var14.e - var14.b;
               double var17 = var14.b + var15 * var39 / var37;
               double var19 = var14.b + var15 * (var39 + 1) / var37;
               aug var21 = new aug(var14.a, var17, var14.c, var14.d, var19, var14.f);
               if (this.o.b(var21, arm.h)) {
                  var38 += 1.0 / var37;
               }
            }

            if (this.isThePlayerAngler() && !this.hasHitWater && (var38 > 0.0 || this.at())) {
               ais.bhK.aOc();
               ais.bhK.fC(this.at());
               this.hasHitWater = true;
            }

            if (!this.o.D && var38 > 0.0) {
               le var40 = (le)this.o;
               int var42 = 1;
               cj var43 = new cj(this).a();
               if (this.V.nextFloat() < 0.25F && this.o.C(var43)) {
                  var42 = 2;
               }

               if (this.V.nextFloat() < 0.5F && !this.o.i(var43)) {
                  var42--;
               }

               if (this.av > 0) {
                  this.av--;
                  if (this.av <= 0) {
                     this.aw = 0;
                     this.ax = 0;
                  }
               } else if (this.ax > 0) {
                  this.ax -= var42;
                  if (this.ax <= 0) {
                     this.w -= 0.2F;
                     this.a("random.splash", 0.25F, 1.0F + (this.V.nextFloat() - this.V.nextFloat()) * 0.4F);
                     float var16 = ns.c(this.aR().b);
                     var40.a(cy.e, this.s, var16 + 1.0F, this.u, (int)(1.0F + this.J * 20.0F), this.J, 0.0, this.J, 0.2F);
                     var40.a(cy.g, this.s, var16 + 1.0F, this.u, (int)(1.0F + this.J * 20.0F), this.J, 0.0, this.J, 0.2F);
                     this.av = ns.a(this.V, 10, 30);
                  } else {
                     this.ay = (float)(this.ay + this.V.nextGaussian() * 4.0);
                     float var44 = this.ay * (float) (Math.PI / 180.0);
                     float var46 = ns.a(var44);
                     float var18 = ns.b(var44);
                     double var49 = this.s + var46 * this.ax * 0.1F;
                     double var51 = ns.c(this.aR().b) + 1.0F;
                     double var23 = this.u + var18 * this.ax * 0.1F;
                     afh var25 = var40.p(new cj((int)var49, (int)var51 - 1, (int)var23)).c();
                     if (var25 == afi.j || var25 == afi.i) {
                        if (this.V.nextFloat() < 0.15F) {
                           var40.a(cy.e, var49, var51 - 0.1F, var23, 1, var46, 0.1, var18, 0.0);
                        }

                        float var26 = var46 * 0.04F;
                        float var27 = var18 * 0.04F;
                        var40.a(cy.g, var49, var51, var23, 0, var27, 0.01, -var26, 1.0);
                        var40.a(cy.g, var49, var51, var23, 0, -var27, 0.01, var26, 1.0);
                     }
                  }
               } else if (this.aw > 0) {
                  this.aw -= var42;
                  float var45 = 0.15F;
                  if (this.aw < 20) {
                     var45 = (float)(var45 + (20 - this.aw) * 0.05);
                  } else if (this.aw < 40) {
                     var45 = (float)(var45 + (40 - this.aw) * 0.02);
                  } else if (this.aw < 60) {
                     var45 = (float)(var45 + (60 - this.aw) * 0.01);
                  }

                  if (this.V.nextFloat() < var45) {
                     float var47 = ns.a(this.V, 0.0F, 360.0F) * (float) (Math.PI / 180.0);
                     float var48 = ns.a(this.V, 25.0F, 60.0F);
                     double var50 = this.s + ns.a(var47) * var48 * 0.1F;
                     double var52 = ns.c(this.aR().b) + 1.0F;
                     double var53 = this.u + ns.b(var47) * var48 * 0.1F;
                     afh var54 = var40.p(new cj((int)var50, (int)var52 - 1, (int)var53)).c();
                     if (var54 == afi.j || var54 == afi.i) {
                        var40.a(cy.f, var50, var52, var53, 2 + this.V.nextInt(2), 0.1F, 0.0, 0.1F, 0.0);
                     }
                  }

                  if (this.aw <= 0) {
                     this.ay = ns.a(this.V, 0.0F, 360.0F);
                     this.ax = ns.a(this.V, 20, 80);
                  }
               } else {
                  this.aw = ns.a(this.V, 100, 900);
                  this.aw = this.aw - ack.h(this.b) * 20 * 5;
               }

               if (this.av > 0) {
                  this.w = this.w - this.V.nextFloat() * this.V.nextFloat() * this.V.nextFloat() * 0.2;
               }
            }

            double var41 = var38 * 2.0 - 1.0;
            this.w += 0.04F * var41;
            if (var38 > 0.0) {
               var36 = (float)(var36 * 0.9);
               this.w *= 0.8;
            }

            this.v *= var36;
            this.w *= var36;
            this.x *= var36;
            this.b(this.s, this.t, this.u);
         }
      }

      if (this.c instanceof wn && this.c != this.b) {
         db.getInstance().getWrapper().getActiveModProfile().getOofMod().axv().a(this.b.getBadlionEntity(), ((wn)this.c).getBadlionEntity(), afB.ROD);
      }
   }

   @Override
   public void b(dn var1) {
      var1.a("xTile", (short)this.g);
      var1.a("yTile", (short)this.h);
      var1.a("zTile", (short)this.i);
      jy var2 = (jy)afh.c.c(this.ar);
      var1.a("inTile", var2 == null ? "" : var2.toString());
      var1.a("shake", (byte)this.a);
      var1.a("inGround", (byte)(this.as ? 1 : 0));
   }

   @Override
   public void a(dn var1) {
      this.g = var1.e("xTile");
      this.h = var1.e("yTile");
      this.i = var1.e("zTile");
      if (var1.b("inTile", 8)) {
         this.ar = afh.b(var1.j("inTile"));
      } else {
         this.ar = afh.c(var1.d("inTile") & 255);
      }

      this.a = var1.d("shake") & 255;
      this.as = var1.d("inGround") == 1;
   }

   public int l() {
      if (this.o.D) {
         if (!this.hasHitEntity && !this.hasHitGround) {
            Wrapper.getInstance().getActiveModProfile().getPvpInfo().a((UN)this.getBadlionEntity());
         }

         return 0;
      } else {
         byte var1 = 0;
         if (this.c != null) {
            double var2 = this.b.s - this.s;
            double var4 = this.b.t - this.t;
            double var6 = this.b.u - this.u;
            double var8 = ns.a(var2 * var2 + var4 * var4 + var6 * var6);
            double var10 = 0.1;
            this.c.v += var2 * var10;
            this.c.w = this.c.w + (var4 * var10 + ns.a(var8) * 0.08);
            this.c.x += var6 * var10;
            var1 = 3;
         } else if (this.av > 0) {
            uz var13 = new uz(this.o, this.s, this.t, this.u, this.m());
            double var3 = this.b.s - this.s;
            double var5 = this.b.t - this.t;
            double var7 = this.b.u - this.u;
            double var9 = ns.a(var3 * var3 + var5 * var5 + var7 * var7);
            double var11 = 0.1;
            var13.v = var3 * var11;
            var13.w = var5 * var11 + ns.a(var9) * 0.08;
            var13.x = var7 * var11;
            this.o.d(var13);
            this.b.o.d(new pp(this.b.o, this.b.s, this.b.t + 0.5, this.b.u + 0.5, this.V.nextInt(6) + 1));
            var1 = 1;
         }

         if (this.as) {
            var1 = 2;
         }

         this.J();
         this.b.bG = null;
         return var1;
      }
   }

   private zx m() {
      float var1 = this.o.s.nextFloat();
      int var2 = ack.g(this.b);
      int var3 = ack.h(this.b);
      float var4 = 0.1F - var2 * 0.025F - var3 * 0.01F;
      float var5 = 0.05F + var2 * 0.01F - var3 * 0.01F;
      var4 = ns.a(var4, 0.0F, 1.0F);
      var5 = ns.a(var5, 0.0F, 1.0F);
      if (var1 < var4) {
         this.b.b(na.D);
         return ((us)oa.a(this.V, d)).a(this.V);
      } else {
         var1 -= var4;
         if (var1 < var5) {
            this.b.b(na.E);
            return ((us)oa.a(this.V, e)).a(this.V);
         } else {
            float var6 = var1 - var5;
            this.b.b(na.C);
            return ((us)oa.a(this.V, f)).a(this.V);
         }
      }
   }

   @Override
   public void J() {
      super.J();
      if (this.isThePlayerAngler()) {
         ais.bhK.E((Runnable)null);
      }

      if (this.b != null) {
         this.b.bG = null;
      }
   }

   public boolean isThePlayerAngler() {
      bew var1 = ave.A().h;
      return this.b != null && this.b.aK() != null && var1 != null && this.b.aK().equals(var1.aK());
   }
}
