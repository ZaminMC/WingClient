package mc;
import java.util.BitSet;
import java.util.List;
import java.util.Map;
import net.badlion.a.R;
import net.badlion.a.aQE;
import net.badlion.a.aQt;
import net.badlion.a.ais;
import net.badlion.a.akC;
import net.badlion.a.bY;
import net.badlion.a.cM;
import net.badlion.a.db;
import net.badlion.client.Wrapper;
import net.badlion.clientcommon.mods.render.aQ;
import net.badlion.clientcommon.util.W;

public class bgf {
   public boolean a(adq var1, boq var2, alz var3, cj var4, bfd var5) {
      afh var6 = var3.c();
      var6.a(var1, var4);
      return this.a(var1, var2, var3, var4, var5, true);
   }

   public boolean a(adq var1, boq var2, alz var3, cj var4, bfd var5, boolean var6) {
      boolean var7 = ave.x() && var3.c().r() == 0 && var2.b();

      try {
         afh var8 = var3.c();
         return var7
            ? this.renderModelAmbientOcclusion(var1, var3, var2, var8, var4, var5, var6)
            : this.renderModelStandard(var1, var3, var2, var8, var4, var5, var6);
      } catch (Throwable var11) {
         b var9 = b.a(var11, "Tesselating block model");
         c var10 = var9.a("Block model being tesselated");
         c.a(var10, var4, var3);
         var10.a("Using AO", var7);
         throw new e(var9);
      }
   }

   public boolean renderModelAmbientOcclusion(adq var1, alz var2, boq var3, afh var4, cj var5, bfd var6, boolean var7) {
      if (Wrapper.checkClearglassBlock(var4, var1, var5)) {
         return true;
      } else {
         boolean var8 = false;
         float[] var9 = new float[cq.values().length * 2];
         BitSet var10 = new BitSet(3);
         bgf.bAO var11 = new bgf.bAO();

         for (cq var15 : cq.values()) {
            List var16 = var3.a(var15);
            if (!var16.isEmpty()) {
               cj var17 = var5.a(var15);
               if (!var7 || var4.a(var1, var17, var15)) {
                  if (var6 instanceof cM) {
                     ((cM)var6).c(var15);
                  }

                  this.renderModelAmbientOcclusionQuads(var1, var2, var4, var5, var6, var16, var9, var10, var11);
                  var8 = true;
               }
            }
         }

         List var18 = var3.a();
         if (var18.size() > 0) {
            this.renderModelAmbientOcclusionQuads(var1, var2, var4, var5, var6, var18, var9, var10, var11);
            var8 = true;
         }

         return var8;
      }
   }

   public boolean renderModelStandard(adq var1, alz var2, boq var3, afh var4, cj var5, bfd var6, boolean var7) {
      if (Wrapper.checkClearglassBlock(var4, var1, var5)) {
         return true;
      } else {
         boolean var8 = false;
         BitSet var9 = new BitSet(3);

         for (cq var13 : cq.values()) {
            List var14 = var3.a(var13);
            if (!var14.isEmpty()) {
               cj var15 = var5.a(var13);
               if (!var7 || var4.a(var1, var15, var13)) {
                  int var16 = var4.c(var1, var15);
                  if (var6 instanceof cM) {
                     ((cM)var6).c(var13);
                  }

                  this.renderModelStandardQuads(var1, var2, var4, var5, var13, var16, false, var6, var14, var9);
                  var8 = true;
               }
            }
         }

         List var17 = var3.a();
         if (var17.size() > 0) {
            this.renderModelStandardQuads(var1, var2, var4, var5, (cq)null, -1, true, var6, var17, var9);
            var8 = true;
         }

         return var8;
      }
   }

