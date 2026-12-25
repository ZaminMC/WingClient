package mc;
import com.google.common.base.Predicates;
import com.google.common.collect.Maps;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.UUID;
import net.badlion.a.UO;
import net.badlion.a.aDj;
import net.badlion.a.aQu;
import net.badlion.a.db;
import net.badlion.a.eX;
import net.badlion.a.eY;
import net.badlion.a.fv;
import net.badlion.client.Wrapper;
import net.badlion.clientcommon.mods.render.f;
import net.badlion.clientcommon.util.aq;

public abstract class pr extends pk {
   private static final UUID a = UUID.fromString("662A6B8D-DA3E-4C1C-8813-96EA6097278D");
   private static final qd b = new qd(a, "Sprinting speed boost", 0.3F, 2).a(false);
   private qf c;
   private final ov f = new ov(this);
   private final Map<Integer, pf> g = Maps.newHashMap();
   private final zx[] h = new zx[5];
   public boolean ar;
   public int as;
   public int at;
   public int au;
   public int av;
   public float aw;
   public int ax;
   public float ay;
   public float az;
   public float aA;
   public float aB;
   public float aC;
   public int aD = 20;
   public float aE;
   public float aF;
   public float aG;
   public float aH;
   public float aI;
   public float aJ;
   public float aK;
   public float aL;
   public float aM = 0.02F;
   protected wn aN;
   protected int aO;
   protected boolean aP;
   protected int aQ;
   protected float aR;
   protected float aS;
   protected float aT;
   protected float aU;
   protected float aV;
   protected int aW;
   protected float aX;
   protected boolean aY;
   public float aZ;
   public float ba;
   protected float bb;
   protected int bc;
   protected double bd;
   protected double be;
   protected double bf;
   protected double bg;
   protected double bh;
   private boolean i = true;
   private pr bi;
   private int bj;
   private pr bk;
   private int bl;
   private float bm;
   private int bn;
   private float bo;
   private aDj cosmeticRenderData;

   @Override
   public void G() {
      this.a(ow.j, Float.MAX_VALUE);
   }

   public pr(adm var1) {
      super(var1);
      this.aX();
      this.i(this.bu());
      this.k = true;
      this.aH = (float)((Math.random() + 1.0) * 0.01F);
      this.b(this.s, this.t, this.u);
      this.aG = (float)Math.random() * 12398.0F;
      this.y = (float)(Math.random() * Math.PI * 2.0);
      this.aK = this.y;
      this.S = 0.6F;
   }

   @Override
   protected void h() {
      this.ac.a(7, Integer.valueOf(0));
      this.ac.a(8, Byte.valueOf((byte)0));
      this.ac.a(9, Byte.valueOf((byte)0));
      this.ac.a(6, 1.0F);
   }

   protected void aX() {
      this.by().b(vy.a);
      this.by().b(vy.c);
      this.by().b(vy.d);
   }

   @Override
   protected void a(double var1, boolean var3, afh var4, cj var5) {
      if (!this.V()) {
         this.W();
      }

      if (!this.o.D && this.O > 3.0F && var3) {
         alz var6 = this.o.p(var5);
         afh var7 = var6.c();
         float var8 = ns.f(this.O - 3.0F);
         if (var7.t() != arm.a) {
            double var9 = Math.min(0.2F + var8 / 15.0F, 10.0F);
            if (var9 > 2.5) {
               var9 = 2.5;
            }

            int var11 = (int)(150.0 * var9);
            ((le)this.o).a(cy.M, this.s, this.t, this.u, var11, 0.0, 0.0, 0.0, 0.15F, afh.f(var6));
         }
      }

      super.a(var1, var3, var4, var5);
   }

   public boolean aY() {
      return false;
   }

   @Override
   public void K() {
      this.ay = this.az;
      super.K();
      this.o.B.a("livingEntityBaseTick");
      boolean var1 = this instanceof wn;
      if (!this.o.D && this.ai()) {
         if (this.aj()) {
            this.a(ow.e, 1.0F);
         } else if (var1 && !this.o.af().a(this.aR())) {
            double var2 = this.o.af().a(this) + this.o.af().m();
            if (var2 < 0.0) {
               this.a(ow.e, (float)Math.max(1, ns.c(-var2 * this.o.af().n())));
            }
         }
      }

      if (this.T() || this.o.D) {
         this.N();
      }

      boolean var7 = var1 && ((wn)this).bA.a;
      if (this.ai()) {
         if (this.a(arm.h)) {
            if (!this.aY() && !this.k(pe.o.H) && !var7) {
               this.h(this.j(this.az()));
               if (this.az() == -20) {
                  this.h(0);

                  for (int var3 = 0; var3 < 8; var3++) {
                     float var4 = this.V.nextFloat() - this.V.nextFloat();
                     float var5 = this.V.nextFloat() - this.V.nextFloat();
                     float var6 = this.V.nextFloat() - this.V.nextFloat();
                     this.o.a(cy.e, this.s + var4, this.t + var5, this.u + var6, this.v, this.w, this.x);
                  }

                  this.a(ow.f, 2.0F);
               }
            }

            if (!this.o.D && this.au() && this.m instanceof pr) {
               this.a((pk)null);
            }
         } else {
            this.h(300);
         }
      }

      if (this.ai() && this.U()) {
         this.N();
      }

      this.aE = this.aF;
      if (this.au > 0) {
         this.au--;
      }

      if (this.Z > 0 && !(this instanceof lf)) {
         this.Z--;
      }

      if (this.bn() <= 0.0F) {
         this.aZ();
      }

      if (this.aO > 0) {
         this.aO--;
      } else {
         this.aN = null;
      }

      if (this.bk != null && !this.bk.ai()) {
         this.bk = null;
      }

      if (this.bi != null) {
         if (!this.bi.ai()) {
            this.b((pr)null);
         } else if (this.W - this.bj > 100) {
            this.b((pr)null);
         }
      }

      this.bi();
      this.aU = this.aT;
      this.aJ = this.aI;
      this.aL = this.aK;
      this.A = this.y;
      this.B = this.z;
      this.o.B.b();
   }

