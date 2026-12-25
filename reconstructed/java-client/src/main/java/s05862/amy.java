package mc;
import com.google.common.base.Predicate;
import com.google.common.collect.Maps;
import com.google.common.collect.Queues;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentLinkedQueue;
import net.badlion.a.O;
import net.badlion.a.aQG;
import net.badlion.a.db;
import net.badlion.a.eV;
import net.badlion.a.eZ;
import net.badlion.client.Wrapper;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class amy {
   private static final Logger c = LogManager.getLogger();
   private final amz[] d;
   private final byte[] e;
   private final int[] f;
   private final boolean[] g;
   private boolean h;
   private final adm i;
   private final int[] j;
   public final int a;
   public final int b;
   private boolean k;
   private final Map<cj, akw> l;
   private final ne<pk>[] m;
   private boolean n;
   private boolean o;
   private boolean p;
   private boolean q;
   public boolean r;
   private long s;
   private int t;
   private long u;
   private int v;
   private ConcurrentLinkedQueue<cj> w;
   private final cj.a relightPos = new cj.a();

   public amy(adm var1, int var2, int var3) {
      this.d = new amz[16];
      this.e = new byte[256];
      this.f = new int[256];
      this.g = new boolean[256];
      this.l = Maps.newHashMap();
      this.v = 4096;
      this.w = Queues.newConcurrentLinkedQueue();
      this.m = new ne[16];
      this.i = var1;
      this.a = var2;
      this.b = var3;
      this.j = new int[256];

      for (int var4 = 0; var4 < this.m.length; var4++) {
         this.m[var4] = new ne<>(pk.class);
      }

      Arrays.fill(this.f, -999);
      Arrays.fill(this.e, (byte)-1);
   }

   public amy(adm var1, ans var2, int var3, int var4) {
      this(var1, var3, var4);
      short var5 = 256;
      boolean var6 = !var1.t.o();

      for (int var7 = 0; var7 < 16; var7++) {
         for (int var8 = 0; var8 < 16; var8++) {
            for (int var9 = 0; var9 < var5; var9++) {
               int var10 = var7 * var5 * 16 | var8 * var5 | var9;
               alz var11 = var2.a(var10);
               if (var11.c().t() != arm.a) {
                  int var12 = var9 >> 4;
                  if (this.d[var12] == null) {
                     this.d[var12] = new amz(var12 << 4, var6);
                  }

                  this.d[var12].a(var7, var9 & 15, var8, var11);
               }
            }
         }
      }
   }

   public boolean a(int var1, int var2) {
      return var1 == this.a && var2 == this.b;
   }

   public int f(cj var1) {
      return this.b(var1.n() & 15, var1.p() & 15);
   }

   public int b(int var1, int var2) {
      return this.j[var2 << 4 | var1];
   }

   public int g() {
      for (int var1 = this.d.length - 1; var1 >= 0; var1--) {
         if (this.d[var1] != null) {
            return this.d[var1].d();
         }
      }

      return 0;
   }

   public amz[] h() {
      return this.d;
   }

   protected void a() {
      int var1 = this.g();
      this.t = Integer.MAX_VALUE;

      for (int var2 = 0; var2 < 16; var2++) {
         for (int var3 = 0; var3 < 16; var3++) {
            this.f[var2 + (var3 << 4)] = -999;

            for (int var4 = var1 + 16; var4 > 0; var4--) {
               afh var5 = this.f(var2, var4 - 1, var3);
               if (var5.p() != 0) {
                  this.j[var3 << 4 | var2] = var4;
                  if (var4 < this.t) {
                     this.t = var4;
                  }
                  break;
               }
            }
         }
      }

      this.q = true;
      O.a(this);
   }

   public void b() {
      int var1 = this.g();
      this.t = Integer.MAX_VALUE;
      cj.a var2 = aQG.av(0, 0, 0);

      for (int var3 = 0; var3 < 16; var3++) {
         for (int var4 = 0; var4 < 16; var4++) {
            this.f[var3 + (var4 << 4)] = -999;

            for (int var5 = var1 + 16; var5 > 0; var5--) {
               if (this.e(var3, var5 - 1, var4) != 0) {
                  this.j[var4 << 4 | var3] = var5;
                  if (var5 < this.t) {
                     this.t = var5;
                  }
                  break;
               }
            }

            if (!this.i.t.o()) {
               int var9 = 15;
               int var6 = var1 + 16 - 1;

               while (true) {
                  int var7 = this.e(var3, var6, var4);
                  if (var7 == 0 && var9 != 15) {
                     var7 = 1;
                  }

                  var9 -= var7;
                  if (var9 > 0) {
                     amz var8 = this.d[var6 >> 4];
                     if (var8 != null) {
                        var8.a(var3, var6 & 15, var4, var9);
                        this.i.n(var2.c((this.a << 4) + var3, var6, (this.b << 4) + var4));
                     }
                  }

                  if (--var6 <= 0 || var9 <= 0) {
                     break;
                  }
               }
            }
         }
      }

      this.q = true;
   }

   private void d(int var1, int var2) {
      this.g[var1 + var2 * 16] = true;
      this.k = true;
   }

   private void h(boolean var1) {
      if (Wrapper.getInstance().getActiveModProfile().getBetterframesConfig().getSmoothLightning().isFalse()) {
         this.recheckGapsInternal(var1);
      } else {
         this.i.lightingExecutor.a(var1, this);
      }
   }

   public void recheckGapsInternal(boolean var1) {
      this.i.B.a("recheckGaps");
      if (this.i.a(new cj(this.a * 16 + 8, 0, this.b * 16 + 8), 16)) {
         for (int var2 = 0; var2 < 16; var2++) {
            for (int var3 = 0; var3 < 16; var3++) {
               if (this.g[var2 + var3 * 16]) {
                  this.g[var2 + var3 * 16] = false;
                  int var4 = this.b(var2, var3);
                  int var5 = this.a * 16 + var2;
                  int var6 = this.b * 16 + var3;
                  int var7 = Integer.MAX_VALUE;

                  for (cq var9 : CqNamesC.ra()) {
                     var7 = Math.min(var7, this.i.b(var5 + var9.g(), var6 + var9.i()));
                  }

                  this.c(var5, var6, var7);

                  for (cq var11 : CqNamesC.ra()) {
                     this.c(var5 + var11.g(), var6 + var11.i(), var4);
                  }

                  if (var1) {
                     this.i.B.b();
                     return;
                  }
               }
            }
         }

         this.k = false;
      }

      this.i.B.b();
   }

   private void c(int var1, int var2, int var3) {
      int var4 = this.i.m(new cj(var1, 0, var2)).o();
      if (var4 > var3) {
         this.a(var1, var2, var3, var4 + 1);
      } else if (var4 < var3) {
         this.a(var1, var2, var4, var3 + 1);
      }
   }

   private void a(int var1, int var2, int var3, int var4) {
      if (var4 > var3 && this.i.a(new cj(var1, 0, var2), 16)) {
         for (int var5 = var3; var5 < var4; var5++) {
            this.i.c(ads.a, new cj(var1, var5, var2));
         }

         this.q = true;
      }
   }

   private void d(int var1, int var2, int var3) {
      int var4 = this.j[var3 << 4 | var1] & 0xFF;
      int var5 = var4;
      if (var2 > var4) {
         var5 = var2;
      }

      while (var5 > 0 && this.e(var1, var5 - 1, var3) == 0) {
         var5--;
      }

      if (var5 != var4) {
         this.i.a(var1 + this.a * 16, var3 + this.b * 16, var5, var4);
         this.j[var3 << 4 | var1] = var5;
         int var6 = this.a * 16 + var1;
         int var7 = this.b * 16 + var3;
         if (!this.i.t.o()) {
            if (var5 < var4) {
               for (int var8 = var5; var8 < var4; var8++) {
                  amz var9 = this.d[var8 >> 4];
                  if (var9 != null) {
                     var9.a(var1, var8 & 15, var3, 15);
                     this.i.n(new cj((this.a << 4) + var1, var8, (this.b << 4) + var3));
                  }
               }
            } else {
               for (int var13 = var4; var13 < var5; var13++) {
                  amz var16 = this.d[var13 >> 4];
                  if (var16 != null) {
                     var16.a(var1, var13 & 15, var3, 0);
                     this.i.n(new cj((this.a << 4) + var1, var13, (this.b << 4) + var3));
                  }
               }
            }

            int var14 = 15;

            while (var5 > 0 && var14 > 0) {
               int var17 = this.e(var1, --var5, var3);
               if (var17 == 0) {
                  var17 = 1;
               }

               var14 -= var17;
               if (var14 < 0) {
                  var14 = 0;
               }

               amz var10 = this.d[var5 >> 4];
               if (var10 != null) {
                  var10.a(var1, var5 & 15, var3, var14);
               }
            }
         }

         int var15 = this.j[var3 << 4 | var1];
         int var18 = var4;
         int var19 = var15;
         if (var15 < var4) {
            var18 = var15;
            var19 = var4;
         }

         if (var15 < this.t) {
            this.t = var15;
         }

         if (!this.i.t.o()) {
            for (cq var12 : CqNamesC.ra()) {
               this.a(var6 + var12.g(), var7 + var12.i(), var18, var19);
            }

            this.a(var6, var7, var18, var19);
         }

         this.q = true;
      }

      if (this.q) {
         Wrapper.getInstance().getActiveModProfile().getNewMiniMap().bE(this.a, this.b);
      }
   }

   public int b(cj var1) {
      return this.a(var1).p();
   }

   private int e(int var1, int var2, int var3) {
      return this.f(var1, var2, var3).p();
   }

   public afh f(int var1, int var2, int var3) {
      afh var4 = afi.a;
      if (var2 >= 0 && var2 >> 4 < this.d.length) {
         amz var5 = this.d[var2 >> 4];
         if (var5 != null) {
            try {
               var4 = var5.b(var1, var2 & 15, var3);
            } catch (Throwable var8) {
               b var7 = McNames.profStart(var8, "Getting block");
               throw new e(var7);
            }
         }
      }

      return var4;
   }

   public afh a(int var1, int var2, int var3) {
      try {
         return this.f(var1 & 15, var2, var3 & 15);
      } catch (e var6) {
         c var5 = var6.a().a("Block being got");
         var5.a("Location", new amy$1(this, var1, var2, var3));
         throw var6;
      }
   }

   public afh a(cj var1) {
      try {
         return this.f(var1.n() & 15, var1.o(), var1.p() & 15);
      } catch (e var4) {
         c var3 = var4.a().a("Block being got");
         var3.a("Location", new amy$2(this, var1));
         throw var4;
      }
   }

   public alz getBlockState(int var1, int var2, int var3) {
      if (this.i.G() == adr.g) {
         alz var9 = null;
         if (var2 == 60) {
            var9 = afi.cv.Q();
         }

         if (var2 == 70) {
            var9 = anu.b(var1, var3);
         }

         return var9 == null ? afi.a.Q() : var9;
      } else {
         try {
            if (var2 >= 0 && var2 >> 4 < this.d.length) {
               amz var4 = this.d[var2 >> 4];
               if (var4 != null) {
                  int var10 = var1 & 15;
                  int var11 = var2 & 15;
                  int var7 = var3 & 15;
                  return var4.a(var10, var11, var7);
               }
            }

            return afi.a.Q();
         } catch (Throwable var8) {
            b var5 = McNames.profStart(var8, "Getting block state");
            c var6 = var5.a("Block being got");
            var6.a("Location", new amy$3(this, var1, var2, var3));
            throw new e(var5);
         }
      }
   }

   public alz g(cj var1) {
      return this.getBlockState(var1.n(), var1.o(), var1.p());
   }

   private int g(int var1, int var2, int var3) {
      if (var2 >> 4 >= this.d.length) {
         return 0;
      } else {
         amz var4 = this.d[var2 >> 4];
         return var4 != null ? var4.c(var1, var2 & 15, var3) : 0;
      }
   }

   public int c(cj var1) {
      return this.g(var1.n() & 15, var1.o(), var1.p() & 15);
   }

   public alz a(cj var1, alz var2) {
      int var3 = var1.n() & 15;
      int var4 = var1.o();
      int var5 = var1.p() & 15;
      int var6 = var5 << 4 | var3;
      if (var4 >= this.f[var6] - 1) {
         this.f[var6] = -999;
      }

      int var7 = this.j[var6];
      alz var8 = this.g(var1);
      if (var8 == var2) {
         return null;
      } else {
         afh var9 = var2.c();
         afh var10 = var8.c();
         amz var11 = this.d[var4 >> 4];
         boolean var12 = false;
         if (var11 == null) {
            if (var9 == afi.a) {
               return null;
            }

            var11 = this.setStorageAt(var4 >> 4);
            var12 = var4 >= var7;
         }

         var11.a(var3, var4 & 15, var5, var2);
         if (var10 != var9) {
            if (!this.i.D) {
               var10.b(this.i, var1, var8);
            } else if (var10 instanceof agq) {
               this.i.t(var1);
            }
         }

         if (var11.b(var3, var4 & 15, var5) != var9) {
            return null;
         } else {
            if (var12) {
               this.b();
            } else {
               int var13 = var9.p();
               int var14 = var10.p();
               if (var13 > 0) {
                  if (var4 >= var7) {
                     this.d(var3, var4 + 1, var5);
                  }
               } else if (var4 == var7 - 1) {
                  this.d(var3, var4, var5);
               }

               if (var13 != var14 && (var13 < var14 || this.a(ads.a, var1) > 0 || this.a(ads.b, var1) > 0)) {
                  this.d(var3, var5);
               }
            }

            if (var10 instanceof agq) {
               akw var15 = this.a(var1, AmyNames.rc());
               if (var15 != null) {
                  var15.E();
               }
            }

            if (!this.i.D && var10 != var9) {
               var9.c(this.i, var1, var2);
            }

            if (var9 instanceof agq) {
               akw var16 = this.a(var1, AmyNames.rc());
               if (var16 == null) {
                  var16 = ((agq)var9).a(this.i, var9.c(var2));
                  this.i.a(var1, var16);
               }

               if (var16 != null) {
                  var16.E();
               }
            }

            this.q = true;
            return var8;
         }
      }
   }

   public int getLightFor(ads var1, int var2, int var3, int var4) {
      int var5 = var2 & 15;
      int var6 = var4 & 15;
      amz var7 = this.d[var3 >> 4];
      return var7 == null
         ? (this.canSeeSky(var2, var3, var4) ? var1.c : 0)
         : (var1 == ads.a ? (this.i.t.o() ? 0 : var7.d(var5, var3 & 15, var6)) : (var1 == ads.b ? var7.e(var5, var3 & 15, var6) : var1.c));
   }

   public int a(ads var1, cj var2) {
      return this.getLightFor(var1, var2.n(), var2.o(), var2.p());
   }

   public void setLightFor(ads var1, int var2, int var3, int var4, int var5) {
      int var6 = var2 & 15;
      int var7 = var4 & 15;
      amz var8 = this.d[var3 >> 4];
      if (var8 == null) {
         var8 = this.setStorageAt(var3 >> 4);
         this.b();
      }

      this.q = true;
      if (var1 == ads.a) {
         if (!this.i.t.o()) {
            var8.a(var6, var3 & 15, var7, var5);
         }
      } else if (var1 == ads.b) {
         var8.b(var6, var3 & 15, var7, var5);
      }
   }

   public void a(ads var1, cj var2, int var3) {
      this.setLightFor(var1, var2.n(), var2.o(), var2.p(), var3);
   }

   public int getLightSubtracted(int var1, int var2, int var3, int var4) {
      int var5 = var1 & 15;
      int var6 = var3 & 15;
      amz var7 = this.d[var2 >> 4];
      if (var7 != null) {
         int var8 = this.i.t.o() ? 0 : var7.d(var5, var2 & 15, var6);
         var8 -= var4;
         int var9 = var7.e(var5, var2 & 15, var6);
         if (var9 > var8) {
            var8 = var9;
         }

         return var8;
      } else {
         return !this.i.t.o() && var4 < ads.a.c ? ads.a.c - var4 : 0;
      }
   }

   public int a(cj var1, int var2) {
      return this.getLightSubtracted(var1.n(), var1.o(), var1.p(), var2);
   }

   public void a(pk var1) {
      this.r = true;
      int var2 = ns.c(var1.s / 16.0);
      int var3 = ns.c(var1.u / 16.0);
      if (var2 != this.a || var3 != this.b) {
         c.warn("Wrong location! (" + var2 + ", " + var3 + ") should be (" + this.a + ", " + this.b + "), " + var1, new Object[]{var1});
         var1.J();
      }

      int var4 = ns.c(var1.t / 16.0);
      if (var4 < 0) {
         var4 = 0;
      }

      if (var4 >= this.m.length) {
         var4 = this.m.length - 1;
      }

      db.getInstance().getWrapper().getActiveModProfile().passEvent(new eV(var1.getBadlionEntity(), this.a, this.b));
      var1.ad = true;
      var1.ae = this.a;
      var1.af = var4;
      var1.ag = this.b;
      this.m[var4].add(var1);
   }

   public void b(pk var1) {
      db.getInstance().getWrapper().getActiveModProfile().passEvent(new eZ(var1.getBadlionEntity()));
      this.a(var1, var1.af);
   }

   public void a(pk var1, int var2) {
      if (var2 < 0) {
         var2 = 0;
      }

      if (var2 >= this.m.length) {
         var2 = this.m.length - 1;
      }

      this.m[var2].remove(var1);
   }

   public boolean canSeeSky(int var1, int var2, int var3) {
      int var4 = var1 & 15;
      int var5 = var3 & 15;
      return var2 >= this.j[var5 << 4 | var4];
   }

   public boolean d(cj var1) {
      int var2 = var1.n() & 15;
      int var3 = var1.o();
      int var4 = var1.p() & 15;
      return var3 >= this.j[var4 << 4 | var2];
   }

   private akw i(cj var1) {
      afh var2 = this.a(var1);
      return !var2.z() ? null : ((agq)var2).a(this.i, this.c(var1));
   }

   public akw a(cj var1, amy.a var2) {
      akw var3 = this.l.get(var1);
      if (var3 == null) {
         if (var2 == AmyNames.ra()) {
            var3 = this.i(var1);
            this.i.a(var1, var3);
         } else if (var2 == AmyNames.rb()) {
            this.w.add(var1);
         }
      } else if (var3.x()) {
         this.l.remove(var1);
         return null;
      }

      return var3;
   }

   public void a(akw var1) {
      this.a(var1.v(), var1);
      if (this.h) {
         this.i.a(var1);
      }
   }

   public void a(cj var1, akw var2) {
      var2.a(this.i);
      var2.a(var1);
      if (this.a(var1) instanceof agq) {
         if (this.l.containsKey(var1)) {
            this.l.get(var1).y();
         }

         var2.D();
         this.l.put(var1, var2);
      }
   }

   public void e(cj var1) {
      if (this.h) {
         akw var2 = this.l.remove(var1);
         if (var2 != null) {
            var2.y();
         }
      }
   }

   public void c() {
      this.h = true;
      this.i.a(this.l.values());

      for (int var1 = 0; var1 < this.m.length; var1++) {
         for (pk var3 : this.m[var1]) {
            var3.ah();
         }

         this.i.b(this.m[var1]);
      }
   }

   public void d() {
      this.h = false;

      for (akw var2 : this.l.values()) {
         this.i.b(var2);
      }

      for (int var12 = 0; var12 < this.m.length; var12++) {
         if (db.getInstance().fC().ayw()) {
            for (pk var3 : this.m[var12]) {
               if (var3 instanceof bex) {
                  double var4 = var3.bW / 32.0;
                  double var6 = var3.bX / 32.0;
                  double var8 = var3.bY / 32.0;
                  int var10 = ns.c(var4 / 16.0);
                  int var11 = ns.c(var8 / 16.0);
                  if (var10 != this.a || var11 != this.b) {
                     this.a(var3, var3.af);
                     var3.P = var3.s = var4;
                     var3.Q = var3.t = var6;
                     var3.R = var3.u = var8;
                     if (this.i.e(new cj(var10 * 16, 1, var11 * 16))) {
                        this.i.a(var10, var11).a(var3);
                        var3.ad = true;
                     } else {
                        var3.ad = false;
                     }
                  }
               }
            }
         }

         this.i.c(this.m[var12]);
      }
   }

   public void e() {
      this.q = true;
   }

   public void a(pk var1, aug var2, List<pk> var3, Predicate<? super pk> var4) {
      int var5 = ns.c((var2.b - 2.0) / 16.0);
      int var6 = ns.c((var2.e + 2.0) / 16.0);
      var5 = ns.a(var5, 0, this.m.length - 1);
      var6 = ns.a(var6, 0, this.m.length - 1);

      for (int var7 = var5; var7 <= var6; var7++) {
         if (!this.m[var7].isEmpty()) {
            for (pk var9 : this.m[var7]) {
               if (var9.aR().b(var2) && var9 != var1) {
                  if (var4 == null || var4.apply(var9)) {
                     var3.add(var9);
                  }

                  pk[] var10 = var9.aB();
                  if (var10 != null) {
                     for (int var11 = 0; var11 < var10.length; var11++) {
                        var9 = var10[var11];
                        if (var9 != var1 && var9.aR().b(var2) && (var4 == null || var4.apply(var9))) {
                           var3.add(var9);
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public <T extends pk> void a(Class<? extends T> var1, aug var2, List<T> var3, Predicate<? super T> var4) {
      int var5 = ns.c((var2.b - 2.0) / 16.0);
      int var6 = ns.c((var2.e + 2.0) / 16.0);
      var5 = ns.a(var5, 0, this.m.length - 1);
      var6 = ns.a(var6, 0, this.m.length - 1);

      for (int var7 = var5; var7 <= var6; var7++) {
         for (pk var9 : this.m[var7].c(var1)) {
            if (var9.aR().b(var2) && (var4 == null || var4.apply((T)var9))) {
               var3.add((T)var9);
            }
         }
      }
   }

   public boolean a(boolean var1) {
      if (var1) {
         if (this.r && this.i.K() != this.s || this.q) {
            return true;
         }
      } else if (this.r && this.i.K() >= this.s + 600L) {
         return true;
      }

      return this.q;
   }

   public Random a(long var1) {
      return new Random(this.i.J() + this.a * this.a * 4987142 + this.a * 5947611 + this.b * this.b * 4392871L + this.b * 389711 ^ var1);
   }

   public boolean f() {
      return false;
   }

   public void a(amv var1, amv var2, int var3, int var4) {
      boolean var5 = var1.a(var3, var4 - 1);
      boolean var6 = var1.a(var3 + 1, var4);
      boolean var7 = var1.a(var3, var4 + 1);
      boolean var8 = var1.a(var3 - 1, var4);
      boolean var9 = var1.a(var3 - 1, var4 - 1);
      boolean var10 = var1.a(var3 + 1, var4 + 1);
      boolean var11 = var1.a(var3 - 1, var4 + 1);
      boolean var12 = var1.a(var3 + 1, var4 - 1);
      if (var6 && var7 && var10) {
         if (!this.n) {
            var1.a(var2, var3, var4);
         } else {
            var1.a(var2, this, var3, var4);
         }
      }

      if (var8 && var7 && var11) {
         amy var13 = var1.d(var3 - 1, var4);
         if (!var13.n) {
            var1.a(var2, var3 - 1, var4);
         } else {
            var1.a(var2, var13, var3 - 1, var4);
         }
      }

      if (var5 && var6 && var12) {
         amy var14 = var1.d(var3, var4 - 1);
         if (!var14.n) {
            var1.a(var2, var3, var4 - 1);
         } else {
            var1.a(var2, var14, var3, var4 - 1);
         }
      }

      if (var9 && var5 && var8) {
         amy var15 = var1.d(var3 - 1, var4 - 1);
         if (!var15.n) {
            var1.a(var2, var3 - 1, var4 - 1);
         } else {
            var1.a(var2, var15, var3 - 1, var4 - 1);
         }
      }
   }

   public int getPrecipitationHeight(int var1, int var2) {
      int var3 = var1 & 15;
      int var4 = var2 & 15;
      int var5 = var3 | var4 << 4;
      int var6 = this.f[var5];
      int var7 = var6;
      if (var6 == -999) {
         var6 = this.g() + 15;
         var7 = -1;

         while (var6 > 0 && var7 == -1) {
            afh var8 = this.a(var1, var6, var2);
            arm var9 = var8.t();
            if (!var9.c() && !var9.d()) {
               var6--;
            } else {
               var7 = var6 + 1;
            }
         }

         this.f[var5] = var7;
      }

      return var7;
   }

   public cj h(cj var1) {
      int var2 = var1.n();
      int var3 = var1.p();
      return new cj(var2, this.getPrecipitationHeight(var2, var3), var3);
   }

   public void b(boolean var1) {
      if (this.k && !this.i.t.o() && !var1) {
         this.h(this.i.D);
      }

      this.p = true;
      if (!this.o && this.n) {
         this.n();
      }

      while (!this.w.isEmpty()) {
         cj var2 = this.w.poll();
         if (this.a(var2, AmyNames.rc()) == null && this.a(var2).z()) {
            akw var3 = this.i(var2);
            this.i.a(var2, var3);
            this.i.b(var2, var2);
         }
      }
   }

   public boolean i() {
      return this.p && this.n && this.o;
   }

   public adg j() {
      return new adg(this.a, this.b);
   }

   public boolean c(int var1, int var2) {
      if (var1 < 0) {
         var1 = 0;
      }

      if (var2 >= 256) {
         var2 = 255;
      }

      for (int var3 = var1; var3 <= var2; var3 += 16) {
         amz var4 = this.d[var3 >> 4];
         if (var4 != null && !var4.a()) {
            return false;
         }
      }

      return true;
   }

   public void a(amz[] var1) {
      if (this.d.length != var1.length) {
         c.warn("Could not set level chunk sections, array length is " + var1.length + " instead of " + this.d.length);
      } else {
         for (int var2 = 0; var2 < this.d.length; var2++) {
            this.d[var2] = var1[var2];
         }
      }
   }

   public void a(byte[] var1, int var2, boolean var3) {
      int var4 = 0;
      boolean var5 = !this.i.t.o();

      for (int var6 = 0; var6 < this.d.length; var6++) {
         if ((var2 & 1 << var6) != 0) {
            if (this.d[var6] == null) {
               this.d[var6] = new amz(var6 << 4, var5);
            }

            char[] var7 = this.d[var6].g();

            for (int var8 = 0; var8 < var7.length; var8++) {
               var7[var8] = (char)((var1[var4 + 1] & 255) << 8 | var1[var4] & 255);
               var4 += 2;
            }
         } else if (var3 && this.d[var6] != null) {
            this.d[var6] = null;
         }
      }

      for (int var9 = 0; var9 < this.d.length; var9++) {
         if ((var2 & 1 << var9) != 0 && this.d[var9] != null) {
            amw var14 = this.d[var9].h();
            System.arraycopy(var1, var4, var14.a(), 0, var14.a().length);
            var4 += var14.a().length;
         }
      }

      if (var5) {
         for (int var10 = 0; var10 < this.d.length; var10++) {
            if ((var2 & 1 << var10) != 0 && this.d[var10] != null) {
               amw var15 = this.d[var10].i();
               System.arraycopy(var1, var4, var15.a(), 0, var15.a().length);
               var4 += var15.a().length;
            }
         }
      }

      if (var3) {
         System.arraycopy(var1, var4, this.e, 0, this.e.length);
         int var11 = var4 + this.e.length;
      }

      for (int var12 = 0; var12 < this.d.length; var12++) {
         if (this.d[var12] != null && (var2 & 1 << var12) != 0) {
            this.d[var12].e();
         }
      }

      this.o = true;
      this.n = true;
      this.a();

      for (akw var16 : this.l.values()) {
         var16.E();
      }
   }

   public ady a(cj var1, aec var2) {
      int var3 = var1.n() & 15;
      int var4 = var1.p() & 15;
      int var5 = this.e[var4 << 4 | var3] & 255;
      if (var5 == 255) {
         ady var6;
         if (this.i.J() == 0L) {
            var6 = ady.q;
         } else {
            var6 = var2.a(var1, ady.q);
         }

         var5 = var6.az;
         this.e[var4 << 4 | var3] = (byte)(var5 & 0xFF);
      }

      ady var7 = ady.e(var5);
      return var7 == null ? ady.q : var7;
   }

   public byte[] k() {
      return this.e;
   }

   public void a(byte[] var1) {
      if (this.e.length != var1.length) {
         c.warn("Could not set level chunk biomes, array length is " + var1.length + " instead of " + this.e.length);
      } else {
         for (int var2 = 0; var2 < this.e.length; var2++) {
            this.e[var2] = var1[var2];
         }
      }
   }

   public void l() {
      this.v = 0;
   }

   public void m() {
      int var1 = this.a << 4;
      int var2 = this.b << 4;
      cj.a var3 = this.relightPos;

      for (int var4 = 0; var4 < 8; var4++) {
         if (this.v >= 4096) {
            return;
         }

         int var5 = this.v % 16;
         int var6 = this.v / 16 % 16;
         int var7 = this.v / 256;
         this.v++;

         for (int var8 = 0; var8 < 16; var8++) {
            int var9 = var1 + var6;
            int var10 = (var5 << 4) + var8;
            int var11 = var2 + var7;
            boolean var12 = var8 == 0 || var8 == 15 || var6 == 0 || var6 == 15 || var7 == 0 || var7 == 15;
            if (this.d[var5] == null && var12 || this.d[var5] != null && this.d[var5].b(var6, var8, var7).t() == arm.a) {
               for (cq var16 : cq.n) {
                  var3.c(var9 + var16.g(), var10 + var16.h(), var11 + var16.i());
                  if (this.i.p(var3).c().r() > 0) {
                     this.i.x(var3);
                  }
               }

               this.i.x(var3.c(var9, var10, var11));
            }
         }
      }
   }

   public void n() {
      this.n = true;
      this.o = true;
      cj var1 = new cj(this.a << 4, 0, this.b << 4);
      if (!this.i.t.o()) {
         if (this.i.a(var1.a(-1, 0, -1), var1.a(16, this.i.F(), 16))) {
            label44:
            for (int var2 = 0; var2 < 16; var2++) {
               for (int var3 = 0; var3 < 16; var3++) {
                  if (!this.e(var2, var3)) {
                     this.o = false;
                     break label44;
                  }
               }
            }

            if (this.o) {
               for (cq var6 : CqNamesC.ra()) {
                  int var4 = var6.c() == CqNamesB.caConst() ? 16 : 1;
                  this.i.f(var1.a(var6, var4)).a(var6.d());
               }

               this.y();
            }
         } else {
            this.o = false;
         }
      }
   }

   private void y() {
      for (int var1 = 0; var1 < this.g.length; var1++) {
         this.g[var1] = true;
      }

      this.h(false);
   }

   private void a(cq var1) {
      if (this.n) {
         if (var1 == cq.f) {
            for (int var2 = 0; var2 < 16; var2++) {
               this.e(15, var2);
            }
         } else if (var1 == cq.e) {
            for (int var3 = 0; var3 < 16; var3++) {
               this.e(0, var3);
            }
         } else if (var1 == cq.d) {
            for (int var4 = 0; var4 < 16; var4++) {
               this.e(var4, 15);
            }
         } else if (var1 == cq.c) {
            for (int var5 = 0; var5 < 16; var5++) {
               this.e(var5, 0);
            }
         }
      }
   }

   private boolean e(int var1, int var2) {
      int var3 = this.g();
      boolean var4 = false;
      boolean var5 = false;
      cj.a var6 = new cj.a((this.a << 4) + var1, 0, (this.b << 4) + var2);

      for (int var7 = var3 + 16 - 1; var7 > this.i.F() || var7 > 0 && !var5; var7--) {
         var6.c(var6.n(), var7, var6.p());
         int var8 = this.b(var6);
         if (var8 == 255 && var6.o() < this.i.F()) {
            var5 = true;
         }

         if (!var4 && var8 > 0) {
            var4 = true;
         } else if (var4 && var8 == 0 && !this.i.x(var6)) {
            return false;
         }
      }

      for (int var9 = var6.o(); var9 > 0; var9--) {
         var6.c(var6.n(), var9, var6.p());
         if (this.a(var6).r() > 0) {
            this.i.x(var6);
         }
      }

      return true;
   }

   public boolean o() {
      return this.h;
   }

   public void c(boolean var1) {
      this.h = var1;
   }

   public adm p() {
      return this.i;
   }

   public int[] q() {
      return this.j;
   }

   public void a(int[] var1) {
      if (this.j.length != var1.length) {
         c.warn("Could not set level chunk heightmap, array length is " + var1.length + " instead of " + this.j.length);
      } else {
         for (int var2 = 0; var2 < this.j.length; var2++) {
            this.j[var2] = var1[var2];
         }
      }
   }

   public Map<cj, akw> r() {
      return this.l;
   }

   public ne<pk>[] s() {
      return this.m;
   }

   public boolean t() {
      return this.n;
   }

   public void d(boolean var1) {
      this.n = var1;
   }

   public boolean u() {
      return this.o;
   }

   public void e(boolean var1) {
      this.o = var1;
   }

   public void f(boolean var1) {
      this.q = var1;
   }

   public void g(boolean var1) {
      this.r = var1;
   }

   public void b(long var1) {
      this.s = var1;
   }

   public int v() {
      return this.t;
   }

   public long w() {
      return this.u;
   }

   public void c(long var1) {
      this.u = var1;
   }

   private amz setStorageAt(int var1) {
      amz[] var2 = this.d;
      amz var3 = var2[var1];
      if (var3 == null) {
         synchronized (this) {
            var3 = var2[var1];
            if (var3 == null) {
               var2[var1] = var3 = new amz(var1 << 4, !this.i.t.o());
            }
         }
      }

      return var3;
   }

   public static enum a {
      a,
      b,
      c;
   }
}