   private void renderModelAmbientOcclusionQuads(adq var1, alz var2, afh var3, cj var4, bfd var5, List<bgg> var6, float[] var7, BitSet var8, bgf.bAO var9) {
      double var10 = var4.n();
      double var12 = var4.o();
      double var14 = var4.p();
      afh.a var16 = var3.R();
      if (var16 != afh.a.a) {
         long var17 = ns.a(var4);
         var10 += ((float)(var17 >> 16 & 15L) / 15.0F - 0.5) * 0.5;
         var14 += ((float)(var17 >> 24 & 15L) / 15.0F - 0.5) * 0.5;
         if (var16 == afh.a.c) {
            var12 += ((float)(var17 >> 20 & 15L) / 15.0F - 1.0) * 0.2;
         }
      }

      for (bgg var18 : var6) {
         if (var5 instanceof cM) {
            ((cM)var5).c(var18.d());
         }

         this.a(var3, var18.a(), var18.d(), var7, var8);
         var9.a(var1, var3, var4, var18.d(), var7, var8);
         var5.a(var18.a());
         var5.a(var9.c[0], var9.c[1], var9.c[2], var9.c[3]);
         if (var18.b()) {
            int var19 = var3.a(var1, var4, var18.c());
            if (bfk.a) {
               var19 = bml.c(var19);
            }

            float var20 = (var19 >> 16 & 0xFF) / 255.0F;
            float var21 = (var19 >> 8 & 0xFF) / 255.0F;
            float var22 = (var19 & 0xFF) / 255.0F;
            if (R.applyBiomeBlockBlending(var3, var1, var4, var5, var20, var21, var22, var9.b)) {
               var5.a(var9.b[0] * var20, var9.b[0] * var21, var9.b[0] * var22, 4);
               var5.a(var9.b[1] * var20, var9.b[1] * var21, var9.b[1] * var22, 3);
               var5.a(var9.b[2] * var20, var9.b[2] * var21, var9.b[2] * var22, 2);
               var5.a(var9.b[3] * var20, var9.b[3] * var21, var9.b[3] * var22, 1);
            }
         } else {
            var5.a(var9.b[0], var9.b[0], var9.b[0], 4);
            var5.a(var9.b[1], var9.b[1], var9.b[1], 3);
            var5.a(var9.b[2], var9.b[2], var9.b[2], 2);
            var5.a(var9.b[3], var9.b[3], var9.b[3], 1);
         }

         ais var24 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
         if (var24.aDe() && (var2.c() instanceof agg || var2.c() instanceof ajz)) {
            int var25 = 0;
            if (var2.c() instanceof ajz) {
               amo var26 = bY.a(var2, "variant");
               if (var26 != null && var2.b(var26) == ajzNames.C) {
                  var25 = W.c(var24.cracakedStoneBrickColor.Ay());
               }
            } else {
               var25 = W.c(var24.dispenserColor.Ay());
            }

            if (var25 != 0) {
               var5.a(var25);
            }
         }

         var5.a(var10, var12, var14);
      }
   }