   public boolean j_() {
      return false;
   }

   protected void aZ() {
      this.ax++;
      if (this.ax == 20) {
         if (!this.o.D && (this.aO > 0 || this.bb()) && this.ba() && this.o.Q().b("doMobLoot")) {
            int var1 = this.b(this.aN);

            while (var1 > 0) {
               int var2 = pp.a(var1);
               var1 -= var2;
               this.o.d(new pp(this.o, this.s, this.t, this.u, var2));
            }
         }

         this.J();

         for (int var8 = 0; var8 < 20; var8++) {
            double var9 = this.V.nextGaussian() * 0.02;
            double var4 = this.V.nextGaussian() * 0.02;
            double var6 = this.V.nextGaussian() * 0.02;
            this.o
               .a(
                  cy.a,
                  this.s + this.V.nextFloat() * this.J * 2.0F - this.J,
                  this.t + this.V.nextFloat() * this.K,
                  this.u + this.V.nextFloat() * this.J * 2.0F - this.J,
                  var9,
                  var4,
                  var6
               );
         }
      }
   }

   protected boolean ba() {
      return !this.j_();
   }

   protected int j(int var1) {
      int var2 = ack.a(this);
      return var2 > 0 && this.V.nextInt(var2 + 1) > 0 ? var1 : var1 - 1;
   }

   protected int b(wn var1) {
      return 0;
   }

   protected boolean bb() {
      return false;
   }

   public Random bc() {
      return this.V;
   }

   public pr bd() {
      return this.bi;
   }

   public int be() {
      return this.bj;
   }

   public void b(pr var1) {
      this.bi = var1;
      this.bj = this.W;
   }

   public pr bf() {
      return this.bk;
   }

   public int bg() {
      return this.bl;
   }

   public void p(pk var1) {
      if (var1 instanceof pr) {
         this.bk = (pr)var1;
      } else {
         this.bk = null;
      }

      this.bl = this.W;
   }

   public int bh() {
      return this.aQ;
   }

   @Override
   public void b(dn var1) {
      var1.a("HealF", this.bn());
      var1.a("Health", (short)Math.ceil(this.bn()));
      var1.a("HurtTime", (short)this.au);
      var1.a("HurtByTimestamp", this.bj);
      var1.a("DeathTime", (short)this.ax);
      var1.a("AbsorptionAmount", this.bN());

      for (zx var5 : this.as()) {
         if (var5 != null) {
            this.c.a(var5.B());
         }
      }

      var1.a("Attributes", vy.a(this.by()));

      for (zx var12 : this.as()) {
         if (var12 != null) {
            this.c.b(var12.B());
         }
      }

      if (!this.g.isEmpty()) {
         du var7 = new du();

         for (pf var11 : this.g.values()) {
            var7.a(var11.a(new dn()));
         }

         var1.a("ActiveEffects", var7);
      }
   }

   @Override
   public void a(dn var1) {
      this.m(var1.h("AbsorptionAmount"));
      if (var1.b("Attributes", 9) && this.o != null && !this.o.D) {
         vy.a(this.by(), var1.c("Attributes", 10));
      }

      if (var1.b("ActiveEffects", 9)) {
         du var2 = var1.c("ActiveEffects", 10);

         for (int var3 = 0; var3 < var2.c(); var3++) {
            dn var4 = var2.b(var3);
            pf var5 = pf.b(var4);
            if (var5 != null) {
               this.g.put(var5.a(), var5);
            }
         }
      }

      if (var1.b("HealF", 99)) {
         this.i(var1.h("HealF"));
      } else {
         eb var6 = var1.a("Health");
         if (var6 == null) {
            this.i(this.bu());
         } else if (var6.a() == 5) {
            this.i(((dr)var6).h());
         } else if (var6.a() == 2) {
            this.i(((dz)var6).e());
         }
      }

      this.au = var1.e("HurtTime");
      this.ax = var1.e("DeathTime");
      this.bj = var1.f("HurtByTimestamp");
   }

