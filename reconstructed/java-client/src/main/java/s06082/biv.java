package mc;
import net.badlion.a.LH;
import net.badlion.a.Xl;
import net.badlion.a.aEH;
import net.badlion.a.afa;
import net.badlion.a.ais;
import net.badlion.a.ap;
import net.badlion.a.db;
import net.badlion.a.gI;
import net.badlion.client.Wrapper;
import net.badlion.clientcommon.hooks.m;
import net.badlion.clientcommon.util.ao;
import net.badlion.clientcommon.util.bS;
import net.badlion.clientcommon.util.h;
import org.lwjgl.opengl.GL11;

public abstract class biv<T extends pk> {
   private static final jy a = new jy("textures/misc/shadow.png");
   protected final biu b;
   public float c;
   public float d = 1.0F;

   protected biv(biu var1) {
      this.b = var1;
   }

   public boolean a(T var1, bia var2, double var3, double var5, double var7) {
      if (!var1.h(var3, var5, var7)) {
         return false;
      } else if (var1.ah) {
         return true;
      } else {
         aug var9 = var1.aR();
         if (var9.b() || var9.a() == 0.0) {
            var9 = var1.getRawBoundingBoxMirror().set(var1.s - 2.0, var1.t - 2.0, var1.u - 2.0, var1.s + 2.0, var1.t + 2.0, var1.u + 2.0);
         }

         return var2.a(var9);
      }
   }

   public void a(T var1, double var2, double var4, double var6, float var8, float var9) {
      this.a((T)var1, var2, var4, var6);
   }

   protected boolean b(T var1) {
      return var1.aO() && var1.l_();
   }

protected void a(T var1, double var2, double var4, double var6) {
      if (this.b((T)var1)) {
         this.a((T)var1, var1.getCachedFormattedName(), var2, var4, var6, 64);
      }
   }

   protected boolean bQ(T var1) {
      return var1.aO() && var1.l_();
   }

   protected void a(T var1, double var2, double var4, double var6, String var8, float var9, double var10) {
      this.a((T)var1, var8, var2, var4, var6, 64);
   }

   protected abstract jy a(T var1);

   protected boolean c(T var1) {
      jy var2 = this.a((T)var1);
      if (var2 == null) {
         return false;
      } else {
         this.a(var2);
         return true;
      }
   }

   public void a(jy var1) {
      this.b.a.a(var1);
   }

   private void a(pk var1, double var2, double var4, double var6, float var8) {
      if (!db.getInstance().fC().ayv() || var1.F() != -100 && !var1.equals(ave.A().ac())) {
         bfl.f();
         bmh var9 = ave.A().T();
         bmi var10 = var9.a("minecraft:blocks/fire_layer_0");
         bmi var11 = var9.a("minecraft:blocks/fire_layer_1");
         bfl.E();
         bfl.b((float)var2, (float)var4, (float)var6);
         float var12 = var1.J * 1.4F;
         bfl.a(var12, var12, var12);
         bfx var13 = bfx.a();
         bfd var14 = var13.c();
         float var15 = 0.5F;
         float var16 = 0.0F;
         float var17 = var1.K / var12;
         float var18 = (float)(var1.t - var1.aR().b);
         bfl.b(-this.b.e, 0.0F, 1.0F, 0.0F);
         bfl.b(0.0F, 0.0F, -0.3F + (int)var17 * 0.02F);
         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
         float var19 = 0.0F;
         int var20 = 0;
         var14.a(7, bms.g);

         while (var17 > 0.0F) {
            bmi var21 = var20 % 2 == 0 ? var10 : var11;
            this.a(bmh.g);
            float var22 = var21.e();
            float var23 = var21.g();
            float var24 = var21.f();
            float var25 = var21.h();
            if (var20 / 2 % 2 == 0) {
               float var26 = var24;
               var24 = var22;
               var22 = var26;
            }

            var14.b((double)(var15 - var16), (double)(0.0F - var18), (double)var19).a((double)var24, (double)var25).d();
            var14.b((double)(-var15 - var16), (double)(0.0F - var18), (double)var19).a((double)var22, (double)var25).d();
            var14.b((double)(-var15 - var16), (double)(1.4F - var18), (double)var19).a((double)var22, (double)var23).d();
            var14.b((double)(var15 - var16), (double)(1.4F - var18), (double)var19).a((double)var24, (double)var23).d();
            var17 -= 0.45F;
            var18 -= 0.45F;
            var15 *= 0.9F;
            var19 += 0.03F;
            var20++;
         }

         var13.b();
         bfl.F();
         bfl.e();
      }
   }