   private void a(afh var1, int[] var2, cq var3, float[] var4, BitSet var5) {
      float var6 = 32.0F;
      float var7 = 32.0F;
      float var8 = 32.0F;
      float var9 = -32.0F;
      float var10 = -32.0F;
      float var11 = -32.0F;

      for (int var12 = 0; var12 < 4; var12++) {
         float var13 = Float.intBitsToFloat(var2[var12 * 7]);
         float var14 = Float.intBitsToFloat(var2[var12 * 7 + 1]);
         float var15 = Float.intBitsToFloat(var2[var12 * 7 + 2]);
         var6 = Math.min(var6, var13);
         var7 = Math.min(var7, var14);
         var8 = Math.min(var8, var15);
         var9 = Math.max(var9, var13);
         var10 = Math.max(var10, var14);
         var11 = Math.max(var11, var15);
      }

      if (var4 != null) {
         var4[cq.e.a()] = var6;
         var4[cq.f.a()] = var9;
         var4[cq.a.a()] = var7;
         var4[cq.b.a()] = var10;
         var4[cq.c.a()] = var8;
         var4[cq.d.a()] = var11;
         var4[cq.e.a() + cq.values().length] = 1.0F - var6;
         var4[cq.f.a() + cq.values().length] = 1.0F - var9;
         var4[cq.a.a() + cq.values().length] = 1.0F - var7;
         var4[cq.b.a() + cq.values().length] = 1.0F - var10;
         var4[cq.c.a() + cq.values().length] = 1.0F - var8;
         var4[cq.d.a() + cq.values().length] = 1.0F - var11;
      }

      float var16 = 1.0E-4F;
      float var17 = 0.9999F;
      switch (var3) {
         case a:
            var5.set(1, var6 >= 1.0E-4F || var8 >= 1.0E-4F || var9 <= 0.9999F || var11 <= 0.9999F);
            var5.set(0, (var7 < 1.0E-4F || var1.d()) && var7 == var10);
            break;
         case b:
            var5.set(1, var6 >= 1.0E-4F || var8 >= 1.0E-4F || var9 <= 0.9999F || var11 <= 0.9999F);
            var5.set(0, (var10 > 0.9999F || var1.d()) && var7 == var10);
            break;
         case c:
            var5.set(1, var6 >= 1.0E-4F || var7 >= 1.0E-4F || var9 <= 0.9999F || var10 <= 0.9999F);
            var5.set(0, (var8 < 1.0E-4F || var1.d()) && var8 == var11);
            break;
         case d:
            var5.set(1, var6 >= 1.0E-4F || var7 >= 1.0E-4F || var9 <= 0.9999F || var10 <= 0.9999F);
            var5.set(0, (var11 > 0.9999F || var1.d()) && var8 == var11);
            break;
         case e:
            var5.set(1, var7 >= 1.0E-4F || var8 >= 1.0E-4F || var10 <= 0.9999F || var11 <= 0.9999F);
            var5.set(0, (var6 < 1.0E-4F || var1.d()) && var6 == var9);
            break;
         case f:
            var5.set(1, var7 >= 1.0E-4F || var8 >= 1.0E-4F || var10 <= 0.9999F || var11 <= 0.9999F);
            var5.set(0, (var9 > 0.9999F || var1.d()) && var6 == var9);
      }
   }

   private void renderModelStandardQuads(adq var1, alz var2, afh var3, cj var4, cq var5, int var6, boolean var7, bfd var8, List<bgg> var9, BitSet var10) {
      double var11 = var4.n();
      double var13 = var4.o();
      double var15 = var4.p();
      afh.a var17 = var3.R();
      if (var17 != afh.a.a) {
         int var18 = var4.n();
         int var19 = var4.p();
         long var20 = var18 * 3129871 ^ var19 * 116129781L;
         var20 = var20 * var20 * 42317861L + var20 * 11L;
         var11 += ((float)(var20 >> 16 & 15L) / 15.0F - 0.5) * 0.5;
         var15 += ((float)(var20 >> 24 & 15L) / 15.0F - 0.5) * 0.5;
         if (var17 == afh.a.c) {
            var13 += ((float)(var20 >> 20 & 15L) / 15.0F - 1.0) * 0.2;
         }
      }

      for (bgg var28 : var9) {
         if (var8 instanceof cM) {
            ((cM)var8).c(var28.d());
         }

         if (var7) {
            this.a(var3, var28.a(), var28.d(), (float[])null, var10);
            var6 = var10.get(0) ? var3.c(var1, var4.a(var28.d())) : var3.c(var1, var4);
         }

         var8.a(var28.a());
         var8.a(var6, var6, var6, var6);
         int var30 = -1;
         aQ var21 = db.getInstance().getWrapper().getActiveModProfile().getHeightLimitBlockOverlay();
         if (var21 != null && var21.beE()) {
            String var22 = "none";
            if (var3 instanceof afv) {
               Map var23 = ((ama.a)var1.p(var4)).getHashProperties();
               Object var24 = var23.get(afv.a);
               if (var24 != null) {
                  var22 = ((zd)afv.a.b().cast(var24)).l();
               }
            }

            var30 = net.badlion.clientcommon.hooks.c.a(new aQt(new cj(var4.n(), var4.o(), var4.p())), var22, ((jy)afh.c.c(var3)).a());
         }

         ais var31 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
         if (var31.aDe() && (var2.c() instanceof agg || var2.c() instanceof ajz)) {
            if (var2.c() instanceof ajz) {
               amo var32 = bY.a(var2, "variant");
               if (var32 != null && var2.b(var32) == ajzNames.C) {
                  var30 = W.c(var31.cracakedStoneBrickColor.Ay());
               }
            } else {
               var30 = W.c(var31.dispenserColor.Ay());
            }
         }

         if (var28.b() || var30 != -1) {
            int var33 = var3.a(var1, var4, var28.c());
            if (bfk.a) {
               var33 = bml.c(var33);
            }

            if (var30 != -1 && !var28.b()) {
               var33 = var30;
            }

            float var35 = (var33 >> 16 & 0xFF) / 255.0F;
            float var25 = (var33 >> 8 & 0xFF) / 255.0F;
            float var26 = (var33 & 0xFF) / 255.0F;
            if (R.applyBiomeBlockBlending(var3, var1, var4, var8, var35, var25, var26, null)) {
               var8.a(var35, var25, var26, 4);
               var8.a(var35, var25, var26, 3);
               var8.a(var35, var25, var26, 2);
               var8.a(var35, var25, var26, 1);
            }
         }

         if (var31.aDe() && var3 instanceof aki) {
            amo var34 = bY.a(var2, "attached");
            if ((Boolean)var2.b(var34)) {
               long var36 = var4.g();
               if (akC.aJz().get(var36) == null) {
                  akC.aJz().put(var36, new aQE(var2));
               }
            }
         }

         var8.a(var11, var13, var15);
      }
   }