   protected void bi() {
      Iterator var1 = this.g.values().iterator();

      while (var1.hasNext()) {
         pf var2 = (pf)var1.next();
         if (!var2.a(this)) {
            if (!this.o.D) {
               var1.remove();
               this.b(var2);
            }
         } else if (var2.b() % 600 == 0) {
            this.a(var2, false);
         }
      }

      if (this.i) {
         if (!this.o.D) {
            this.B();
         }

         this.i = false;
      }

      int var11 = this.ac.c(7);
      boolean var3 = this.ac.a(8) > 0;
      if (var11 > 0) {
         boolean var4 = false;
         if (!this.ax()) {
            var4 = this.V.nextBoolean();
         } else {
            var4 = this.V.nextInt(15) == 0;
         }

         if (var3) {
            var4 &= this.V.nextInt(5) == 0;
         }

         if (var4 && var11 > 0) {
            if (this == ave.A().h && Wrapper.getInstance().getActiveModProfile().getParticles().dontRenderOwnParticles()) {
               return;
            }

            double var5 = (var11 >> 16 & 0xFF) / 255.0;
            double var7 = (var11 >> 8 & 0xFF) / 255.0;
            double var9 = (var11 >> 0 & 0xFF) / 255.0;
            this.o
               .a(
                  var3 ? cy.q : cy.p,
                  this.s + (this.V.nextDouble() - 0.5) * this.J,
                  this.t + this.V.nextDouble() * this.K,
                  this.u + (this.V.nextDouble() - 0.5) * this.J,
                  var5,
                  var7,
                  var9
               );
         }
      }
   }

   protected void B() {
      if (this.g.isEmpty()) {
         this.bj();
         this.e(false);
      } else {
         int var1 = abe.a(this.g.values());
         this.ac.b(8, (byte)(abe.b(this.g.values()) ? 1 : 0));
         this.ac.b(7, var1);
         this.e(this.k(pe.p.H));
      }
   }

   protected void bj() {
      this.ac.b(8, (byte)0);
      this.ac.b(7, 0);
   }

   public void bk() {
      Iterator var1 = this.g.keySet().iterator();

      while (var1.hasNext()) {
         Integer var2 = (Integer)var1.next();
         pf var3 = this.g.get(var2);
         if (!this.o.D) {
            var1.remove();
            this.b(var3);
         }
      }
   }

   public Collection<pf> bl() {
      return this.g.values();
   }

   public boolean k(int var1) {
      return this.g.containsKey(var1);
   }

   public boolean a(pe var1) {
      return this.g.containsKey(var1.H);
   }

   public pf b(pe var1) {
      return this.g.get(var1.H);
   }

   public void c(pf var1) {
      if (this.d(var1)) {
         if (this.g.containsKey(var1.a())) {
            this.g.get(var1.a()).a(var1);
            this.a(this.g.get(var1.a()), true);
         } else {
            this.g.put(var1.a(), var1);
            this.a(var1);
         }
      }
   }

   public boolean d(pf var1) {
      if (this.bz() == pw.b) {
         int var2 = var1.a();
         if (var2 == pe.l.H || var2 == pe.u.H) {
            return false;
         }
      }

      return true;
   }

   public boolean bm() {
      return this.bz() == pw.b;
   }

   public void l(int var1) {
      this.g.remove(var1);
   }

   public void m(int var1) {
      pf var2 = this.g.remove(var1);
      if (var2 != null) {
         this.b(var2);
      }
   }

   protected void a(pf var1) {
      this.i = true;
      if (!this.o.D) {
         pe.a[var1.a()].b(this, this.by(), var1.c());
      }
   }

   protected void a(pf var1, boolean var2) {
      this.i = true;
      if (var2 && !this.o.D) {
         pe.a[var1.a()].a(this, this.by(), var1.c());
         pe.a[var1.a()].b(this, this.by(), var1.c());
      }
   }

   protected void b(pf var1) {
      this.i = true;
      if (!this.o.D) {
         pe.a[var1.a()].a(this, this.by(), var1.c());
      }
   }

   public void h(float var1) {
      float var2 = this.bn();
      if (var2 > 0.0F) {
         this.i(var2 + var1);
      }
   }

   public final float bn() {
      return this.ac.d(6);
   }

   public void i(float var1) {
      this.ac.b(6, ns.a(var1, 0.0F, this.bu()));
   }

