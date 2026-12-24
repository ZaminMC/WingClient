package mc;

import ip;
import ip.c;
import net.badlion.a.afn;
import net.badlion.a.ais;
import net.badlion.a.db;
import net.badlion.a.eK;
import net.badlion.a.fq;
import net.badlion.client.Wrapper;

public class bew extends bet {
   public final bcy a;
   private final nb bJ;
   private double bK;
   private double bL;
   private double bM;
   private float bN;
   private float bO;
   private boolean bP;
   private boolean bQ;
   private int bR;
   private boolean bS;
   private String bT;
   public beu b;
   protected ave c;
   protected int d;
   public int e;
   public float f;
   public float g;
   public float h;
   public float i;
   private int bU;
   private float bV;
   public float bH;
   public float bI;

   public bew(ave var1, adm var2, bcy var3, nb var4) {
      super(var2, var3.e());
      this.a = var3;
      this.bJ = var4;
      this.c = var1;
      this.am = 0;
   }

   @Override
   public boolean a(ow var1, float var2) {
      return false;
   }

   @Override
   public void h(float var1) {
   }

   @Override
   public void a(pk var1) {
      super.a(var1);
      if (var1 instanceof va) {
         this.c.W().a(new bpe(this, (va)var1));
      }
   }

   @Override
   public void t_() {
      if (this.o.isBlockLoaded(ns.c(this.s), 0, ns.c(this.u))) {
         super.t_();
         net.badlion.a.fq var1 = new net.badlion.a.fq(this.s, this.f, this.t, this.u, this.y, this.z, this.C);
         Wrapper.getInstance().getActiveModProfile().passEvent(var1);
         if (this.au()) {
            this.a.a(new c(this.y, this.z, this.C));
            this.a.a(new it(this.aZ, this.ba, this.b.c, this.b.d));
         } else {
            this.p();
         }
      }
   }

   public void p() {
      boolean var1 = this.aw();
      if (var1 != this.bQ) {
         if (var1) {
            this.a.a(new is(this, is.a.d));
         } else {
            this.a.a(new is(this, is.a.e));
         }

         this.bQ = var1;
      }

      boolean var2 = this.av();
      if (var2 != this.bP) {
         if (var2) {
            this.a.a(new is(this, is.a.a));
         } else {
            this.a.a(new is(this, is.a.b));
         }

         this.bP = var2;
      }

      if (this.A()) {
         double var3 = this.s - this.bK;
         double var5 = this.aR().b - this.bL;
         double var7 = this.u - this.bM;
         double var9 = this.y - this.bN;
         double var11 = this.z - this.bO;
         boolean var13 = var3 * var3 + var5 * var5 + var7 * var7 > 9.0E-4 || this.bR >= 20;
         boolean var14 = var9 != 0.0 || var11 != 0.0;
         if (this.m == null) {
            if (var13 && var14) {
               this.a.a(new ip.b(this.s, this.aR().b, this.u, this.y, this.z, this.C));
            } else if (var13) {
               this.a.a(new ip.a(this.s, this.aR().b, this.u, this.C));
            } else if (var14) {
               this.a.a(new c(this.y, this.z, this.C));
            } else {
               this.a.a(new ip(this.C));
            }
         } else {
            this.a.a(new ip.b(this.v, -999.0, this.x, this.y, this.z, this.C));
            var13 = false;
         }

         this.bR++;
         if (var13) {
            this.bK = this.s;
            this.bL = this.aR().b;
            this.bM = this.u;
            this.bR = 0;
         }

         if (var14) {
            this.bN = this.y;
            this.bO = this.z;
         }
      }
   }

   @Override
   public uz a(boolean var1) {
      if (ais.bhi.s(this.c.h.bi.c + 36, this.c.h.bk instanceof xy)) {
         return null;
      } else {
         ir.a var2 = var1 ? ir.a.d : ir.a.e;
         this.a.a(new ir(var2, cj.a, cq.a));
         return null;
      }
   }

   @Override
   protected void a(uz var1) {
   }