   public void a(boq var1, float var2, float var3, float var4, float var5) {
      for (cq var9 : cq.values()) {
         this.a(var2, var3, var4, var5, var1.a(var9));
      }

      this.a(var2, var3, var4, var5, var1.a());
   }

   public void a(boq var1, alz var2, float var3, boolean var4) {
      afh var5 = var2.c();
      var5.j();
      bfl.b(90.0F, 0.0F, 1.0F, 0.0F);
      int var6 = var5.h(var5.b(var2));
      if (bfk.a) {
         var6 = bml.c(var6);
      }

      float var7 = (var6 >> 16 & 0xFF) / 255.0F;
      float var8 = (var6 >> 8 & 0xFF) / 255.0F;
      float var9 = (var6 & 0xFF) / 255.0F;
      if (!var4) {
         bfl.c(var3, var3, var3, 1.0F);
      }

      this.a(var1, var3, var7, var8, var9);
   }

   private void a(float var1, float var2, float var3, float var4, List<bgg> var5) {
      bfx var6 = bfx.a();
      bfd var7 = var6.c();

      for (bgg var9 : var5) {
         var7.a(7, bms.b);
         var7.a(var9.a());
         if (var9.b()) {
            var7.d(var2 * var1, var3 * var1, var4 * var1);
         } else {
            var7.d(var1, var1, var1);
         }

         df var10 = var9.d().m();
         var7.b((float)var10.n(), (float)var10.o(), (float)var10.p());
         var6.b();
      }
   }