   @Override
   public boolean a(ow var1, float var2) {
      if (this.b(var1)) {
         return false;
      } else if (this.o.D) {
         return false;
      } else {
         this.aQ = 0;
         if (this.bn() <= 0.0F) {
            return false;
         } else if (var1.o() && this.a(pe.n)) {
            return false;
         } else {
            if ((var1 == ow.n || var1 == ow.o) && this.p(4) != null) {
               this.p(4).a((int)(var2 * 4.0F + this.V.nextFloat() * var2 * 2.0F), this);
               var2 *= 0.75F;
            }

            this.aB = 1.5F;
            boolean var3 = true;
            if (this.Z > this.aD / 2.0F) {
               if (var2 <= this.aX) {
                  return false;
               }

               this.d(var1, var2 - this.aX);
               this.aX = var2;
               var3 = false;
            } else {
               this.aX = var2;
               this.Z = this.aD;
               this.d(var1, var2);
               this.au = this.av = 10;
            }

            this.aw = 0.0F;
            pk var4 = var1.j();
            if (var4 != null) {
               if (var4 instanceof pr) {
                  this.b((pr)var4);
               }

               if (var4 instanceof wn) {
                  this.aO = 100;
                  this.aN = (wn)var4;
               } else if (var4 instanceof ua) {
                  ua var5 = (ua)var4;
                  if (var5.cl()) {
                     this.aO = 100;
                     this.aN = null;
                  }
               }
            }

            if (var3) {
               this.o.a(this, (byte)2);
               if (var1 != ow.f) {
                  this.ac();
               }

               if (var4 != null) {
                  double var9 = var4.s - this.s;

                  double var7;
                  for (var7 = var4.u - this.u; var9 * var9 + var7 * var7 < 1.0E-4; var7 = (Math.random() - Math.random()) * 0.01) {
                     var9 = (Math.random() - Math.random()) * 0.01;
                  }

                  this.aw = (float)(ns.b(var7, var9) * 180.0 / Math.PI - this.y);
                  this.a(var4, var2, var9, var7);
               } else {
                  this.aw = (int)(Math.random() * 2.0) * 180;
               }
            }

            if (this.bn() <= 0.0F) {
               String var10 = this.bp();
               if (var3 && var10 != null) {
                  this.a(var10, this.bB(), this.bC());
               }

               this.a(var1);
            } else {
               String var11 = this.bo();
               if (var3 && var11 != null) {
                  this.a(var11, this.bB(), this.bC());
               }
            }

            return true;
         }
      }
   }

   public void b(zx var1) {
      this.a("random.break", 0.8F, 0.8F + this.o.s.nextFloat() * 0.4F);

      for (int var2 = 0; var2 < 5; var2++) {
         aui var3 = new aui((this.V.nextFloat() - 0.5) * 0.1, Math.random() * 0.1 + 0.1, 0.0);
         var3 = var3.a(-this.z * (float) Math.PI / 180.0F);
         var3 = var3.b(-this.y * (float) Math.PI / 180.0F);
         double var4 = -this.V.nextFloat() * 0.6 - 0.3;
         aui var6 = new aui((this.V.nextFloat() - 0.5) * 0.3, var4, 0.6);
         var6 = var6.a(-this.z * (float) Math.PI / 180.0F);
         var6 = var6.b(-this.y * (float) Math.PI / 180.0F);
         var6 = var6.b(this.s, this.t + this.aS(), this.u);
         this.o.a(cy.K, var6.a, var6.b, var6.c, var3.a, var3.b + 0.05, var3.c, zw.b(var1.b()));
      }
   }

   public void a(ow var1) {
      db.getInstance().getWrapper().getActiveModProfile().passEvent(new eX(this.getBadlionEntity()));
      pk var2 = var1.j();
      pr var3 = this.bt();
      if (this.aW >= 0 && var3 != null) {
         var3.b(this, this.aW);
      }

      if (var2 != null) {
         var2.a(this);
      }

      this.aP = true;
      this.bs().g();
      if (!this.o.D) {
         int var4 = 0;
         if (var2 instanceof wn) {
            var4 = ack.i((pr)var2);
         }

         if (this.ba() && this.o.Q().b("doMobLoot")) {
            this.b(this.aO > 0, var4);
            this.a(this.aO > 0, var4);
            if (this.aO > 0 && this.V.nextFloat() < 0.025F + var4 * 0.01F) {
               this.bq();
            }
         }
      }

      this.o.a(this, (byte)3);
   }

   protected void a(boolean var1, int var2) {
   }

   public void a(pk var1, float var2, double var3, double var5) {
      if (this.V.nextDouble() >= this.a(vy.c).e()) {
         this.ai = true;
         float var7 = ns.a(var3 * var3 + var5 * var5);
         float var8 = 0.4F;
         this.v /= 2.0;
         this.w /= 2.0;
         this.x /= 2.0;
         this.v -= var3 / var7 * var8;
         this.w += var8;
         this.x -= var5 / var7 * var8;
         if (this.w > 0.4F) {
            this.w = 0.4F;
         }
      }
   }

   protected String bo() {
      return "game.neutral.hurt";
   }

   protected String bp() {
      return "game.neutral.die";
   }

   protected void bq() {
   }

   protected void b(boolean var1, int var2) {
   }

   public boolean k_() {
      int var1 = ns.c(this.s);
      int var2 = ns.c(this.aR().b);
      int var3 = ns.c(this.u);
      afh var4 = this.o.getBlockState(var1, var2, var3).c();
      return (var4 == afi.au || var4 == afi.bn) && (!(this instanceof wn) || !((wn)this).v());
   }

   @Override
   public boolean ai() {
      return !this.I && this.bn() > 0.0F;
   }

   @Override
   public void e(float var1, float var2) {
      super.e(var1, var2);
      pf var3 = this.b(pe.j);
      float var4 = var3 != null ? var3.c() + 1 : 0.0F;
      int var5 = ns.f((var1 - 3.0F - var4) * var2);
      if (var5 > 0) {
         this.a(this.n(var5), 1.0F, 1.0F);
         this.a(ow.i, (float)var5);
         int var6 = ns.c(this.s);
         int var7 = ns.c(this.t - 0.2F);
         int var8 = ns.c(this.u);
         afh var9 = this.o.getBlockState(var6, var7, var8).c();
         if (var9.t() != arm.a) {
            afh.b var10 = var9.H;
            this.a(var10.c(), var10.d() * 0.5F, var10.e() * 0.75F);
         }
      }
   }