   public void e(String var1) {
      var1 = afn.nickManager.fS(var1);
      boolean var2 = db.minecraft.Vw().eJ(var1);
      if (!var2) {
         var2 = db.minecraft.Vl().dS(var1);
         if (!var2 && ave.A().t.m != wn.b.c) {
            this.a.a(new ie(var1));
         }
      }
   }

   @Override
   public void bw() {
      super.bw();
      this.a.a(new iy());
   }

   @Override
   public void cb() {
      this.a.a(new ig(ig.a.a));
   }

   @Override
   protected void d(ow var1, float var2) {
      if (!this.b(var1)) {
         this.i(this.bn() - var2);
      }
   }

   @Override
   public void n() {
      this.a.a(new il(this.bk.d));
      this.q();
   }

   public void q() {
      this.bi.b((zx)null);
      super.n();
      this.c.a((axu)null);
   }

   public void n(float var1) {
      if (this.bS) {
         float var2 = this.bn() - var1;
         if (var2 <= 0.0F) {
            this.i(var1);
            if (var2 < 0.0F) {
               this.Z = this.aD / 2;
            }
         } else {
            this.aX = var2;
            this.i(this.bn());
            this.Z = this.aD;
            this.d(ow.k, var2);
            this.au = this.av = 10;
         }
      } else {
         this.i(var1);
         this.bS = true;
      }

      Wrapper.getInstance().getActiveModProfile().passEvent(new net.badlion.a.fz());
   }

   @Override
   public void a(mw var1, int var2) {
      if (var1 != null && var1.f) {
         super.a(var1, var2);
      }
   }

   @Override
   public void t() {
      this.a.a(new iq(this.bA));
   }

   @Override
   public boolean cc() {
      return true;
   }

   protected void r() {
      this.a.a(new is(this, is.a.f, (int)(this.z() * 100.0F)));
   }

   public void u() {
      this.a.a(new is(this, is.a.g));
   }

   public void f(String var1) {
      this.bT = var1;
   }

   public String w() {
      return this.bT;
   }

   public nb x() {
      return this.bJ;
   }

   @Override
   public void b(eu var1) {
      this.c.q.d().a(var1);
   }

   @Override
   protected boolean j(double var1, double var3, double var5) {
      if (this.T) {
         return false;
      } else {
         int var7 = ns.c(var1);
         int var8 = ns.c(var3);
         int var9 = ns.c(var5);
         double var10 = var1 - var7;
         double var12 = var5 - var9;
         if (!this.isOpenBlockSpace(var7, var8, var9)) {
            byte var14 = -1;
            double var15 = 9999.0;
            if (this.isOpenBlockSpace(var7 - 1, var8, var9) && var10 < var15) {
               var15 = var10;
               var14 = 0;
            }

            if (this.isOpenBlockSpace(var7 + 1, var8, var9) && 1.0 - var10 < var15) {
               var15 = 1.0 - var10;
               var14 = 1;
            }

            if (this.isOpenBlockSpace(var7, var8, var9 - 1) && var12 < var15) {
               var15 = var12;
               var14 = 4;
            }

            if (this.isOpenBlockSpace(var7, var8, var9 + 1) && 1.0 - var12 < var15) {
               var15 = 1.0 - var12;
               var14 = 5;
            }

            float var17 = 0.1F;
            if (var14 == 0) {
               this.v = -var17;
            }

            if (var14 == 1) {
               this.v = var17;
            }

            if (var14 == 4) {
               this.x = -var17;
            }

            if (var14 == 5) {
               this.x = var17;
            }
         }

         return false;
      }
   }

   private boolean isOpenBlockSpace(int var1, int var2, int var3) {
      return !this.o.getBlockState(var1, var2, var3).c().v() && !this.o.getBlockState(var1, var2 + 1, var3).c().v();
   }

   private boolean e(cj var1) {
      return this.isOpenBlockSpace(var1.n(), var1.o(), var1.p());
   }

   @Override
   public void d(boolean var1) {
      super.d(var1);
      this.e = var1 ? 600 : 0;
   }