   public static enum a {
      a(new cq[]{cq.e, cq.f, cq.c, cq.d}, 0.5F, false, new bgf.d[0], new bgf.d[0], new bgf.d[0], new bgf.d[0]),
      b(new cq[]{cq.f, cq.e, cq.c, cq.d}, 1.0F, false, new bgf.d[0], new bgf.d[0], new bgf.d[0], new bgf.d[0]),
      c(
         new cq[]{cq.b, cq.a, cq.f, cq.e},
         0.8F,
         true,
         new bgf.d[]{bgf.d.b, bgf.d.k, bgf.d.b, bgf.d.e, bgf.d.h, bgf.d.e, bgf.d.h, bgf.d.k},
         new bgf.d[]{bgf.d.b, bgf.d.l, bgf.d.b, bgf.d.f, bgf.d.h, bgf.d.f, bgf.d.h, bgf.d.l},
         new bgf.d[]{bgf.d.a, bgf.d.l, bgf.d.a, bgf.d.f, bgf.d.g, bgf.d.f, bgf.d.g, bgf.d.l},
         new bgf.d[]{bgf.d.a, bgf.d.k, bgf.d.a, bgf.d.e, bgf.d.g, bgf.d.e, bgf.d.g, bgf.d.k}
      ),
      d(
         new cq[]{cq.e, cq.f, cq.a, cq.b},
         0.8F,
         true,
         new bgf.d[]{bgf.d.b, bgf.d.k, bgf.d.h, bgf.d.k, bgf.d.h, bgf.d.e, bgf.d.b, bgf.d.e},
         new bgf.d[]{bgf.d.a, bgf.d.k, bgf.d.g, bgf.d.k, bgf.d.g, bgf.d.e, bgf.d.a, bgf.d.e},
         new bgf.d[]{bgf.d.a, bgf.d.l, bgf.d.g, bgf.d.l, bgf.d.g, bgf.d.f, bgf.d.a, bgf.d.f},
         new bgf.d[]{bgf.d.b, bgf.d.l, bgf.d.h, bgf.d.l, bgf.d.h, bgf.d.f, bgf.d.b, bgf.d.f}
      ),
      e(
         new cq[]{cq.b, cq.a, cq.c, cq.d},
         0.6F,
         true,
         new bgf.d[]{bgf.d.b, bgf.d.d, bgf.d.b, bgf.d.j, bgf.d.h, bgf.d.j, bgf.d.h, bgf.d.d},
         new bgf.d[]{bgf.d.b, bgf.d.c, bgf.d.b, bgf.d.i, bgf.d.h, bgf.d.i, bgf.d.h, bgf.d.c},
         new bgf.d[]{bgf.d.a, bgf.d.c, bgf.d.a, bgf.d.i, bgf.d.g, bgf.d.i, bgf.d.g, bgf.d.c},
         new bgf.d[]{bgf.d.a, bgf.d.d, bgf.d.a, bgf.d.j, bgf.d.g, bgf.d.j, bgf.d.g, bgf.d.d}
      ),
      f(
         new cq[]{cq.a, cq.b, cq.c, cq.d},
         0.6F,
         true,
         new bgf.d[]{bgf.d.g, bgf.d.d, bgf.d.g, bgf.d.j, bgf.d.a, bgf.d.j, bgf.d.a, bgf.d.d},
         new bgf.d[]{bgf.d.g, bgf.d.c, bgf.d.g, bgf.d.i, bgf.d.a, bgf.d.i, bgf.d.a, bgf.d.c},
         new bgf.d[]{bgf.d.h, bgf.d.c, bgf.d.h, bgf.d.i, bgf.d.b, bgf.d.i, bgf.d.b, bgf.d.c},
         new bgf.d[]{bgf.d.h, bgf.d.d, bgf.d.h, bgf.d.j, bgf.d.b, bgf.d.j, bgf.d.b, bgf.d.d}
      );

      protected final cq[] g;
      protected final float h;
      protected final boolean i;
      protected final bgf.d[] j;
      protected final bgf.d[] k;
      protected final bgf.d[] l;
      protected final bgf.d[] m;
      private static final bgf.a[] n = new bgf.a[6];

      private a(cq[] var3, float var4, boolean var5, bgf.d[] var6, bgf.d[] var7, bgf.d[] var8, bgf.d[] var9) {
         this.g = var3;
         this.h = var4;
         this.i = var5;
         this.j = var6;
         this.k = var7;
         this.l = var8;
         this.m = var9;
      }

      public static bgf.a a(cq var0) {
         return n[var0.a()];
      }

      static {
         n[cq.a.a()] = a;
         n[cq.b.a()] = b;
         n[cq.c.a()] = c;
         n[cq.d.a()] = d;
         n[cq.e.a()] = e;
         n[cq.f.a()] = f;
      }
   }

   class bAO {
      private final float[] b = new float[4];
      private final int[] c = new int[4];