   protected String n(int var1) {
      return var1 > 4 ? "game.neutral.hurt.fall.big" : "game.neutral.hurt.fall.small";
   }

   @Override
   public void ar() {
      this.au = this.av = 10;
      this.aw = 0.0F;
   }

   public int br() {
      int var1 = 0;

      for (zx var5 : this.as()) {
         if (var5 != null && var5.b() instanceof yj) {
            int var6 = ((yj)var5.b()).c;
            var1 += var6;
         }
      }

      return var1;
   }

   protected void j(float var1) {
   }

   protected float b(ow var1, float var2) {
      if (!var1.e()) {
         int var3 = 25 - this.br();
         float var4 = var2 * var3;
         this.j(var2);
         var2 = var4 / 25.0F;
      }

      return var2;
   }

   protected float c(ow var1, float var2) {
      if (var1.h()) {
         return var2;
      } else {
         if (this.a(pe.m) && var1 != ow.j) {
            int var3 = (this.b(pe.m).c() + 1) * 5;
            int var4 = 25 - var3;
            float var5 = var2 * var4;
            var2 = var5 / 25.0F;
         }

         if (var2 <= 0.0F) {
            return 0.0F;
         } else {
            int var6 = ack.a(this.as(), var1);
            if (var6 > 20) {
               var6 = 20;
            }

            if (var6 > 0 && var6 <= 20) {
               int var7 = 25 - var6;
               float var8 = var2 * var7;
               var2 = var8 / 25.0F;
            }

            return var2;
         }
      }
   }

   protected void d(ow var1, float var2) {
      if (!this.b(var1)) {
         var2 = this.b(var1, var2);
         var2 = this.c(var1, var2);
         float var7 = Math.max(var2 - this.bN(), 0.0F);
         this.m(this.bN() - (var2 - var7));
         if (var7 != 0.0F) {
            float var4 = this.bn();
            this.i(var4 - var7);
            this.bs().a(var1, var4, var7);
            this.m(this.bN() - var7);
         }
      }
   }

   public ov bs() {
      return this.f;
   }

   public pr bt() {
      return (pr)(this.f.c() != null ? this.f.c() : (this.aN != null ? this.aN : (this.bi != null ? this.bi : null)));
   }

   public final float bu() {
      return (float)this.a(vy.a).e();
   }

   public final int bv() {
      return this.ac.a(9);
   }

   public final void o(int var1) {
      this.ac.b(9, (byte)var1);
   }

   private int n() {
      int var1 = db.getInstance().getActiveModProfile().getItemSize().n(this.getBadlionEntity());
      if (var1 != -1) {
         return var1;
      } else {
         return this.a(pe.e) ? 6 - (1 + this.b(pe.e).c()) * 1 : (this.a(pe.f) ? 6 + (1 + this.b(pe.f).c()) * 2 : 6);
      }
   }

   public void bw() {
      if (!this.ar || this.as >= this.n() / 2 || this.as < 0) {
         this.as = -1;
         this.ar = true;
         if (this.o instanceof le) {
            ((le)this.o).s().a(this, new fq(this, 0));
         }
      }
   }

   @Override
   public void a(byte var1) {
      if (var1 == 2) {
         this.aB = 1.5F;
         this.Z = this.aD;
         this.au = this.av = 10;
         db.getInstance().getWrapper().getActiveModProfile().passEvent(new eY(this.getBadlionEntity()));
         this.aw = 0.0F;
         String var2 = this.bo();
         if (var2 != null) {
            this.a(this.bo(), this.bB(), (this.V.nextFloat() - this.V.nextFloat()) * 0.2F + 1.0F);
         }

         this.a(ow.k, 0.0F);
      } else if (var1 == 3) {
         String var3 = this.bp();
         if (var3 != null) {
            this.a(this.bp(), this.bB(), (this.V.nextFloat() - this.V.nextFloat()) * 0.2F + 1.0F);
         }

         this.i(0.0F);
         this.a(ow.k);
      } else {
         super.a(var1);
      }
   }

   @Override
   protected void O() {
      this.a(ow.j, 4.0F);
   }

   protected void bx() {
      int var1 = this.n();
      if (this.ar) {
         this.as++;
         if (this.as >= var1) {
            this.as = 0;
            this.ar = false;
         }
      } else {
         this.as = 0;
      }

      this.az = (float)this.as / var1;
   }

   public qc a(qb var1) {
      return this.by().a(var1);
   }

   public qf by() {
      if (this.c == null) {
         this.c = new qi();
      }

      return this.c;
   }

   public pw bz() {
      return pw.a;
   }

   public abstract zx bA();

   public abstract zx p(int var1);

   public abstract zx q(int var1);

   @Override
   public abstract void c(int var1, zx var2);

   @Override
   public void d(boolean var1) {
      super.d(var1);
      qc var2 = this.a(vy.d);
      if (var2.a(a) != null) {
         var2.c(b);
      }

      if (var1) {
         var2.b(b);
      }
   }