   private void c(pk var1, double var2, double var4, double var6, float var8, float var9) {
      if (!db.getInstance().fC().ayv() || var1.F() != -100 && !var1.equals(ave.A().ac())) {
         bfl.l();
         bfl.b(770, 771);
         this.b.a.a(a);
         adm var10 = this.a();
         bfl.a(false);
         float var11 = this.c;
         if (var1 instanceof ps) {
            ps var12 = (ps)var1;
            var11 *= var12.bT();
            if (var12.j_()) {
               var11 *= 0.5F;
            }
         }

         if (ais.s(var1.getBadlionEntity())) {
            float var35 = ais.t(var1.getBadlionEntity());
            var11 *= var35;
         }

         double var36 = var1.P + (var1.s - var1.P) * var9;
         double var14 = var1.Q + (var1.t - var1.Q) * var9;
         double var16 = var1.R + (var1.u - var1.R) * var9;
         int var18 = ns.c(var36 - var11);
         int var19 = ns.c(var36 + var11);
         int var20 = ns.c(var14 - var11);
         int var21 = ns.c(var14);
         int var22 = ns.c(var16 - var11);
         int var23 = ns.c(var16 + var11);
         double var24 = var2 - var36;
         double var26 = var4 - var14;
         double var28 = var6 - var16;
         bfx var30 = bfx.a();
         bfd var31 = var30.c();
         var31.a(7, bms.i);

         for (cj var33 : cj.b(new cj(var18, var20, var22), new cj(var19, var21, var23))) {
            afh var34 = var10.getBlockState(var33.n(), var33.o() - 1, var33.p()).c();
            if (var34.b() != -1 && var10.l(var33) > 3) {
               this.a(var34, var2, var4, var6, var33, var8, var11, var24, var26, var28);
            }
         }

         var30.b();
         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
         bfl.k();
         bfl.a(true);
      }
   }

   private adm a() {
      return this.b.b;
   }

   private void a(afh var1, double var2, double var4, double var6, cj var8, float var9, float var10, double var11, double var13, double var15) {
      if (var1.d()) {
         bfx var17 = bfx.a();
         bfd var18 = var17.c();
         double var19 = (var9 - (var4 - (var8.o() + var13)) / 2.0) * 0.5 * this.a().o(var8);
         if (var19 >= 0.0) {
            if (var19 > 1.0) {
               var19 = 1.0;
            }

            double var21 = var8.n() + var1.B() + var11;
            double var23 = var8.n() + var1.C() + var11;
            double var25 = var8.o() + var1.D() + var13 + 0.015625;
            double var27 = var8.p() + var1.F() + var15;
            double var29 = var8.p() + var1.G() + var15;
            float var31 = (float)((var2 - var21) / 2.0 / var10 + 0.5);
            float var32 = (float)((var2 - var23) / 2.0 / var10 + 0.5);
            float var33 = (float)((var6 - var27) / 2.0 / var10 + 0.5);
            float var34 = (float)((var6 - var29) / 2.0 / var10 + 0.5);
            var18.b(var21, var25, var27).a((double)var31, (double)var33).a(1.0F, 1.0F, 1.0F, (float)var19).d();
            var18.b(var21, var25, var29).a((double)var31, (double)var34).a(1.0F, 1.0F, 1.0F, (float)var19).d();
            var18.b(var23, var25, var29).a((double)var32, (double)var34).a(1.0F, 1.0F, 1.0F, (float)var19).d();
            var18.b(var23, var25, var27).a((double)var32, (double)var33).a(1.0F, 1.0F, 1.0F, (float)var19).d();
         }
      }
   }

