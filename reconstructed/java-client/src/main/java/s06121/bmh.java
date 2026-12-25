package mc;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.awt.image.BufferedImage;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Phaser;
import net.badlion.a.Mb;
import net.badlion.a.Y;
import net.badlion.a.aQp;
import net.badlion.a.abq;
import net.badlion.a.ad;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class bmh extends bly implements bmn {
   public net.optifine.shaders.MultiTexID getMultiTexID() {
      return null;
   }

   public bmi getIconByUV(float var1, float var2) {
      for (bmi var3 : this.i) {
         if (var1 >= var3.e() && var1 < var3.g() && var2 >= var3.f() && var2 < var3.h()) {
            return var3;
         }
      }

      return null;
   }

   private static final Logger h = LogManager.getLogger();
   public static final jy f = new jy("missingno");
   public static final jy g = new jy("textures/atlas/blocks.png");
   private final List<bmi> i = Lists.newArrayList();
   private final Map<String, bmi> j = Maps.newHashMap();
   private final Map<String, bmi> k = Maps.newHashMap();
   private final String l;
   private final bmb m;
   public int n;
   private final bmi o = new bmi("missingno");

   public bmh(String var1) {
      this(var1, (bmb)null);
   }

   public bmh(String var1, bmb var2) {
      this.l = var1;
      this.m = var2;
   }

   private void g() {
      int[] var1 = bml.b;
      this.o.b(16);
      this.o.c(16);
      int[][] var2 = new int[this.n + 1][];
      var2[0] = var1;
      this.o.a(Lists.newArrayList(new int[][][]{var2}));
   }

   public void a(bni var1) {
      if (this.m != null) {
         this.a(var1, this.m);
      }
   }

   public void a(bni var1, bmb var2) {
      this.j.clear();
      var2.a(this);
      this.g();
      this.c();
      this.b(var1);
   }

   public void b(bni var1) {
      int var2 = ave.C();
      bmf var3 = new bmf(var2, var2, true, 0, this.n);
      this.k.clear();
      this.i.clear();
      int var4 = Integer.MAX_VALUE;
      int var5 = 1 << this.n;

      for (jy var9 : aQp.cXf) {
         bmi var10 = this.a(var9);
         this.k.put(var10.i(), var10);
      }

      try {
         if (this == ave.A().T() && abq.arA().ary()) {
            abq.aUS = null;
            BufferedImage var22 = abq.arA().arz();
            bmi var24 = new bmi("pt_barrier_outline");
            this.k.put(var24.i(), var24);
            BufferedImage[] var28 = new BufferedImage[this.n + 1];
            var28[0] = var22;
            var24.a(var28, null);
            var3.a(var24);
            var24.d(this.n);
         }
      } catch (Exception var21) {
         h.throwing(var21);
      }

      CountDownLatch var23 = new CountDownLatch(this.j.size());

      for (Entry var29 : this.j.entrySet()) {
         ad.a(this, var1, var29, var3, var23);
      }

      try {
         var23.await();
      } catch (InterruptedException var20) {
         h.error("Thread got interrupted");
         Thread.currentThread().interrupt();
      }

      for (bmf.a var30 : var3.b) {
         bmi var32 = var30.a();
         var4 = Math.min(var4, Math.min(var32.c(), var32.d()));
         int var34 = Math.min(Integer.lowestOneBit(var32.c()), Integer.lowestOneBit(var32.d()));
         if (var34 < var5) {
            h.warn("Texture {} with size {}x{} limits mip level from {} to {}", new Object[]{var32.i(), var32.c(), var32.d(), ns.c(var5), ns.c(var34)});
            var5 = var34;
         }
      }

      int var27 = Math.min(var4, var5);
      int var31 = ns.c(var27);
      if (var31 < this.n) {
         h.warn("{}: dropping miplevel from {} to {}, because of minimum power of two: {}", new Object[]{this.l, this.n, var31, var27});
         this.n = var31;
      }

      Phaser var33 = new Phaser(1);

      for (bmi var11 : this.j.values()) {
         try {
            Y.generateMipmap(var33, var11, this.n);
         } catch (Throwable var19) {
            b var13 = McNames.profStart(var19, "Applying mipmap");
            c var14 = var13.a("Sprite being mipmapped");
            var14.a("Sprite name", new bmh$1(this, var11));
            var14.a("Sprite size", new bmh$2(this, var11));
            var14.a("Sprite frames", new bmh$3(this, var11));
            var14.a("Mipmap levels", this.n);
            throw new e(var13);
         }
      }

      var33.arriveAndAwaitAdvance();
      this.o.d(this.n);
      var3.a(this.o);

      try {
         var3.c();
      } catch (bmg var18) {
         throw var18;
      }

      h.info("Created: {}x{} {}-atlas", new Object[]{var3.a(), var3.b(), this.l});
      bml.a(this.b(), this.n, var3.a(), var3.b());
      HashMap<String, bmi> var36 = Maps.newHashMap(this.j);

      for (bmi var12 : var3.d()) {
         String var40 = var12.i();
         var36.remove(var40);
         this.k.put(var40, var12);

         try {
            bml.a(var12.a(0), var12.c(), var12.d(), var12.a(), var12.b(), false, false);
         } catch (Throwable var17) {
            b var15 = McNames.profStart(var17, "Stitching texture atlas");
            c var16 = var15.a("Texture being stitched together");
            var16.a("Atlas path", this.l);
            var16.a("Sprite", var12);
            throw new e(var15);
         }

         if (var12.m()) {
            this.i.add(var12);
         }
      }

      for (bmi var39 : var36.values()) {
         var39.a(this.o);
      }
   }

   public jy a(jy var1, int var2) {
      return var1.a().contains("textures/entity/bed/") ? var1 : ad.a(this.l, var1, var2);
   }

   public bmi a(String var1) {
      bmi var2 = this.k.get(var1);
      if (var2 == null) {
         var2 = this.o;
      }

      return var2;
   }

   public void d() {
      bml.b(this.b());

      for (bmi var2 : this.i) {
         var2.j();
      }
   }

   public bmi a(jy var1) {
      if (var1 == null) {
         throw new IllegalArgumentException("Location cannot be null!");
      } else {
         bmi var2 = this.j.get(var1);
         if (var2 == null) {
            var2 = bmi.a(var1);
            this.j.put(var1.toString(), var2);
         }

         return var2;
      }
   }

   public void e() {
      this.d();
   }

   public void a(int var1) {
      Mb.Nb().bG(var1);
      this.n = var1;
   }

   public bmi f() {
      return this.o;
   }

   public int getCountRegisteredSprites() {
      return 0;
   }
}