   @Override
   public abstract zx[] as();

   protected float bB() {
      return 1.0F;
   }

   protected float bC() {
      return this.j_() ? (this.V.nextFloat() - this.V.nextFloat()) * 0.2F + 1.5F : (this.V.nextFloat() - this.V.nextFloat()) * 0.2F + 1.0F;
   }

   protected boolean bD() {
      return this.bn() <= 0.0F;
   }

   public void q(pk var1) {
      double var2 = var1.s;
      double var4 = var1.aR().b + var1.K;
      double var6 = var1.u;
      byte var8 = 1;

      for (int var9 = -var8; var9 <= var8; var9++) {
         for (int var10 = -var8; var10 < var8; var10++) {
            if (var9 != 0 || var10 != 0) {
               int var11 = (int)(this.s + var9);
               int var12 = (int)(this.u + var10);
               aug var13 = this.getBoundingBoxMirror().offsetThis(var9, 1.0, var10);
               if (!this.o.hasCollisionBoxes(var13)) {
                  if (adm.doesBlockHaveSolidTopSurface(this.o, var11, (int)this.t, var12)) {
                     this.a(this.s + var9, this.t + 1.0, this.u + var10);
                     return;
                  }

                  if (adm.doesBlockHaveSolidTopSurface(this.o, var11, (int)this.t - 1, var12)
                     || this.o.getBlockState(var11, (int)this.t - 1, var12).c().t() == arm.h) {
                     var2 = this.s + var9;
                     var4 = this.t + 1.0;
                     var6 = this.u + var10;
                  }
               }
            }
         }
      }

      this.a(var2, var4, var6);
   }

   @Override
   public boolean aO() {
      return false;
   }

   protected float bE() {
      return 0.42F;
   }

   protected void bF() {
      this.w = this.bE();
      if (this.a(pe.j)) {
         this.w = this.w + (this.b(pe.j).c() + 1) * 0.1F;
      }

      if (this.aw()) {
         float var1 = this.y * (float) (Math.PI / 180.0);
         this.v = this.v - ns.a(var1) * 0.2F;
         this.x = this.x + ns.b(var1) * 0.2F;
      }

      this.ai = true;
   }

   protected void bG() {
      this.w += 0.04F;
   }

   protected void bH() {
      this.w += 0.04F;
   }

   public void g(float var1, float var2) {
      if (this.bM()) {
         if (!this.V() || this instanceof wn && ((wn)this).bA.b) {
            if ((!(this instanceof wn) || !((wn)this).bA.b) && this.ab()) {
               double var10 = this.t;
               this.a(var1, var2, 0.02F);
               this.d(this.v, this.w, this.x);
               this.v *= 0.5;
               this.w *= 0.5;
               this.x *= 0.5;
               this.w -= 0.02;
               if (this.D && this.c(this.v, this.w + 0.6F - this.t + var10, this.x)) {
                  this.w = 0.3F;
               }
            } else {
               float var8 = 0.91F;
               if (this.C) {
                  var8 = this.o.getBlockState(ns.c(this.s), ns.c(this.aR().b) - 1, ns.c(this.u)).c().L * 0.91F;
               }

               float var4 = 0.16277136F / (var8 * var8 * var8);
               float var12;
               if (this.C) {
                  var12 = this.bI() * var4;
               } else {
                  var12 = this.aM;
               }

               this.a(var1, var2, var12);
               var8 = 0.91F;
               if (this.C) {
                  var8 = this.o.getBlockState(ns.c(this.s), ns.c(this.aR().b) - 1, ns.c(this.u)).c().L * 0.91F;
               }

               if (this.k_()) {
                  float var14 = 0.15F;
                  this.v = ns.a(this.v, -var14, var14);
                  this.x = ns.a(this.x, -var14, var14);
                  this.O = 0.0F;
                  if (this.w < -0.15) {
                     this.w = -0.15;
                  }

                  boolean var15 = this.av() && this instanceof wn;
                  if (var15 && this.w < 0.0) {
                     this.w = 0.0;
                  }
               }

               this.d(this.v, this.w, this.x);
               if (this.D && this.k_()) {
                  this.w = 0.2;
               }

               if (this.o.D && (!this.o.isBlockLoaded((int)this.s, 0, (int)this.u) || !this.o.a((int)this.s >> 4, (int)this.u >> 4).o())) {
                  if (this.t > 0.0) {
                     this.w = -0.1;
                  } else {
                     this.w = 0.0;
                  }
               } else {
                  this.w -= 0.08;
               }

               this.w *= 0.98F;
               this.v *= var8;
               this.x *= var8;
            }
         } else {
            double var3 = this.t;
            float var5 = 0.8F;
            float var6 = 0.02F;
            float var7 = ack.b(this);
            if (var7 > 3.0F) {
               var7 = 3.0F;
            }

            if (!this.C) {
               var7 *= 0.5F;
            }

            if (var7 > 0.0F) {
               var5 += (0.54600006F - var5) * var7 / 3.0F;
               var6 += (this.bI() * 1.0F - var6) * var7 / 3.0F;
            }

            this.a(var1, var2, var6);
            this.d(this.v, this.w, this.x);
            this.v *= var5;
            this.w *= 0.8F;
            this.x *= var5;
            this.w -= 0.02;
            if (this.D && this.c(this.v, this.w + 0.6F - this.t + var3, this.x)) {
               this.w = 0.3F;
            }
         }
      }

      this.aA = this.aB;
      double var11 = this.s - this.p;
      double var13 = this.u - this.r;
      float var16 = ns.a(var11 * var11 + var13 * var13) * 4.0F;
      if (var16 > 1.0F) {
         var16 = 1.0F;
      }

      this.aB = this.aB + (var16 - this.aB) * 0.4F;
      this.aC = this.aC + this.aB;
   }