   public void a(float var1, int var2, int var3) {
      this.bD = var1;
      this.bC = var2;
      this.bB = var3;
   }

   @Override
   public void a(eu var1) {
      this.c.q.d().a(var1);
   }

   @Override
   public boolean a(int var1, String var2) {
      return var1 <= 0;
   }

   @Override
   public cj c() {
      return new cj(this.s + 0.5, this.t + 0.5, this.u + 0.5);
   }

   @Override
   public void a(String var1, float var2, float var3) {
      this.o.a(this.s, this.t, this.u, var1, var2, var3, false);
   }

   @Override
   public boolean bM() {
      return true;
   }

   public boolean y() {
      return this.m != null && this.m instanceof tp && ((tp)this.m).cG();
   }

   public float z() {
      return this.bV;
   }

   @Override
   public void a(aln var1) {
      this.c.a(new aze(var1));
   }

   @Override
   public void a(adc var1) {
      this.c.a(new ayq(var1));
   }

   @Override
   public void a(zx var1) {
      zw var2 = var1.b();
      if (var2 == zy.bM) {
         this.c.a(new ayo(this, var1, true));
      }
   }

   @Override
   public void a(og var1) {
      String var2 = var1 instanceof ol ? ((ol)var1).k() : "minecraft:container";
      if ("minecraft:chest".equals(var2)) {
         this.c.a(new ayr(this.bi, var1));
      } else if ("minecraft:hopper".equals(var2)) {
         this.c.a(new aza(this.bi, var1));
      } else if ("minecraft:furnace".equals(var2)) {
         this.c.a(new ayz(this.bi, var1));
      } else if ("minecraft:brewing_stand".equals(var2)) {
         this.c.a(new ayp(this.bi, var1));
      } else if ("minecraft:beacon".equals(var2)) {
         this.c.a(new ayn(this.bi, var1));
      } else if (!"minecraft:dispenser".equals(var2) && !"minecraft:dropper".equals(var2)) {
         this.c.a(new ayr(this.bi, var1));
      } else {
         this.c.a(new ayv(this.bi, var1));
      }
   }

   @Override
   public void a(tp var1, og var2) {
      this.c.a(new azb(this.bi, var2, var1));
   }

   @Override
   public void a(ol var1) {
      String var2 = var1.k();
      if ("minecraft:crafting_table".equals(var2)) {
         this.c.a(new ays(this.bi, this.o));
      } else if ("minecraft:enchanting_table".equals(var2)) {
         this.c.a(new ayy(this.bi, this.o, var1));
      } else if ("minecraft:anvil".equals(var2)) {
         this.c.a(new aym(this.bi, this.o));
      }
   }

   @Override
   public void a(acy var1) {
      this.c.a(new azd(this.bi, var1, this.o));
   }

   @Override
   public void b(pk var1) {
      this.c.j.a(var1, cy.j);
   }

   @Override
   public void c(pk var1) {
      this.c.j.a(var1, cy.k);
   }

   @Override
   public boolean av() {
      boolean var1 = this.b != null ? this.b.d : false;
      return var1 && !this.bw;
   }

   @Override
   public void bK() {
      super.bK();
      if (this.A()) {
         this.aZ = this.b.a;
         this.ba = this.b.b;
         this.aY = this.b.c;
         this.h = this.f;
         this.i = this.g;
         this.g = (float)(this.g + (this.z - this.g) * 0.5);
         this.f = (float)(this.f + (this.y - this.f) * 0.5);
      }
   }

   protected boolean A() {
      return this.c.ac() == this;
   }