   public static void a(aug var0, double var1, double var3, double var5) {
      bfl.x();
      bfx var7 = bfx.a();
      bfd var8 = var7.c();
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      var8.c(var1, var3, var5);
      var8.a(7, bms.h);
      var8.b(var0.a, var0.e, var0.c).c(0.0F, 0.0F, -1.0F).d();
      var8.b(var0.d, var0.e, var0.c).c(0.0F, 0.0F, -1.0F).d();
      var8.b(var0.d, var0.b, var0.c).c(0.0F, 0.0F, -1.0F).d();
      var8.b(var0.a, var0.b, var0.c).c(0.0F, 0.0F, -1.0F).d();
      var8.b(var0.a, var0.b, var0.f).c(0.0F, 0.0F, 1.0F).d();
      var8.b(var0.d, var0.b, var0.f).c(0.0F, 0.0F, 1.0F).d();
      var8.b(var0.d, var0.e, var0.f).c(0.0F, 0.0F, 1.0F).d();
      var8.b(var0.a, var0.e, var0.f).c(0.0F, 0.0F, 1.0F).d();
      var8.b(var0.a, var0.b, var0.c).c(0.0F, -1.0F, 0.0F).d();
      var8.b(var0.d, var0.b, var0.c).c(0.0F, -1.0F, 0.0F).d();
      var8.b(var0.d, var0.b, var0.f).c(0.0F, -1.0F, 0.0F).d();
      var8.b(var0.a, var0.b, var0.f).c(0.0F, -1.0F, 0.0F).d();
      var8.b(var0.a, var0.e, var0.f).c(0.0F, 1.0F, 0.0F).d();
      var8.b(var0.d, var0.e, var0.f).c(0.0F, 1.0F, 0.0F).d();
      var8.b(var0.d, var0.e, var0.c).c(0.0F, 1.0F, 0.0F).d();
      var8.b(var0.a, var0.e, var0.c).c(0.0F, 1.0F, 0.0F).d();
      var8.b(var0.a, var0.b, var0.f).c(-1.0F, 0.0F, 0.0F).d();
      var8.b(var0.a, var0.e, var0.f).c(-1.0F, 0.0F, 0.0F).d();
      var8.b(var0.a, var0.e, var0.c).c(-1.0F, 0.0F, 0.0F).d();
      var8.b(var0.a, var0.b, var0.c).c(-1.0F, 0.0F, 0.0F).d();
      var8.b(var0.d, var0.b, var0.c).c(1.0F, 0.0F, 0.0F).d();
      var8.b(var0.d, var0.e, var0.c).c(1.0F, 0.0F, 0.0F).d();
      var8.b(var0.d, var0.e, var0.f).c(1.0F, 0.0F, 0.0F).d();
      var8.b(var0.d, var0.b, var0.f).c(1.0F, 0.0F, 0.0F).d();
      var7.b();
      var8.c(0.0, 0.0, 0.0);
      bfl.w();
   }

   public void b(pk var1, double var2, double var4, double var6, float var8, float var9) {
      if (this.b.g != null) {
         if (this.b.g.W && this.c > 0.0F && !var1.ax() && this.b.a()) {
            double var10 = this.b.b(var1.s, var1.t, var1.u);
            float var12 = (float)((1.0 - var10 / 256.0) * this.d);
            if (var12 > 0.0F) {
               this.c(var1, var2, var4, var6, var12, var9);
            }
         }

         boolean var16 = false;
         if (ais.s(var1.getBadlionEntity())) {
            float var11 = ais.t(var1.getBadlionEntity());
            bfl.E();
            bfl.b(var2, var4, var6);
            bfl.a(var11, var11, var11);
            bfl.b(-var2, -var4, -var6);
            var16 = true;
         }

         try {
            if (!var1.aJ() || var1 instanceof wn && ((wn)var1).v()) {
               return;
            }

            if (!Wrapper.getInstance().getActiveModProfile().getPackTweaks().aru() || !(var1 instanceof py)) {
               this.a(var1, var2, var4, var6, var9);
               return;
            }
         } finally {
            if (var16) {
               bfl.F();
            }
         }
      }
   }

   public avn c() {
      return this.b.c();
   }