   public float bI() {
      return this.bm;
   }

   public void k(float var1) {
      this.bm = var1;
   }

   public boolean r(pk var1) {
      this.p(var1);
      return false;
   }

   public boolean bJ() {
      return false;
   }

   @Override
   public void t_() {
      super.t_();
      if (!this.o.D) {
         int var1 = this.bv();
         if (var1 > 0) {
            if (this.at <= 0) {
               this.at = 20 * (30 - var1);
            }

            this.at--;
            if (this.at <= 0) {
               this.o(var1 - 1);
            }
         }

         for (int var2 = 0; var2 < 5; var2++) {
            zx var3 = this.h[var2];
            zx var4 = this.p(var2);
            if (!zx.b(var4, var3)) {
               ((le)this.o).s().a(this, new hn(this.F(), var2, var4));
               if (var3 != null) {
                  this.c.a(var3.B());
               }

               if (var4 != null) {
                  this.c.b(var4.B());
               }

               this.h[var2] = var4 == null ? null : var4.k();
            }
         }

         if (this.W % 20 == 0) {
            this.bs().g();
         }
      }

      this.m();
      double var9 = this.s - this.p;
      double var10 = this.u - this.r;
      float var5 = (float)(var9 * var9 + var10 * var10);
      float var6 = this.aI;
      float var7 = 0.0F;
      this.aR = this.aS;
      float var8 = 0.0F;
      if (var5 > 0.0025000002F) {
         var8 = 1.0F;
         var7 = (float)Math.sqrt(var5) * 3.0F;
         var6 = (float)ns.b(var10, var9) * 180.0F / (float) Math.PI - 90.0F;
      }

      if (this.az > 0.0F) {
         var6 = this.y;
      }

      if (!this.C) {
         var8 = 0.0F;
      }

      this.aS = this.aS + (var8 - this.aS) * 0.3F;
      this.o.B.a("headTurn");
      var7 = this.h(var6, var7);
      this.o.B.b();
      this.o.B.a("rangeChecks");
      this.A = net.badlion.clientcommon.util.aq.ad(this.y, this.A);
      this.aJ = net.badlion.clientcommon.util.aq.ad(this.aI, this.aJ);
      this.B = net.badlion.clientcommon.util.aq.ad(this.z, this.B);
      this.aL = net.badlion.clientcommon.util.aq.ad(this.aK, this.aL);
      this.o.B.b();
      this.aT += var7;
   }

   protected float h(float var1, float var2) {
      float var3 = ns.g(var1 - this.aI);
      this.aI += var3 * 0.3F;
      float var4 = ns.g(this.y - this.aI);
      boolean var5 = var4 < -90.0F || var4 >= 90.0F;
      if (var4 < -75.0F) {
         var4 = -75.0F;
      }

      if (var4 >= 75.0F) {
         var4 = 75.0F;
      }

      this.aI = this.y - var4;
      if (var4 * var4 > 2500.0F) {
         this.aI += var4 * 0.2F;
      }

      if (var5) {
         var2 *= -1.0F;
      }

      return var2;
   }

   public void m() {
      if (this.bn > 0) {
         this.bn--;
      }

      if (this.bc > 0) {
         double var1 = this.s + (this.bd - this.s) / this.bc;
         double var3 = this.t + (this.be - this.t) / this.bc;
         double var5 = this.u + (this.bf - this.u) / this.bc;
         double var7 = ns.g(this.bg - this.y);
         this.y = (float)(this.y + var7 / this.bc);
         this.z = (float)(this.z + (this.bh - this.z) / this.bc);
         this.bc--;
         this.b(var1, var3, var5);
         this.b(this.y, this.z);
      } else if (!this.bM()) {
         this.v *= 0.98;
         this.w *= 0.98;
         this.x *= 0.98;
      }

      if (Math.abs(this.v) < 0.005) {
         this.v = 0.0;
      }

      if (Math.abs(this.w) < 0.005) {
         this.w = 0.0;
      }

      if (Math.abs(this.x) < 0.005) {
         this.x = 0.0;
      }

      this.o.B.a("ai");
      if (this.bD()) {
         this.aY = false;
         this.aZ = 0.0F;
         this.ba = 0.0F;
         this.bb = 0.0F;
      } else if (this.bM()) {
         this.o.B.a("newAi");
         this.bK();
         this.o.B.b();
      }

      this.o.B.b();
      this.o.B.a("jump");
      if (this.aY) {
         if (this.V()) {
            this.bG();
         } else if (this.ab()) {
            this.bH();
         } else if (this.C && this.bn == 0) {
            this.bF();
            this.bn = 10;
         }
      } else {
         this.bn = 0;
      }

      this.o.B.b();
      this.o.B.a("travel");
      this.aZ *= 0.98F;
      this.ba *= 0.98F;
      this.bb *= 0.9F;
      this.g(this.aZ, this.ba);
      this.o.B.b();
      this.o.B.a("push");
      if (!this.o.D) {
         this.bL();
      }

      this.o.B.b();
   }