      public void a(adq var1, afh var2, cj var3, cq var4, float[] var5, BitSet var6) {
         cj var7 = var6.get(0) ? var3.a(var4) : var3;
         bgf.a var8 = bgf.a.a(var4);
         cj var9 = var7.a(var8.g[0]);
         cj var10 = var7.a(var8.g[1]);
         cj var11 = var7.a(var8.g[2]);
         cj var12 = var7.a(var8.g[3]);
         int var13 = var2.c(var1, var9);
         int var14 = var2.c(var1, var10);
         int var15 = var2.c(var1, var11);
         int var16 = var2.c(var1, var12);
         float var17 = var1.p(var9).c().h();
         float var18 = var1.p(var10).c().h();
         float var19 = var1.p(var11).c().h();
         float var20 = var1.p(var12).c().h();
         boolean var21 = var1.p(var9.a(var4)).c().q();
         boolean var22 = var1.p(var10.a(var4)).c().q();
         boolean var23 = var1.p(var11.a(var4)).c().q();
         boolean var24 = var1.p(var12.a(var4)).c().q();
         float var25;
         int var26;
         if (!var23 && !var21) {
            var25 = var17;
            var26 = var13;
         } else {
            cj var27 = var9.a(var8.g[2]);
            var25 = var1.p(var27).c().h();
            var26 = var2.c(var1, var27);
         }

         int var28;
         float var60;
         if (!var24 && !var21) {
            var60 = var17;
            var28 = var13;
         } else {
            cj var29 = var9.a(var8.g[3]);
            var60 = var1.p(var29).c().h();
            var28 = var2.c(var1, var29);
         }

         int var30;
         float var61;
         if (!var23 && !var22) {
            var61 = var18;
            var30 = var14;
         } else {
            cj var31 = var10.a(var8.g[2]);
            var61 = var1.p(var31).c().h();
            var30 = var2.c(var1, var31);
         }

         int var32;
         float var62;
         if (!var24 && !var22) {
            var62 = var18;
            var32 = var14;
         } else {
            cj var33 = var10.a(var8.g[3]);
            var62 = var1.p(var33).c().h();
            var32 = var2.c(var1, var33);
         }

         int var63 = var2.c(var1, var3);
         if (var6.get(0) || !var1.p(var3.a(var4)).c().c()) {
            var63 = var2.c(var1, var3.a(var4));
         }

         float var34 = var6.get(0) ? var1.p(var7).c().h() : var1.p(var3).c().h();
         bgf.cAO var35 = bgf.cAO.a(var4);
         if (var6.get(1) && var8.i) {
            float var64 = (var20 + var17 + var60 + var34) * 0.25F;
            float var65 = (var19 + var17 + var25 + var34) * 0.25F;
            float var66 = (var19 + var18 + var61 + var34) * 0.25F;
            float var67 = (var20 + var18 + var62 + var34) * 0.25F;
            float var40 = var5[var8.j[0].m] * var5[var8.j[1].m];
            float var41 = var5[var8.j[2].m] * var5[var8.j[3].m];
            float var42 = var5[var8.j[4].m] * var5[var8.j[5].m];
            float var43 = var5[var8.j[6].m] * var5[var8.j[7].m];
            float var44 = var5[var8.k[0].m] * var5[var8.k[1].m];
            float var45 = var5[var8.k[2].m] * var5[var8.k[3].m];
            float var46 = var5[var8.k[4].m] * var5[var8.k[5].m];
            float var47 = var5[var8.k[6].m] * var5[var8.k[7].m];
            float var48 = var5[var8.l[0].m] * var5[var8.l[1].m];
            float var49 = var5[var8.l[2].m] * var5[var8.l[3].m];
            float var50 = var5[var8.l[4].m] * var5[var8.l[5].m];
            float var51 = var5[var8.l[6].m] * var5[var8.l[7].m];
            float var52 = var5[var8.m[0].m] * var5[var8.m[1].m];
            float var53 = var5[var8.m[2].m] * var5[var8.m[3].m];
            float var54 = var5[var8.m[4].m] * var5[var8.m[5].m];
            float var55 = var5[var8.m[6].m] * var5[var8.m[7].m];
            this.b[var35.g] = var64 * var40 + var65 * var41 + var66 * var42 + var67 * var43;
            this.b[var35.h] = var64 * var44 + var65 * var45 + var66 * var46 + var67 * var47;
            this.b[var35.i] = var64 * var48 + var65 * var49 + var66 * var50 + var67 * var51;
            this.b[var35.j] = var64 * var52 + var65 * var53 + var66 * var54 + var67 * var55;
            int var56 = this.a(var16, var13, var28, var63);
            int var57 = this.a(var15, var13, var26, var63);
            int var58 = this.a(var15, var14, var30, var63);
            int var59 = this.a(var16, var14, var32, var63);
            this.c[var35.g] = this.a(var56, var57, var58, var59, var40, var41, var42, var43);
            this.c[var35.h] = this.a(var56, var57, var58, var59, var44, var45, var46, var47);
            this.c[var35.i] = this.a(var56, var57, var58, var59, var48, var49, var50, var51);
            this.c[var35.j] = this.a(var56, var57, var58, var59, var52, var53, var54, var55);
         } else {
            float var36 = (var20 + var17 + var60 + var34) * 0.25F;
            float var37 = (var19 + var17 + var25 + var34) * 0.25F;
            float var38 = (var19 + var18 + var61 + var34) * 0.25F;
            float var39 = (var20 + var18 + var62 + var34) * 0.25F;
            this.c[var35.g] = this.a(var16, var13, var28, var63);
            this.c[var35.h] = this.a(var15, var13, var26, var63);
            this.c[var35.i] = this.a(var15, var14, var30, var63);
            this.c[var35.j] = this.a(var16, var14, var32, var63);
            this.b[var35.g] = var36;
            this.b[var35.h] = var37;
            this.b[var35.i] = var38;
            this.b[var35.j] = var39;
         }
      }