   protected void a(T var1, String var2, double var3, double var5, double var7, int var9) {
      afa var10 = db.getInstance().getWrapper().getActiveModProfile().getNameTags();
      if (!var10.o(var1.getBadlionEntity())) {
         if (!(var1 instanceof wn)
            || !((wn)var1).controller.cB()
            || !Wrapper.getInstance().getActiveModProfile().getBetterframesConfig().getHideNameTagsInEmotes().getValue()) {
            float var11 = 1.0F;
            if (ais.s(var1.getBadlionEntity())) {
               var11 = ais.t(var1.getBadlionEntity());
            }

            boolean var12 = var1 instanceof wn;
            if (var12) {
               String var13 = var1.getCachedFormattedName();
               var12 = var13 == var2 || var2.contains(var13);
            }

            int var41 = aEH.getExtraTagWidth(var1.getBadlionEntity(), var10.isBadlionFont(), var12);
            boolean var14 = var12 && var1.aK().equals(afa.awU()) && var10.awJ().isEnabled();
            double var15 = var1.h(this.b.c);
            if (var15 <= var9 * var9) {
               bS var17 = var1.renderNameCache;
               ao var18 = var1.rewriteCache;
               boolean var19 = false;
               if (var1 instanceof um
                  && db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().triviaAskerSolver.aUZ()
                  && var1.l_()
                  && ave.A().h != null
                  && var1.h(ave.A().h) < 70.0) {
                  var19 = true;
               }

               if (!var10.isBadlionFont() && db.kG.a(var1.nameTagHolder.aBu)) {
                  byte var42 = -1;
                  var17.t(var2, var19);
                  var18.O(var17.bBg());
                  boolean var43 = h.cCx;
                  h.cCx = true;
                  int var44 = var18.getWidth();
                  h.cCx = var43;
                  db.kG
                     .a(
                        var1.aK(),
                        var1.nameTagHolder.aBu,
                        var18.bBh(),
                        var3,
                        var5 + var1.K * var11 + 0.5,
                        var7,
                        var1 instanceof wn,
                        var44 + var41 * 2,
                        var42,
                        var12
                     );
               } else {
                  avn var20 = this.c();
                  float var21 = 1.6F;
                  float var22 = 0.016666668F * var21;
                  bfl.E();
                  bfl.b((float)var3 + 0.0F, (float)var5 + var1.K * var11 + 0.5F, (float)var7);
                  GL11.glNormal3f(0.0F, 1.0F, 0.0F);
                  bfl.b(-db.minecraft.getRenderManager().getPlayerViewY(), 0.0F, 1.0F, 0.0F);
                  bfl.b(db.minecraft.getRenderManager().getPlayerViewX(), 1.0F, 0.0F, 0.0F);
                  bfl.a(-var22, -var22, var22);
                  bfl.f();
                  bfl.a(false);
                  bfl.i();
                  bfl.l();
                  bfl.a(770, 771, 1, 0);
                  bfl.a(516, 0.0F);
                  bfx var23 = bfx.a();
                  bfd var24 = var23.c();
                  byte var25 = 0;
                  if (var2.equals("deadmau5")) {
                     var25 = -10;
                  }

                  var17.t(var2, var19);
                  var18.O(var17.bBg());
                  Xl var26 = var18.bBh();
                  var2 = var18.bBk();
                  int var27 = var20.a(var2) / 2 + var41;
                  LH.f(var1.aK());

                  try {
                     m.apc = var1.nametagTextColor == null ? -1 : var1.nametagTextColor.brc();
                     if (var1 instanceof wn) {
                        if (m.a(var1.aK(), var26)) {
                           bfl.F();
                           if (!db.kG.a(null)) {
                              bfl.f();
                              ap.b((wn)var1, db.minecraft.UR().ake());
                              bfl.e();
                              db.minecraft.Va().dK(true);
                           }

                           return;
                        }
                     } else if (m.e(var26)) {
                        bfl.F();
                        return;
                     }
                  } finally {
                     m.apc = -1;
                  }

                  int var28 = -var27 - 1;
                  int var29 = -1 + var25;
                  int var30 = var27 + 1;
                  int var31 = 8 + var25;
                  if (var1 instanceof wn) {
                     LH.bC(0.125F);
                     LH.a(null, var28, var30, var29, var31);
                     LH.Mo();
                     bfl.j();
                     bfl.a(true);
                     LH.a(null, var28, var30, var29, var31);
                     bfl.w();
                     bfl.i();
                  }

                  LH.f(null);
                  if (var10.isEnabled()) {
                     if (var10.awQ()) {
                        gI.b(var28, var29, var30 - var28, var31 - var29, 1.0F, var10.Ic());
                     } else {
                        db.iY.a(var28, var29, var30, var31, var10.Ic());
                     }
                  } else {
                     bfl.x();
                     var24.a(7, bms.f);
                     var24.b((double)var28, (double)var29, 0.0).a(0.0F, 0.0F, 0.0F, 0.25F).d();
                     var24.b((double)var28, (double)var31, 0.0).a(0.0F, 0.0F, 0.0F, 0.25F).d();
                     var24.b((double)var30, (double)var31, 0.0).a(0.0F, 0.0F, 0.0F, 0.25F).d();
                     var24.b((double)var30, (double)var29, 0.0).a(0.0F, 0.0F, 0.0F, 0.25F).d();
                     var23.b();
                  }

                  boolean var32 = var10.awH();
                  int var33 = -1;
                  int var34 = 553648127;
                  if (var14) {
                     var33 = var10.awJ().brc();
                     var34 = var33 & 16777215 | 536870912;
                  }

                  var20.rendering3D = true;
                  bfl.w();
                  float var35 = -var20.a(var2) / 2.0F + var41;
                  int var36 = var1.nametagTextColor == null ? var33 : var1.nametagTextColor.brc();
                  int var37 = var1.nametagTextColor == null ? var34 : var1.nametagTextColor.brc() & 16777215 | 536870912;
                  if (!var14 || !m.a(var2, var35, var25, var32, var33, var36, false)) {
                     var20.a(var2, var35, var25, var37, var32);
                     bfl.j();
                     bfl.a(true);
                     var20.a(var2, var35, var25, var36, var32);
                  }

                  bfl.e();
                  bfl.k();
                  bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
                  bfl.F();
                  var20.rendering3D = false;
                  if (var12 && !db.kG.a(null)) {
                     bfl.f();
                     ap.b((wn)var1, db.minecraft.UR().ake());
                     bfl.e();
                     db.minecraft.Va().dK(true);
                  }

                  bfl.a(516, 0.1F);
                  return;
               }
            }
         }
      }
   }

   public biu d() {
      return this.b;
   }
}