   protected void bK() {
   }

   protected void bL() {
      List var1 = this.o.a(this, this.aR().b(0.2F, 0.0, 0.2F), Predicates.and(po.d, new pr$1(this)));
      if (!var1.isEmpty()) {
         for (int var2 = 0; var2 < var1.size(); var2++) {
            pk var3 = (pk)var1.get(var2);
            this.s(var3);
         }
      }
   }

   protected void s(pk var1) {
      var1.i(this);
   }

   @Override
   public void a(pk var1) {
      if (this.m != null && var1 == null) {
         if (!this.o.D) {
            this.q(this.m);
         }

         if (this.m != null) {
            this.m.l = null;
         }

         this.m = null;
      } else {
         super.a(var1);
      }
   }

   @Override
   public void ak() {
      super.ak();
      this.aR = this.aS;
      this.aS = 0.0F;
      this.O = 0.0F;
   }

   @Override
   public void a(double var1, double var3, double var5, float var7, float var8, int var9, boolean var10) {
      this.bd = var1;
      this.be = var3;
      this.bf = var5;
      this.bg = var7;
      this.bh = var8;
      this.bc = var9;
   }

   public void i(boolean var1) {
      this.aY = var1;
   }

   public void a(pk var1, int var2) {
      if (!var1.I && !this.o.D) {
         la var3 = ((le)this.o).s();
         if (var1 instanceof uz) {
            var3.a(var1, new hy(var1.F(), this.F()));
         }

         if (var1 instanceof wq) {
            var3.a(var1, new hy(var1.F(), this.F()));
         }

         if (var1 instanceof pp) {
            var3.a(var1, new hy(var1.F(), this.F()));
         }
      }
   }

   public boolean t(pk var1) {
      return this.o.a(new aui(this.s, this.t + this.aS(), this.u), new aui(var1.s, var1.t + var1.aS(), var1.u)) == null;
   }

   @Override
   public aui ap() {
      return this.d(1.0F);
   }

   @Override
   public aui d(float var1) {
      if (var1 == 1.0F) {
         return this.f(this.z, this.aK);
      } else {
         float var2 = this.B + (this.z - this.B) * var1;
         float var3 = this.aL + (this.aK - this.aL) * var1;
         return this.f(var2, var3);
      }
   }

   public float l(float var1) {
      if (this instanceof bew) {
         bew var2 = (bew)this;
         if (var2.bR() > 0) {
            f var3 = Wrapper.getInstance().getActiveModProfile().getAnimations();
            if (!var3.isEnabled()) {
               return 0.0F;
            }

            if (var3.bcG().isFalse() || !var3.bcH().isTrue() && var2.bQ().b() == zy.f) {
               return 0.0F;
            }
         }
      }

      float var4 = this.az - this.ay;
      if (var4 < 0.0F) {
         var4++;
      }

      return this.ay + var4 * var1;
   }

   public boolean bM() {
      return !this.o.D;
   }

   @Override
   public boolean ad() {
      return !this.I;
   }

   @Override
   public boolean ae() {
      return !this.I;
   }

   @Override
   protected void ac() {
      this.G = this.V.nextDouble() >= this.a(vy.c).e();
   }

   @Override
   public float aC() {
      return this.aK;
   }

   @Override
   public void f(float var1) {
      this.aK = var1;
   }

   @Override
   public void g(float var1) {
      this.aI = var1;
   }

   public float bN() {
      return this.bo;
   }

   public void m(float var1) {
      if (var1 < 0.0F) {
         var1 = 0.0F;
      }

      this.bo = var1;
   }

   public auq bO() {
      return this.o.Z().h(this.aK().toString());
   }

   public boolean c(pr var1) {
      return this.a(var1.bO());
   }

   public boolean a(auq var1) {
      return this.bO() != null ? this.bO().a(var1) : false;
   }

   public void h_() {
   }

   public void j() {
   }

   protected void bP() {
      this.i = true;
   }

   public aDj getCosmeticRenderData() {
      if (this.cosmeticRenderData == null) {
         this.cosmeticRenderData = new aDj();
      }

      return this.cosmeticRenderData;
   }

   public UO getBadlionEntity() {
      return (UO)super.getBadlionEntity();
   }

   @Override
   public void J() {
      if (!this.I) {
         super.J();
         if (this.o.D) {
            db.getInstance().getActiveModProfile().passEvent(new eX(this.getBadlionEntity()));
         }

         if (this == ave.A().h) {
            Wrapper.getInstance().getActiveModProfile().passEvent(new fv(ave.A().h.getBadlionEntity(), new aQu(this.bs().b())));
         }
      }
   }
}