      private int a(int var1, int var2, int var3, int var4) {
         if (var1 == 0) {
            var1 = var4;
         }

         if (var2 == 0) {
            var2 = var4;
         }

         if (var3 == 0) {
            var3 = var4;
         }

         return var1 + var2 + var3 + var4 >> 2 & 16711935;
      }

      private int a(int var1, int var2, int var3, int var4, float var5, float var6, float var7, float var8) {
         int var9 = (int)((var1 >> 16 & 0xFF) * var5 + (var2 >> 16 & 0xFF) * var6 + (var3 >> 16 & 0xFF) * var7 + (var4 >> 16 & 0xFF) * var8) & 0xFF;
         int var10 = (int)((var1 & 0xFF) * var5 + (var2 & 0xFF) * var6 + (var3 & 0xFF) * var7 + (var4 & 0xFF) * var8) & 0xFF;
         return var9 << 16 | var10;
      }
   }

   static enum cAO {
      a(0, 1, 2, 3),
      b(2, 3, 0, 1),
      c(3, 0, 1, 2),
      d(0, 1, 2, 3),
      e(3, 0, 1, 2),
      f(1, 2, 3, 0);

      private final int g;
      private final int h;
      private final int i;
      private final int j;
      private static final bgf.cAO[] k = new bgf.cAO[6];

      private cAO(int var3, int var4, int var5, int var6) {
         this.g = var3;
         this.h = var4;
         this.i = var5;
         this.j = var6;
      }

      public static bgf.cAO a(cq var0) {
         return k[var0.a()];
      }

      static {
         k[cq.a.a()] = a;
         k[cq.b.a()] = b;
         k[cq.c.a()] = c;
         k[cq.d.a()] = d;
         k[cq.e.a()] = e;
         k[cq.f.a()] = f;
      }
   }

   public static enum d {
      a(cq.a, false),
      b(cq.b, false),
      c(cq.c, false),
      d(cq.d, false),
      e(cq.e, false),
      f(cq.f, false),
      g(cq.a, true),
      h(cq.b, true),
      i(cq.c, true),
      j(cq.d, true),
      k(cq.e, true),
      l(cq.f, true);

      protected final int m;

      private d(cq var3, boolean var4) {
         this.m = var3.a() + (var4 ? cq.values().length : 0);
      }
   }
}