   @Override
   public void m() {
      if (this.e > 0) {
         this.e--;
         if (this.e == 0) {
            this.d(false);
         }
      }

      if (this.d > 0) {
         this.d--;
      }

      this.bI = this.bH;
      if (this.ak) {
         if (this.c.m != null && !this.c.m.d()) {
            this.c.a((axu)null);
         }

         if (this.bH == 0.0F) {
            this.c.W().a(bpf.a(new jy("portal.trigger"), this.V.nextFloat() * 0.4F + 0.8F));
         }

         this.bH += 0.0125F;
         if (this.bH >= 1.0F) {
            this.bH = 1.0F;
         }

         this.ak = false;
      } else if (this.a(pe.k) && this.b(pe.k).b() > 60) {
         this.bH += 0.006666667F;
         if (this.bH > 1.0F) {
            this.bH = 1.0F;
         }
      } else {
         if (this.bH > 0.0F) {
            this.bH -= 0.05F;
         }

         if (this.bH < 0.0F) {
            this.bH = 0.0F;
         }
      }

      if (this.aj > 0) {
         this.aj--;
      }

      boolean var1 = this.b.c;
      boolean var2 = this.b.d;
      float var3 = 0.8F;
      boolean var4 = this.b.b >= var3;
      this.b.a();
      if (this.bS() && !this.au()) {
         this.b.a *= 0.2F;
         this.b.b *= 0.2F;
         this.d = 0;
      }

      this.j(this.s - this.J * 0.35, this.aR().b + 0.5, this.u + this.J * 0.35);
      this.j(this.s - this.J * 0.35, this.aR().b + 0.5, this.u - this.J * 0.35);
      this.j(this.s + this.J * 0.35, this.aR().b + 0.5, this.u - this.J * 0.35);
      this.j(this.s + this.J * 0.35, this.aR().b + 0.5, this.u + this.J * 0.35);
      boolean var5 = this.cl().a() > 6.0F || this.bA.c;
      if (this.C && !var2 && !var4 && this.b.b >= var3 && !this.aw() && var5 && !this.bS() && !this.a(pe.q)) {
         if (this.d <= 0 && !this.c.t.ae.d()) {
            this.d = 7;
         } else {
            this.d(true);
         }
      }

      if (!this.aw() && this.b.b >= var3 && var5 && !this.bS() && !this.a(pe.q) && this.c.t.ae.d()) {
         this.d(true);
      }

      if (this.aw() && (this.b.b < var3 || this.D || !var5)) {
         this.d(false);
      }

      if (this.bA.c) {
         if (this.c.c.k()) {
            if (!this.bA.b) {
               this.bA.b = true;
               this.t();
            }
         } else if (!var1 && this.b.c) {
            if (this.bm == 0) {
               this.bm = 7;
            } else {
               this.bA.b = !this.bA.b;
               this.t();
               this.bm = 0;
            }
         }
      }

      if (this.bA.b && this.A()) {
         if (this.b.d) {
            this.w = this.w - this.bA.a() * 3.0F;
         }

         if (this.b.c) {
            this.w = this.w + this.bA.a() * 3.0F;
         }
      }

      if (this.y()) {
         if (this.bU < 0) {
            this.bU++;
            if (this.bU == 0) {
               this.bV = 0.0F;
            }
         }

         if (var1 && !this.b.c) {
            this.bU = -10;
            this.r();
         } else if (!var1 && this.b.c) {
            this.bU = 0;
            this.bV = 0.0F;
         } else if (var1) {
            this.bU++;
            if (this.bU < 10) {
               this.bV = this.bU * 0.1F;
            } else {
               this.bV = 0.8F + 2.0F / (this.bU - 9) * 0.1F;
            }
         }
      } else {
         this.bV = 0.0F;
      }

      super.m();
      if (this.C && this.bA.b && !this.c.c.k()) {
         this.bA.b = false;
         this.t();
      }

      ais.bhC.a(this.getBadlionEntity(), this.s, this.t, this.u);
   }

   @Override
   public aui d(float var1) {
      if (var1 == 1.0F) {
         return this.f(this.z, this.y);
      } else {
         float var2 = this.B + (this.z - this.B) * var1;
         float var3 = this.A + (this.y - this.A) * var1;
         return this.f(var2, var3);
      }
   }

   @Override
   public void f(pk var1) {
      Wrapper.getInstance().getActiveModProfile().passEvent(new eK(var1.getBadlionEntity()));
      super.f(var1);
   }

   @Override
   public boolean executeServersideAction() {
      return true;
   }
}
