package mc;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.google.gson.JsonSyntaxException;
import java.io.IOException;
import java.util.Collection;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.stream.Collectors;
import net.badlion.a.LE;
import net.badlion.a.aKl;
import net.badlion.a.aQl;
import net.badlion.a.aQt;
import net.badlion.a.aS;
import net.badlion.a.abS;
import net.badlion.a.agf;
import net.badlion.a.ais;
import net.badlion.a.ana;
import net.badlion.a.anb;
import net.badlion.a.asw;
import net.badlion.a.cI;
import net.badlion.a.db;
import net.badlion.a.dt;
import net.badlion.a.fg;
import net.badlion.client.Wrapper;
import net.badlion.client.mods.misc.BlockOverlay;
import net.badlion.clientcommon.hooks.d;
import net.badlion.clientcommon.manager.buffer.c;
import net.badlion.clientcommon.util.bk;
import net.badlion.clientcommon.util.h;
import net.badlion.clientcommon.util.v;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL15;
import org.lwjgl.util.vector.Vector3f;
import org.lwjgl.util.vector.Vector4f;

public class bfr implements ado, bnj {
   public Object renderedEntity;

   private static final Logger b = LogManager.getLogger();
   private static final jy c = new jy("textures/environment/moon_phases.png");
   private static final jy d = new jy("textures/environment/sun.png");
   private static final jy e = new jy("textures/environment/clouds.png");
   private static final jy f = new jy("textures/environment/end_sky.png");
   private static final jy g = new jy("textures/misc/forcefield.png");
   private final ave h;
   private final bmj i;
   private final biu j;
   private bdb k;
   public Set<bht> l = Sets.newLinkedHashSet();
   private List<bfr.a> m = Lists.newArrayListWithCapacity(69696);
   private final Set<akw> n = Sets.newHashSet();
   public bga o;
   private int p = -1;
   private int q = -1;
   private int r = -1;
   private bmu s;
   private bmt t;
   private bmt u;
   private bmt v;
   private int w;
   public final Map<Integer, kw> x = Maps.newHashMap();
   private final Map<cj, bpj> y = Maps.newHashMap();
   private final bmi[] z = new bmi[10];
   private bfw A;
   private blr B;
   private double C = Double.MIN_VALUE;
   private double D = Double.MIN_VALUE;
   private double E = Double.MIN_VALUE;
   private int F = Integer.MIN_VALUE;
   private int G = Integer.MIN_VALUE;
   private int H = Integer.MIN_VALUE;
   private double I = Double.MIN_VALUE;
   private double J = Double.MIN_VALUE;
   private double K = Double.MIN_VALUE;
   private double L = Double.MIN_VALUE;
   private double M = Double.MIN_VALUE;
   private final bho N = new bho();
   private bfh O;
   private int P = -1;
   private int Q = 2;
   private int R;
   private int S;
   private int T;
   private boolean U = false;
   private bid V;
   private final Vector4f[] W = new Vector4f[8];
   private final bqr X = new bqr();
   private boolean Y = false;
   bhu a;
   private double Z;
   private double aa;
   private double ab;
   private boolean ac = true;
   public c tileEntityData;
   public boolean renderingTileEntities = false;

   public bfr(ave var1) {
      this.h = var1;
      this.j = var1.af();
      this.i = var1.P();
      this.i.a(g);
      GL11.glTexParameteri(3553, 10242, 10497);
      GL11.glTexParameteri(3553, 10243, 10497);
      bfl.i(0);
      this.n();
      this.Y = bqs.f();
      if (this.Y) {
         this.O = new bfy();
         this.a = new bhv();
      } else {
         this.O = new bft();
         this.a = new bhr();
      }

      this.s = new bmu();
      this.s.a(new bmv(0, bmv.a.a, bmv.b.a, 3));
      this.q();
      this.p();
      this.o();
      if (aKl.cKt) {
         this.tileEntityData = new c("te-vbo", false);
      }
   }

   public void a(bni var1) {
      db.jo.Qi();
      this.n();
   }

   private void n() {
      bmh var1 = this.h.T();

      for (int var2 = 0; var2 < this.z.length; var2++) {
         this.z[var2] = var1.a("minecraft:blocks/destroy_stage_" + var2);
      }
   }

   public void b() {
      if (bqs.O) {
         if (blu.b() == null) {
            blu.a();
         }

         jy var1 = new jy("shaders/post/entity_outline.json");

         try {
            this.B = new blr(this.h.P(), this.h.Q(), this.h.b(), var1);
            this.B.a(this.h.d, this.h.e);
            this.A = this.B.a("final");
         } catch (IOException var3) {
            b.warn("Failed to load shader: " + var1, var3);
            this.B = null;
            this.A = null;
         } catch (JsonSyntaxException var4) {
            b.warn("Failed to load shader: " + var1, var4);
            this.B = null;
            this.A = null;
         }
      } else {
         this.B = null;
         this.A = null;
      }
   }

   public void c() {
      if (this.d()) {
         bfl.l();
         bfl.a(770, 771, 0, 1);
         this.A.a(this.h.d, this.h.e, false);
         bfl.k();
         bfl.j();
      }
   }

   protected boolean d() {
      if (this.A == null || this.B == null || this.h.h == null) {
         return false;
      } else if (!asw.isOnSkyblock()) {
         return this.h.h.v() && this.h.t.ar.d();
      } else {
         ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
         return var1.isEnabled() && (var1.aCy() || var1.glowingDungeonTeammates.isTrue() || var1.realLividTracker.isTrue());
      }
   }

   private void o() {
      bfx var1 = bfx.a();
      bfd var2 = var1.c();
      if (this.v != null) {
         this.v.c();
      }

      if (this.r >= 0) {
         avd.b(this.r);
         this.r = -1;
      }

      if (this.Y) {
         this.v = new bmt(this.s);
         this.a(var2, -16.0F, true);
         var2.e();
         var2.b();
         this.v.a(var2.f());
      } else {
         this.r = avd.a(1);
         GL11.glNewList(this.r, 4864);
         this.a(var2, -16.0F, true);
         var1.b();
         GL11.glEndList();
      }
   }

   private void p() {
      bfx var1 = bfx.a();
      bfd var2 = var1.c();
      if (this.u != null) {
         this.u.c();
      }

      if (this.q >= 0) {
         avd.b(this.q);
         this.q = -1;
      }

      if (this.Y) {
         this.u = new bmt(this.s);
         this.a(var2, 16.0F, false);
         var2.e();
         var2.b();
         this.u.a(var2.f());
      } else {
         this.q = avd.a(1);
         GL11.glNewList(this.q, 4864);
         this.a(var2, 16.0F, false);
         var1.b();
         GL11.glEndList();
      }
   }

   private void a(bfd var1, float var2, boolean var3) {
      byte var4 = 64;
      byte var5 = 6;
      var1.a(7, bms.e);

      for (short var6 = -384; var6 <= 384; var6 += 64) {
         for (short var7 = -384; var7 <= 384; var7 += 64) {
            float var8 = var6;
            float var9 = var6 + 64;
            if (var3) {
               var9 = var6;
               var8 = var6 + 64;
            }

            var1.b((double)var8, (double)var2, (double)var7).d();
            var1.b((double)var9, (double)var2, (double)var7).d();
            var1.b((double)var9, (double)var2, (double)(var7 + 64)).d();
            var1.b((double)var8, (double)var2, (double)(var7 + 64)).d();
         }
      }
   }

   private void q() {
      bfx var1 = bfx.a();
      bfd var2 = var1.c();
      if (this.t != null) {
         this.t.c();
      }

      if (this.p >= 0) {
         avd.b(this.p);
         this.p = -1;
      }

      if (this.Y) {
         this.t = new bmt(this.s);
         this.a(var2);
         var2.e();
         var2.b();
         this.t.a(var2.f());
      } else {
         this.p = avd.a(1);
         bfl.E();
         GL11.glNewList(this.p, 4864);
         this.a(var2);
         var1.b();
         GL11.glEndList();
         bfl.F();
      }
   }

   private void a(bfd var1) {
      Random var2 = new Random(10842L);
      var1.a(7, bms.e);

      for (int var3 = 0; var3 < 1500; var3++) {
         double var4 = var2.nextFloat() * 2.0F - 1.0F;
         double var6 = var2.nextFloat() * 2.0F - 1.0F;
         double var8 = var2.nextFloat() * 2.0F - 1.0F;
         double var10 = 0.15F + var2.nextFloat() * 0.1F;
         double var12 = var4 * var4 + var6 * var6 + var8 * var8;
         if (var12 < 1.0 && var12 > 0.01) {
            var12 = 1.0 / Math.sqrt(var12);
            var4 *= var12;
            var6 *= var12;
            var8 *= var12;
            double var14 = var4 * 100.0;
            double var16 = var6 * 100.0;
            double var18 = var8 * 100.0;
            double var20 = Math.atan2(var4, var8);
            double var22 = Math.sin(var20);
            double var24 = Math.cos(var20);
            double var26 = Math.atan2(Math.sqrt(var4 * var4 + var8 * var8), var6);
            double var28 = Math.sin(var26);
            double var30 = Math.cos(var26);
            double var32 = var2.nextDouble() * Math.PI * 2.0;
            double var34 = Math.sin(var32);
            double var36 = Math.cos(var32);

            for (int var38 = 0; var38 < 4; var38++) {
               double var39 = 0.0;
               double var41 = ((var38 & 2) - 1) * var10;
               double var43 = ((var38 + 1 & 2) - 1) * var10;
               double var45 = 0.0;
               double var47 = var41 * var36 - var43 * var34;
               double var49 = var43 * var36 + var41 * var34;
               double var51 = var47 * var28 + 0.0 * var30;
               double var53 = 0.0 * var28 - var47 * var30;
               double var55 = var53 * var22 - var49 * var24;
               double var57 = var49 * var22 + var53 * var24;
               var1.b(var14 + var55, var16 + var51, var18 + var57).d();
            }
         }
      }
   }

   public void a(bdb var1) {
      net.badlion.clientcommon.util.v.a(net.badlion.clientcommon.util.v.b.cDo);
      if (this.k != null) {
         this.k.b(this);
      }

      this.C = Double.MIN_VALUE;
      this.D = Double.MIN_VALUE;
      this.E = Double.MIN_VALUE;
      this.F = Integer.MIN_VALUE;
      this.G = Integer.MIN_VALUE;
      this.H = Integer.MIN_VALUE;
      this.j.a(var1);
      this.k = var1;
      if (var1 != null) {
         var1.a(this);
         this.a();
      }
   }

   public void a() {
      if (this.k != null) {
         this.ac = true;
         afi.t.b(this.h.t.i);
         afi.u.b(this.h.t.i);
         this.P = this.h.t.c;
         boolean var1 = this.Y;
         this.Y = bqs.f();
         if (var1 && !this.Y) {
            this.O = new bft();
            this.a = new bhr();
         } else if (!var1 && this.Y) {
            this.O = new bfy();
            this.a = new bhv();
         }

         if (var1 != this.Y) {
            this.q();
            this.p();
            this.o();
         }

         if (this.o != null) {
            this.o.a();
         }

         this.e();
         synchronized (this.n) {
            this.n.clear();
         }

         this.o = new bga(this.k, this.h.t.c, this, this.a);
         if (this.k != null) {
            pk var5 = this.h.ac();
            if (var5 != null) {
               this.o.a(var5.s, var5.u);
            }
         }

         this.Q = 2;
      }
   }

   protected void e() {
      this.l.clear();
      this.N.b();
   }

   public void a(int var1, int var2) {
      if (bqs.O && this.B != null) {
         this.B.a(var1, var2);
      }
   }

   public void a(pk var1, bia var2, float var3) {
      if (this.Q > 0) {
         this.Q--;
      } else {
         double var4 = var1.p + (var1.s - var1.p) * var3;
         double var6 = var1.q + (var1.t - var1.q) * var3;
         double var8 = var1.r + (var1.u - var1.r) * var3;
         this.k.B.a("prepare");
         dt.w("prepare");
         bhc.a.a(this.k, this.h.P(), this.h.k, this.h.ac(), var3);
         this.j.a(this.k, this.h.k, this.h.ac(), this.h.i, this.h.t, var3);
         this.R = 0;
         this.S = 0;
         this.T = 0;
         pk var10 = this.h.ac();
         double var11 = var10.P + (var10.s - var10.P) * var3;
         double var13 = var10.Q + (var10.t - var10.Q) * var3;
         double var15 = var10.R + (var10.u - var10.R) * var3;
         bhc.b = var11;
         bhc.c = var13;
         bhc.d = var15;
         this.j.a(var11, var13, var15);
         this.h.o.i();
         dt.x("prepare");
         this.k.B.c("global");
         List var17 = this.k.E();
         this.R = var17.size();
         if (Wrapper.getInstance().getActiveModProfile().getBetterframesConfig().getNoFog().booleanValue() && this.h.o.fogNormal) {
            bfl.n();
         }

         biu var18 = this.j;
         bdb var19 = this.k;
         ave var20 = this.h;
         int var21 = var20.t.aB;
         bew var22 = var20.h;
         dt.w("weather");
         List var23 = var19.k;

         for (int var24 = 0; var24 < var23.size(); var24++) {
            pk var25 = (pk)var23.get(var24);
            this.S++;
            if (var25.h(var4, var6, var8)) {
               var18.a(var25, var3);
            }
         }

         dt.x("weather");
         if (this.d()) {
            bfl.c(519);
            bfl.n();
            this.A.f();
            this.A.a(false);
            this.k.B.c("entityOutlines");
            dt.w("outline");
            avc.a();
            this.j.c(true);
            boolean var34 = var10 instanceof pr && ((pr)var10).bJ();
            boolean var36 = this.h.t.ar.d();

            for (int var26 = 0; var26 < var17.size(); var26++) {
               pk var27 = (pk)var17.get(var26);
               boolean var28 = var27.h(var4, var6, var8) && (var27.ah || var2.a(var27.aR()) || var27.l == this.h.h);
               if (var28) {
                  boolean var29 = false;
                  if (asw.isOnSkyblock()) {
                     if (!aS.a(this.h, var27)) {
                        continue;
                     }

                     var29 = true;
                  } else if (!var36 || !(var27 instanceof wn)) {
                     continue;
                  }

                  if (var27 != this.h.ac() || this.h.t.aB != 0 || var34) {
                     this.j.a(var27, var3);
                  }

                  if (var29) {
                     aS.dT();
                  }
               }
            }

            this.j.c(false);
            avc.b();
            bfl.a(false);
            this.B.a(var3);
            bfl.e();
            bfl.a(true);
            this.h.b().a(false);
            bfl.m();
            bfl.l();
            bfl.g();
            bfl.c(515);
            bfl.j();
            bfl.d();
            dt.x("outline");
         }

         this.k.B.c("entities");
         dt.w("entities");
         int var35 = this.S;
         boolean var37 = var10 instanceof pr && ((pr)var10).bJ();
         int var38 = 0;

         for (int var43 = var17.size(); var38 < var43; var38++) {
            pk var47 = (pk)var17.get(var38);
            boolean var51;
            if (var21 > 0 && var47 == var10) {
               aug var30 = var47.aR();
               var47.a(var30.a(var30.c(-var47.s + var47.P, -var47.t + var47.Q, -var47.u + var47.R)));
               var51 = var18.a(var47, var2, var4, var6, var8) || var47.l == var22;
               var47.a(var30);
            } else {
               var51 = var18.a(var47, var2, var4, var6, var8) || var47.l == var22;
            }

            if (var51) {
               if ((var47 != var10 || var21 != 0 || var37)
                  && (var47.t < 0.0 || var47.t >= 256.0 || var19.isBlockLoaded(ns.c(var47.s), ns.c(var47.t), ns.c(var47.u)))) {
                  var35++;
                  var18.a(var47, var3);
               }
            } else if (var47 instanceof xd) {
               var18.b(var47, var3);
            }
         }

         this.S = var35;
         db.getInstance().fc().JM();
         dt.x("entities");
         if (db.kH == null) {
            db.kH = new LE();
         }

         if (LE.Mm()) {
            bfl.g(33985);
            if (db.getInstance().getWrapper().getActiveModProfile().getFullbright().useFullbright()) {
               this.h.P().a(((aQl)db.getInstance().getWrapper().getActiveModProfile().getFullbright().getFullbrightLightmapTexture()).getResourceLocation());
            } else {
               bfl.i(ave.A().o.G.b());
            }

            bfl.g(33984);
            bfl.i(ave.A().P().b(bmh.g).b());
            db.kH.render();
         }

         this.k.B.c("blockentities");
         avc.b();
         dt.w("render-tile-entities");
         this.startTileEntities();

         for (bfr.a var44 : this.m) {
            List var48 = var44.a.g().b();
            if (!var48.isEmpty()) {
               int var52 = 0;

               for (int var54 = var48.size(); var52 < var54; var52++) {
                  akw var31 = (akw)var48.get(var52);
                  if (!(var31 instanceof alo) || !db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getDisableSkulls().getValue()) {
                     bhc.a.a(var31, var3, -1);
                  }
               }
            }
         }

         dt.x("render-tile-entities");
         Wrapper.getInstance().getActiveModProfile().passEvent(new fg());
         dt.w("set-tile-entities");
         synchronized (this.n) {
            for (akw var49 : this.n) {
               bhc.a.a(var49, var3, -1);
            }
         }

         this.finishTileEntities();
         if (db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().hasSignOptimizations()) {
            boolean var41 = net.badlion.clientcommon.util.h.cCx;
            net.badlion.clientcommon.util.h.cCx = true;
            db.jn.b(bk.b.SIGN);
            net.badlion.clientcommon.util.h.cCx = var41;
         }

         dt.x("set-tile-entities");
         dt.w("destroy-progress");
         this.s();

         for (anb var46 : this.getRenderedDamagedBlocks()) {
            cj var50 = (cj)var46.kB().ajl();
            akw var53 = this.k.s(var50);
            if (var53 instanceof aky) {
               aky var55 = (aky)var53;
               if (var55.h != null) {
                  var50 = var50.a(cq.e);
                  var53 = this.k.s(var50);
               } else if (var55.f != null) {
                  var50 = var50.a(cq.c);
                  var53 = this.k.s(var50);
               }
            }

            afh var56 = this.k.p(var50).c();
            if (var53 != null && (var56 instanceof afs || var56 instanceof agp || var56 instanceof ajl || var56 instanceof ajm)) {
               bhc.a.a(var53, var3, var46.aPp());
            }
         }

         this.t();
         this.h.o.h();
         this.h.A.b();
         dt.x("destroy-progress");
      }
   }

   public Collection<anb> getRenderedDamagedBlocks() {
      Collection var1 = this.x.values().stream().map(var0 -> new anb(new aQt(var0.b()), var0.c())).collect(Collectors.toList());
      return ana.aPn().s(var1);
   }

   public String f() {
      int var1 = this.o.f.length;
      int var2 = 0;

      for (bfr.a var4 : this.m) {
         bhq var5 = var4.a.b;
         if (var5 != bhq.a && !var5.a()) {
            var2++;
         }
      }

      return String.format("C: %d/%d %sD: %d, %s", var2, var1, this.h.G ? "(s) " : "", this.P, this.N.a());
   }

   public String g() {
      return "E: " + this.S + "/" + this.R + ", B: " + this.T + ", I: " + (this.R - this.T - this.S);
   }

   public void a(pk var1, double var2, bia var4, int var5, boolean var6) {
      if (this.h.t.c != this.P) {
         this.a();
      }

      var6 |= db.getInstance().fC().wr().aBP();
      this.k.B.a("camera");
      double var7 = var1.s - this.C;
      double var9 = var1.t - this.D;
      double var11 = var1.u - this.E;
      if (this.F != var1.ae || this.G != var1.af || this.H != var1.ag || var7 * var7 + var9 * var9 + var11 * var11 > 16.0) {
         this.C = var1.s;
         this.D = var1.t;
         this.E = var1.u;
         this.F = var1.ae;
         this.G = var1.af;
         this.H = var1.ag;
         this.o.a(var1.s, var1.u);
      }

      this.k.B.c("renderlistcamera");
      double var13 = var1.P + (var1.s - var1.P) * var2;
      double var15 = var1.Q + (var1.t - var1.Q) * var2;
      double var17 = var1.R + (var1.u - var1.R) * var2;
      this.O.a(var13, var15, var17);
      this.k.B.c("cull");
      if (this.V != null) {
         bic var19 = new bic(this.V);
         var19.a(this.X.a, this.X.b, this.X.c);
         var4 = var19;
      }

      this.h.A.c("culling");
      cj var37 = new cj(var13, var15 + var1.aS(), var17);
      bht var20 = this.o.a(var37);
      cj var21 = new cj(ns.c(var13 / 16.0) * 16, ns.c(var15 / 16.0) * 16, ns.c(var17 / 16.0) * 16);
      this.ac = this.ac || !this.l.isEmpty();
      this.I = var1.s;
      this.J = var1.t;
      this.K = var1.u;
      this.L = var1.z;
      this.M = var1.y;
      if (net.badlion.clientcommon.hooks.d.a(var1.s, var1.t, var1.u, var1.y, var1.z, this.ac, this.h.t.aB > 0)) {
         this.h.A.b();
      } else {
         this.ac = true;
         boolean var22 = this.V != null;
         if (!var22 && this.ac) {
            this.ac = false;
            this.m = Lists.newArrayList();
            LinkedList var23 = Lists.newLinkedList();
            boolean var24 = this.h.G;
            bht var25 = this.o.getRenderChunk(ns.c(var1.s), ns.c(Math.min(248.0, Math.max(0.0, var1.t))), ns.c(var1.u));
            if (var20 != null) {
               if (db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getFpsBoost().isTrue()) {
                  bfr.a var45 = new bfr.a(var20, (cq)null, 0, null);
                  if (var6 && this.k.p(var37).c().c()) {
                     var24 = false;
                  }

                  var20.a(var5);
                  var23.add(var45);
                  if (this.h.t.aB > 0 && var25 != null && !var25.equals(var20)) {
                     var25.a(var5);
                     var23.add(new bfr.a(var25, null, 0, null));
                  }
               } else {
                  boolean var44 = false;
                  bfr.a var48 = new bfr.a(var20, (cq)null, 0, null);
                  Set var50 = this.c(var37);
                  if (var50.size() == 1) {
                     Vector3f var52 = this.a(var1, var2);
                     cq var30 = cq.a(var52.x, var52.y, var52.z).d();
                     var50.remove(var30);
                  }

                  if (var50.isEmpty()) {
                     var44 = true;
                  }

                  if (var44 && !var6) {
                     this.m.add(var48);
                  } else {
                     if (var6 && this.k.p(var37).c().c()) {
                        var24 = false;
                     }

                     var20.a(var5);
                     var23.add(var48);
                     if (this.h.t.aB > 0 && var25 != null && !var25.equals(var20)) {
                        var25.a(var5);
                        var23.add(new bfr.a(var25, null, 0, null));
                     }
                  }
               }
            } else {
               int var26 = var37.o() > 0 ? 248 : 8;

               for (int var27 = -this.P; var27 <= this.P; var27++) {
                  for (int var28 = -this.P; var28 <= this.P; var28++) {
                     bht var29 = this.o.getRenderChunk((var27 << 4) + 8, var26, (var28 << 4) + 8);
                     if (var29 != null && var4.a(var29.c)) {
                        var29.a(var5);
                        var23.add(new bfr.a(var29, (cq)null, 0, null));
                     }
                  }
               }

               if (this.h.t.aB > 0 && var25 != null && !var4.a(var25.c)) {
                  var25.a(var5);
                  var23.add(new bfr.a(var25, null, 0, null));
               }
            }

            while (!var23.isEmpty()) {
               bfr.a var46 = (bfr.a)var23.poll();
               bht var49 = var46.a;
               cq var51 = var46.b;
               cj var53 = var49.j();
               this.m.add(var46);

               for (cq var33 : cq.n) {
                  bht var34 = this.a(var21, var49, var33);
                  if ((!var24 || !var46.c.contains(var33.d()))
                     && (!var24 || var51 == null || var49.g().a(var51.d(), var33))
                     && var34 != null
                     && var34.a(var5)
                     && var4.a(var34.c)
                     && Wrapper.getInstance().shouldRenderChunk(var34)) {
                     bfr.a var35 = new bfr.a(var34, var33, var46.d + 1, null);
                     var35.c.addAll(var46.c);
                     var35.c.add(var33);
                     var23.add(var35);
                  }
               }
            }
         }

         if (this.U) {
            this.a(var13, var15, var17);
            this.U = false;
         }

         if (agf.aAa()) {
            this.l.clear();

            for (bfr.a var41 : this.m) {
               bht var43 = var41.a;
               if (var43.l() || var43.b == null || var43.b == bhq.a) {
                  this.ac = true;
                  this.N.b(var43);
                  if (var43.b != null && var43.b != bhq.a) {
                     var43.a(false);
                  } else {
                     var43.a(true);
                  }
               }
            }

            this.N.e();
         } else {
            this.N.e();
            Set var38 = this.l;
            this.l = Sets.newLinkedHashSet();

            for (bfr.a var42 : this.m) {
               bht var47 = var42.a;
               if (var47.l() || !var38.isEmpty() && var38.contains(var47)) {
                  this.ac = true;
                  if (this.a(var21, var42.a)) {
                     this.h.A.a("build near");
                     this.N.b(var47);
                     var47.a(false);
                     this.h.A.b();
                  } else {
                     this.l.add(var47);
                  }
               }
            }

            this.l.addAll(var38);
            this.h.A.b();
         }
      }
   }

   private boolean a(cj var1, bht var2) {
      cj var3 = var2.j();
      return ns.a(var1.n() - var3.n()) > 16 ? false : (ns.a(var1.o() - var3.o()) > 16 ? false : ns.a(var1.p() - var3.p()) <= 16);
   }

   private Set<cq> c(cj var1) {
      bhw var2 = new bhw();
      cj var3 = new cj(var1.n() >> 4 << 4, var1.o() >> 4 << 4, var1.p() >> 4 << 4);
      amy var4 = this.k.f(var3);

      for (cj.a var6 : cj.b(var3, var3.a(15, 15, 15))) {
         if (var4.a(var6).c()) {
            var2.a(var6);
         }
      }

      return var2.b(var1);
   }

   private bht a(cj var1, bht var2, cq var3) {
      cj var4 = var2.a(var3);
      return ns.a(var1.n() - var4.n()) > this.P * 16
         ? null
         : (var4.o() >= 0 && var4.o() < 256 ? (ns.a(var1.p() - var4.p()) > this.P * 16 ? null : this.o.a(var4)) : null);
   }

   private void a(double var1, double var3, double var5) {
      this.V = new bib();
      ((bib)this.V).b();
      bqq var7 = new bqq(this.V.c);
      var7.transpose();
      bqq var8 = new bqq(this.V.b);
      var8.transpose();
      bqq var9 = new bqq();
      bqq.mul(var8, var7, var9);
      var9.invert();
      this.X.a = var1;
      this.X.b = var3;
      this.X.c = var5;
      this.W[0] = new Vector4f(-1.0F, -1.0F, -1.0F, 1.0F);
      this.W[1] = new Vector4f(1.0F, -1.0F, -1.0F, 1.0F);
      this.W[2] = new Vector4f(1.0F, 1.0F, -1.0F, 1.0F);
      this.W[3] = new Vector4f(-1.0F, 1.0F, -1.0F, 1.0F);
      this.W[4] = new Vector4f(-1.0F, -1.0F, 1.0F, 1.0F);
      this.W[5] = new Vector4f(1.0F, -1.0F, 1.0F, 1.0F);
      this.W[6] = new Vector4f(1.0F, 1.0F, 1.0F, 1.0F);
      this.W[7] = new Vector4f(-1.0F, 1.0F, 1.0F, 1.0F);

      for (int var10 = 0; var10 < 8; var10++) {
         bqq.transform(var9, this.W[var10], this.W[var10]);
         this.W[var10].x = this.W[var10].x / this.W[var10].w;
         this.W[var10].y = this.W[var10].y / this.W[var10].w;
         this.W[var10].z = this.W[var10].z / this.W[var10].w;
         this.W[var10].w = 1.0F;
      }
   }

   protected Vector3f a(pk var1, double var2) {
      float var4 = (float)(var1.B + (var1.z - var1.B) * var2);
      float var5 = (float)(var1.A + (var1.y - var1.A) * var2);
      if (ave.A().t.aB == 2) {
         var4 += 180.0F;
      }

      float var6 = ns.b(-var5 * (float) (Math.PI / 180.0) - (float) Math.PI);
      float var7 = ns.a(-var5 * (float) (Math.PI / 180.0) - (float) Math.PI);
      float var8 = -ns.b(-var4 * (float) (Math.PI / 180.0));
      float var9 = ns.a(-var4 * (float) (Math.PI / 180.0));
      return new Vector3f(var7 * var8, var9, var6 * var8);
   }

   public int a(adf var1, double var2, int var4, pk var5) {
      avc.a();
      if (var1 == adf.d) {
         this.h.A.a("translucent_sort");
         double var6 = var5.s - this.Z;
         double var8 = var5.t - this.aa;
         double var10 = var5.u - this.ab;
         if (var6 * var6 + var8 * var8 + var10 * var10 > 1.0) {
            this.Z = var5.s;
            this.aa = var5.t;
            this.ab = var5.u;
            int var12 = 0;
            List var13 = this.m;
            int var14 = 0;

            for (int var15 = var13.size(); var14 < var15; var14++) {
               bfr.a var16 = (bfr.a)var13.get(var14);
               if (var12 == 16) {
                  break;
               }

               if (var16.a.b.d(var1) && var12++ < 15) {
                  this.N.c(var16.a);
               }
            }
         }

         this.h.A.b();
      }

      this.h.A.a("filterempty");
      int var17 = 0;
      boolean var7 = var1 == adf.d;
      int var18 = var7 ? this.m.size() - 1 : 0;
      int var9 = var7 ? -1 : this.m.size();
      int var19 = var7 ? -1 : 1;

      for (int var11 = var18; var11 != var9; var11 += var19) {
         bht var20 = this.m.get(var11).a;
         if (!var20.g().b(var1)) {
            var17++;
            this.O.a(var20, var1);
         }
      }

      if (Wrapper.getInstance().getActiveModProfile().getBetterframesConfig().getNoFog().booleanValue() && this.h.o.fogNormal) {
         bfl.n();
      }

      this.h.A.c("render_" + var1);
      this.a(var1);
      this.h.A.b();
      return var17;
   }

   private void a(adf var1) {
      this.h.o.i();
      if (bqs.f()) {
         GL11.glEnableClientState(32884);
         bqs.l(bqs.q);
         GL11.glEnableClientState(32888);
         bqs.l(bqs.r);
         GL11.glEnableClientState(32888);
         bqs.l(bqs.q);
         GL11.glEnableClientState(32886);
      }

      this.O.a(var1);
      if (bqs.f()) {
         for (bmv var3 : bms.a.h()) {
            bmv.b var4 = var3.b();
            int var5 = var3.d();
            switch (var4) {
               case a:
                  GL11.glDisableClientState(32884);
                  break;
               case d:
                  bqs.l(bqs.q + var5);
                  GL11.glDisableClientState(32888);
                  bqs.l(bqs.q);
                  break;
               case c:
                  GL11.glDisableClientState(32886);
                  bfl.G();
            }
         }
      }

      this.h.o.h();
   }

   private void a(Iterator<kw> var1) {
      while (var1.hasNext()) {
         kw var2 = (kw)var1.next();
         int var3 = var2.d();
         if (this.w - var3 > 400) {
            var1.remove();
         }
      }
   }

   public void j() {
      this.w++;
      if (this.w % 20 == 0) {
         this.a(this.x.values().iterator());
      }
   }

   private void r() {
      bfl.n();
      bfl.c();
      if (!this.h.f.t.d()) {
         bfl.l();
      }

      bfl.a(770, 771, 1, 0);
      avc.a();
      bfl.a(false);
      this.i.a(f);
      bfx var1 = bfx.a();
      bfd var2 = var1.c();

      for (int var3 = 0; var3 < 6; var3++) {
         bfl.E();
         if (var3 == 1) {
            bfl.b(90.0F, 1.0F, 0.0F, 0.0F);
         }

         if (var3 == 2) {
            bfl.b(-90.0F, 1.0F, 0.0F, 0.0F);
         }

         if (var3 == 3) {
            bfl.b(180.0F, 1.0F, 0.0F, 0.0F);
         }

         if (var3 == 4) {
            bfl.b(90.0F, 0.0F, 0.0F, 1.0F);
         }

         if (var3 == 5) {
            bfl.b(-90.0F, 0.0F, 0.0F, 1.0F);
         }

         var2.a(7, bms.i);
         var2.b(-100.0, -100.0, -100.0).a(0.0, 0.0).b(40, 40, 40, 255).d();
         var2.b(-100.0, -100.0, 100.0).a(0.0, 16.0).b(40, 40, 40, 255).d();
         var2.b(100.0, -100.0, 100.0).a(16.0, 16.0).b(40, 40, 40, 255).d();
         var2.b(100.0, -100.0, -100.0).a(16.0, 0.0).b(40, 40, 40, 255).d();
         var1.b();
         bfl.F();
      }

      bfl.a(true);
      bfl.w();
      bfl.d();
   }

   public void a(float var1, int var2) {
      if (Wrapper.getInstance().getActiveModProfile().getPackTweaks().arr()) {
         aQl var3 = new aQl(d);
         aQl var4 = new aQl(c);
         if (db.jz.a(this.k.getBadlionWorld(), var3, var4, var1)) {
            return;
         }
      }

      if (this.h.f.t.q() == 1) {
         this.r();
      } else if (this.h.f.t.d()) {
         abS var26 = db.getInstance().getWrapper().getActiveModProfile().getTimeChanger();
         if (var26.isEnabled()) {
            if (var26.ash() == abS.a.NETHER) {
               return;
            }

            if (var26.ash() == abS.a.END) {
               this.r();
               return;
            }
         }

         bfl.x();
         aui var27 = this.k.a(this.h.ac(), var1);
         float var5 = (float)var27.a;
         float var6 = (float)var27.b;
         float var7 = (float)var27.c;
         if (var2 != 2) {
            float var8 = (var5 * 30.0F + var6 * 59.0F + var7 * 11.0F) / 100.0F;
            float var9 = (var5 * 30.0F + var6 * 70.0F) / 100.0F;
            float var10 = (var5 * 30.0F + var7 * 70.0F) / 100.0F;
            var5 = var8;
            var6 = var9;
            var7 = var10;
         }

         bfl.c(var5, var6, var7);
         bfx var28 = bfx.a();
         bfd var29 = var28.c();
         bfl.a(false);
         bfl.m();
         bfl.c(var5, var6, var7);
         if (this.Y) {
            this.u.a();
            GL11.glEnableClientState(32884);
            GL11.glVertexPointer(3, 5126, 12, 0L);
            this.u.a(7);
            this.u.b();
            GL11.glDisableClientState(32884);
         } else {
            bfl.o(this.q);
         }

         bfl.n();
         bfl.c();
         bfl.l();
         bfl.a(770, 771, 1, 0);
         avc.a();
         float[] var30 = this.k.t.a(this.k.c(var1), var1);
         if (var30 != null) {
            bfl.x();
            bfl.j(7425);
            bfl.E();
            bfl.b(90.0F, 1.0F, 0.0F, 0.0F);
            bfl.b(ns.a(this.k.d(var1)) < 0.0F ? 180.0F : 0.0F, 0.0F, 0.0F, 1.0F);
            bfl.b(90.0F, 0.0F, 0.0F, 1.0F);
            float var11 = var30[0];
            float var12 = var30[1];
            float var13 = var30[2];
            if (var2 != 2) {
               float var14 = (var11 * 30.0F + var12 * 59.0F + var13 * 11.0F) / 100.0F;
               float var15 = (var11 * 30.0F + var12 * 70.0F) / 100.0F;
               float var16 = (var11 * 30.0F + var13 * 70.0F) / 100.0F;
               var11 = var14;
               var12 = var15;
               var13 = var16;
            }

            var29.a(6, bms.f);
            var29.b(0.0, 100.0, 0.0).a(var11, var12, var13, var30[3]).d();
            byte var35 = 16;

            for (int var37 = 0; var37 <= 16; var37++) {
               float var39 = var37 * (float) Math.PI * 2.0F / 16.0F;
               float var17 = ns.a(var39);
               float var18 = ns.b(var39);
               var29.b((double)(var17 * 120.0F), (double)(var18 * 120.0F), (double)(-var18 * 40.0F * var30[3])).a(var30[0], var30[1], var30[2], 0.0F).d();
            }

            var28.b();
            bfl.F();
            bfl.j(7424);
         }

         bfl.w();
         bfl.a(770, 1, 1, 0);
         bfl.E();
         float var31 = 1.0F - this.k.j(var1);
         bfl.c(1.0F, 1.0F, 1.0F, var31);
         bfl.b(-90.0F, 0.0F, 1.0F, 0.0F);
         bfl.b(this.k.c(var1) * 360.0F, 1.0F, 0.0F, 0.0F);
         float var32 = 30.0F;
         this.i.a(d);
         var29.a(7, bms.g);
         var29.b((double)(-var32), 100.0, (double)(-var32)).a(0.0, 0.0).d();
         var29.b((double)var32, 100.0, (double)(-var32)).a(1.0, 0.0).d();
         var29.b((double)var32, 100.0, (double)var32).a(1.0, 1.0).d();
         var29.b((double)(-var32), 100.0, (double)var32).a(0.0, 1.0).d();
         var28.b();
         var32 = 20.0F;
         this.i.a(c);
         int var34 = this.k.x();
         int var36 = var34 % 4;
         int var38 = var34 / 4 % 2;
         float var40 = (var36 + 0) / 4.0F;
         float var41 = (var38 + 0) / 2.0F;
         float var42 = (var36 + 1) / 4.0F;
         float var19 = (var38 + 1) / 2.0F;
         var29.a(7, bms.g);
         var29.b((double)(-var32), -100.0, (double)var32).a((double)var42, (double)var19).d();
         var29.b((double)var32, -100.0, (double)var32).a((double)var40, (double)var19).d();
         var29.b((double)var32, -100.0, (double)(-var32)).a((double)var40, (double)var41).d();
         var29.b((double)(-var32), -100.0, (double)(-var32)).a((double)var42, (double)var41).d();
         var28.b();
         bfl.x();
         float var20 = this.k.g(var1) * var31;
         if (var20 > 0.0F) {
            bfl.c(var20, var20, var20, var20);
            if (this.Y) {
               this.t.a();
               GL11.glEnableClientState(32884);
               GL11.glVertexPointer(3, 5126, 12, 0L);
               this.t.a(7);
               this.t.b();
               GL11.glDisableClientState(32884);
            } else {
               bfl.o(this.p);
            }
         }

         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
         bfl.k();
         bfl.d();
         bfl.m();
         bfl.F();
         bfl.x();
         bfl.c(0.0F, 0.0F, 0.0F);
         double var21 = this.h.h.e(var1).b - this.k.X();
         if (var21 < 0.0) {
            bfl.E();
            bfl.b(0.0F, 12.0F, 0.0F);
            if (this.Y) {
               this.v.a();
               GL11.glEnableClientState(32884);
               GL11.glVertexPointer(3, 5126, 12, 0L);
               this.v.a(7);
               this.v.b();
               GL11.glDisableClientState(32884);
            } else {
               bfl.o(this.r);
            }

            bfl.F();
            float var23 = 1.0F;
            float var24 = -((float)(var21 + 65.0));
            float var25 = -1.0F;
            var29.a(7, bms.f);
            var29.b(-1.0, (double)var24, 1.0).b(0, 0, 0, 255).d();
            var29.b(1.0, (double)var24, 1.0).b(0, 0, 0, 255).d();
            var29.b(1.0, -1.0, 1.0).b(0, 0, 0, 255).d();
            var29.b(-1.0, -1.0, 1.0).b(0, 0, 0, 255).d();
            var29.b(-1.0, -1.0, -1.0).b(0, 0, 0, 255).d();
            var29.b(1.0, -1.0, -1.0).b(0, 0, 0, 255).d();
            var29.b(1.0, (double)var24, -1.0).b(0, 0, 0, 255).d();
            var29.b(-1.0, (double)var24, -1.0).b(0, 0, 0, 255).d();
            var29.b(1.0, -1.0, -1.0).b(0, 0, 0, 255).d();
            var29.b(1.0, -1.0, 1.0).b(0, 0, 0, 255).d();
            var29.b(1.0, (double)var24, 1.0).b(0, 0, 0, 255).d();
            var29.b(1.0, (double)var24, -1.0).b(0, 0, 0, 255).d();
            var29.b(-1.0, (double)var24, -1.0).b(0, 0, 0, 255).d();
            var29.b(-1.0, (double)var24, 1.0).b(0, 0, 0, 255).d();
            var29.b(-1.0, -1.0, 1.0).b(0, 0, 0, 255).d();
            var29.b(-1.0, -1.0, -1.0).b(0, 0, 0, 255).d();
            var29.b(-1.0, -1.0, -1.0).b(0, 0, 0, 255).d();
            var29.b(-1.0, -1.0, 1.0).b(0, 0, 0, 255).d();
            var29.b(1.0, -1.0, 1.0).b(0, 0, 0, 255).d();
            var29.b(1.0, -1.0, -1.0).b(0, 0, 0, 255).d();
            var28.b();
         }

         if (this.k.t.g()) {
            bfl.c(var5 * 0.2F + 0.04F, var6 * 0.2F + 0.04F, var7 * 0.6F + 0.1F);
         } else {
            bfl.c(var5, var6, var7);
         }

         bfl.E();
         bfl.b(0.0F, -((float)(var21 - 16.0)), 0.0F);
         bfl.o(this.r);
         bfl.F();
         bfl.w();
         bfl.a(true);
      }
   }

   public void b(float var1, int var2) {
      abS var3 = db.getInstance().getWrapper().getActiveModProfile().getTimeChanger();
      if (this.h.f.t.d() && (!var3.isEnabled() || var3.ash() == abS.a.REGULAR)) {
         bfx var4 = bfx.a();
         bfd var5 = var4.c();
         bfl.p();
         bfl.l();
         bfl.a(770, 771, 1, 0);
         aui var6 = this.k.e(var1);
         float var7 = (float)(this.h.ac().Q + (this.h.ac().t - this.h.ac().Q) * var1);
         float var8 = (float)var6.a;
         float var9 = (float)var6.b;
         float var10 = (float)var6.c;
         float var11 = this.k.t.f() - var7 + 0.33F;
         if (var2 != 2) {
            float var12 = (var8 * 30.0F + var9 * 59.0F + var10 * 11.0F) / 100.0F;
            float var13 = (var8 * 30.0F + var9 * 70.0F) / 100.0F;
            float var14 = (var8 * 30.0F + var10 * 70.0F) / 100.0F;
            var8 = var12;
            var9 = var13;
            var10 = var14;
         }

         double var23 = this.w + var1;
         double var24 = this.h.ac().p + (this.h.ac().s - this.h.ac().p) * var1 + var23 * 0.03F;
         double var16 = this.h.ac().r + (this.h.ac().u - this.h.ac().r) * var1 + 3.96;
         byte var18 = 12;
         float var19 = var18 * 256.0F;
         int var20 = ns.c(var24 / var19);
         int var21 = ns.c(var16 / var19);
         var24 -= var20 * var19;
         var16 -= var21 * var19;
         this.i.a(e);
         if (this.h.t.e() == 2) {
            for (int var22 = 0; var22 < 2; var22++) {
               if (var22 == 0) {
                  bfl.a(false, false, false, false);
               } else {
                  switch (var2) {
                     case 0:
                        bfl.a(false, true, true, true);
                        break;
                     case 1:
                        bfl.a(true, false, false, true);
                        break;
                     case 2:
                        bfl.a(true, true, true, true);
                  }
               }

               cI.a(var5, (float)var24, var11, (float)var16, var8, var9, var10, true, var18);
            }
         } else {
            cI.a(var5, (float)var24, var11, (float)var16, var8, var9, var10, false, var18);
         }

         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
         bfl.k();
         bfl.o();
      }
   }

   public boolean a(double var1, double var3, double var5, float var7) {
      return false;
   }

   public void a(long var1) {
      this.ac = this.ac | this.N.a(var1);
      if (!this.l.isEmpty()) {
         Iterator var3 = this.l.iterator();

         while (var3.hasNext()) {
            bht var4 = (bht)var3.next();
            if (!this.N.a(var4)) {
               break;
            }

            var4.a(false);
            var3.remove();
            long var5 = var1 - System.nanoTime();
            if (var5 < 0L) {
               break;
            }
         }
      }
   }

   public void a(pk var1, float var2) {
      bfx var3 = bfx.a();
      bfd var4 = var3.c();
      ams var5 = this.k.af();
      double var6 = this.h.t.c * 16;
      if (var1.s >= var5.d() - var6 || var1.s <= var5.b() + var6 || var1.u >= var5.e() - var6 || var1.u <= var5.c() + var6) {
         double var8 = 1.0 - var5.a(var1) / var6;
         var8 = Math.pow(var8, 4.0);
         double var10 = var1.P + (var1.s - var1.P) * var2;
         double var12 = var1.Q + (var1.t - var1.Q) * var2;
         double var14 = var1.R + (var1.u - var1.R) * var2;
         bfl.l();
         bfl.a(770, 1, 1, 0);
         this.i.a(g);
         bfl.a(false);
         bfl.E();
         int var16 = var5.a().a();
         float var17 = (var16 >> 16 & 0xFF) / 255.0F;
         float var18 = (var16 >> 8 & 0xFF) / 255.0F;
         float var19 = (var16 & 0xFF) / 255.0F;
         bfl.c(var17, var18, var19, (float)var8);
         bfl.a(-3.0F, -3.0F);
         bfl.q();
         bfl.a(516, 0.1F);
         bfl.d();
         bfl.p();
         float var20 = (float)(ave.J() % 3000L) / 3000.0F;
         float var21 = 0.0F;
         float var22 = 0.0F;
         float var23 = 128.0F;
         var4.a(7, bms.g);
         var4.c(-var10, -var12, -var14);
         double var24 = Math.max((double)ns.c(var14 - var6), var5.c());
         double var26 = Math.min((double)ns.f(var14 + var6), var5.e());
         if (var10 > var5.d() - var6) {
            float var28 = 0.0F;

            for (double var29 = var24; var29 < var26; var28 += 0.5F) {
               double var31 = Math.min(1.0, var26 - var29);
               float var33 = (float)var31 * 0.5F;
               var4.b(var5.d(), 256.0, var29).a((double)(var20 + var28), (double)(var20 + 0.0F)).d();
               var4.b(var5.d(), 256.0, var29 + var31).a((double)(var20 + var33 + var28), (double)(var20 + 0.0F)).d();
               var4.b(var5.d(), 0.0, var29 + var31).a((double)(var20 + var33 + var28), (double)(var20 + 128.0F)).d();
               var4.b(var5.d(), 0.0, var29).a((double)(var20 + var28), (double)(var20 + 128.0F)).d();
               var29++;
            }
         }

         if (var10 < var5.b() + var6) {
            float var37 = 0.0F;

            for (double var40 = var24; var40 < var26; var37 += 0.5F) {
               double var43 = Math.min(1.0, var26 - var40);
               float var46 = (float)var43 * 0.5F;
               var4.b(var5.b(), 256.0, var40).a((double)(var20 + var37), (double)(var20 + 0.0F)).d();
               var4.b(var5.b(), 256.0, var40 + var43).a((double)(var20 + var46 + var37), (double)(var20 + 0.0F)).d();
               var4.b(var5.b(), 0.0, var40 + var43).a((double)(var20 + var46 + var37), (double)(var20 + 128.0F)).d();
               var4.b(var5.b(), 0.0, var40).a((double)(var20 + var37), (double)(var20 + 128.0F)).d();
               var40++;
            }
         }

         var24 = Math.max((double)ns.c(var10 - var6), var5.b());
         var26 = Math.min((double)ns.f(var10 + var6), var5.d());
         if (var14 > var5.e() - var6) {
            float var38 = 0.0F;

            for (double var41 = var24; var41 < var26; var38 += 0.5F) {
               double var44 = Math.min(1.0, var26 - var41);
               float var47 = (float)var44 * 0.5F;
               var4.b(var41, 256.0, var5.e()).a((double)(var20 + var38), (double)(var20 + 0.0F)).d();
               var4.b(var41 + var44, 256.0, var5.e()).a((double)(var20 + var47 + var38), (double)(var20 + 0.0F)).d();
               var4.b(var41 + var44, 0.0, var5.e()).a((double)(var20 + var47 + var38), (double)(var20 + 128.0F)).d();
               var4.b(var41, 0.0, var5.e()).a((double)(var20 + var38), (double)(var20 + 128.0F)).d();
               var41++;
            }
         }

         if (var14 < var5.c() + var6) {
            float var39 = 0.0F;

            for (double var42 = var24; var42 < var26; var39 += 0.5F) {
               double var45 = Math.min(1.0, var26 - var42);
               float var48 = (float)var45 * 0.5F;
               var4.b(var42, 256.0, var5.c()).a((double)(var20 + var39), (double)(var20 + 0.0F)).d();
               var4.b(var42 + var45, 256.0, var5.c()).a((double)(var20 + var48 + var39), (double)(var20 + 0.0F)).d();
               var4.b(var42 + var45, 0.0, var5.c()).a((double)(var20 + var48 + var39), (double)(var20 + 128.0F)).d();
               var4.b(var42, 0.0, var5.c()).a((double)(var20 + var39), (double)(var20 + 128.0F)).d();
               var42++;
            }
         }

         var3.b();
         var4.c(0.0, 0.0, 0.0);
         bfl.o();
         bfl.c();
         bfl.a(0.0F, 0.0F);
         bfl.r();
         bfl.d();
         bfl.k();
         bfl.F();
         bfl.a(true);
      }
   }

   private void s() {
      bfl.a(774, 768, 1, 0);
      bfl.l();
      bfl.c(1.0F, 1.0F, 1.0F, 0.5F);
      bfl.a(-3.0F, -3.0F);
      bfl.q();
      bfl.a(516, 0.1F);
      bfl.d();
      bfl.E();
   }

   private void t() {
      bfl.c();
      bfl.a(0.0F, 0.0F);
      bfl.r();
      bfl.d();
      bfl.a(true);
      bfl.F();
   }

   public void a(bfx var1, bfd var2, pk var3, float var4) {
      double var5 = var3.P + (var3.s - var3.P) * var4;
      double var7 = var3.Q + (var3.t - var3.Q) * var4;
      double var9 = var3.R + (var3.u - var3.R) * var4;
      Collection var11 = this.getRenderedDamagedBlocks();
      if (!var11.isEmpty()) {
         this.i.a(bmh.g);
         this.s();
         var2.a(7, bms.a);
         var2.c(-var5, -var7, -var9);
         var2.c();
         Iterator var12 = var11.iterator();

         while (var12.hasNext()) {
            anb var13 = (anb)var12.next();
            cj var14 = (cj)var13.kB().ajl();
            double var15 = var14.n() - var5;
            double var17 = var14.o() - var7;
            double var19 = var14.p() - var9;
            afh var21 = this.k.p(var14).c();
            if (!(var21 instanceof afs) && !(var21 instanceof agp) && !(var21 instanceof ajl) && !(var21 instanceof ajm)) {
               if (var15 * var15 + var17 * var17 + var19 * var19 > 1024.0) {
                  var12.remove();
               } else {
                  alz var22 = this.k.p(var14);
                  if (var22.c().t() != arm.a) {
                     int var23 = var13.aPp();
                     bmi var24 = this.z[var23];
                     bgd var25 = this.h.ae();
                     var25.a(var22, var14, var24, this.k);
                  }
               }
            }
         }

         var1.b();
         var2.c(0.0, 0.0, 0.0);
         this.t();
      }
   }

   public void a(wn var1, auh var2, int var3, float var4) {
      if (!BlockOverlay.drawSelectionBox(var2, var3) && var3 == 0 && var2.a == AuhNames.rb()) {
         bfl.l();
         bfl.a(770, 771, 1, 0);
         bfl.c(0.0F, 0.0F, 0.0F, 0.4F);
         GL11.glLineWidth(2.0F);
         bfl.x();
         bfl.a(false);
         float var5 = 0.002F;
         cj var6 = var2.a();
         afh var7 = this.k.p(var6).c();
         if (var7.t() != arm.a && this.k.af().a(var6)) {
            var7.a((adq)this.k, var6);
            double var8 = var1.P + (var1.s - var1.P) * var4;
            double var10 = var1.Q + (var1.t - var1.Q) * var4;
            double var12 = var1.R + (var1.u - var1.R) * var4;
            a(var7.b((adm)this.k, var6).b(0.002F, 0.002F, 0.002F).c(-var8, -var10, -var12));
         }

         bfl.a(true);
         bfl.w();
         bfl.k();
      }
   }

   public static void a(aug var0) {
      bfx var1 = bfx.a();
      bfd var2 = var1.c();
      var2.a(3, bms.e);
      var2.b(var0.a, var0.b, var0.c).d();
      var2.b(var0.d, var0.b, var0.c).d();
      var2.b(var0.d, var0.b, var0.f).d();
      var2.b(var0.a, var0.b, var0.f).d();
      var2.b(var0.a, var0.b, var0.c).d();
      var1.b();
      var2.a(3, bms.e);
      var2.b(var0.a, var0.e, var0.c).d();
      var2.b(var0.d, var0.e, var0.c).d();
      var2.b(var0.d, var0.e, var0.f).d();
      var2.b(var0.a, var0.e, var0.f).d();
      var2.b(var0.a, var0.e, var0.c).d();
      var1.b();
      var2.a(1, bms.e);
      var2.b(var0.a, var0.b, var0.c).d();
      var2.b(var0.a, var0.e, var0.c).d();
      var2.b(var0.d, var0.b, var0.c).d();
      var2.b(var0.d, var0.e, var0.c).d();
      var2.b(var0.d, var0.b, var0.f).d();
      var2.b(var0.d, var0.e, var0.f).d();
      var2.b(var0.a, var0.b, var0.f).d();
      var2.b(var0.a, var0.e, var0.f).d();
      var1.b();
   }

   public static void a(aug var0, int var1, int var2, int var3, int var4) {
      bfx var5 = bfx.a();
      bfd var6 = var5.c();
      var6.a(3, bms.f);
      var6.b(var0.a, var0.b, var0.c).b(var1, var2, var3, var4).d();
      var6.b(var0.d, var0.b, var0.c).b(var1, var2, var3, var4).d();
      var6.b(var0.d, var0.b, var0.f).b(var1, var2, var3, var4).d();
      var6.b(var0.a, var0.b, var0.f).b(var1, var2, var3, var4).d();
      var6.b(var0.a, var0.b, var0.c).b(var1, var2, var3, var4).d();
      var5.b();
      var6.a(3, bms.f);
      var6.b(var0.a, var0.e, var0.c).b(var1, var2, var3, var4).d();
      var6.b(var0.d, var0.e, var0.c).b(var1, var2, var3, var4).d();
      var6.b(var0.d, var0.e, var0.f).b(var1, var2, var3, var4).d();
      var6.b(var0.a, var0.e, var0.f).b(var1, var2, var3, var4).d();
      var6.b(var0.a, var0.e, var0.c).b(var1, var2, var3, var4).d();
      var5.b();
      var6.a(1, bms.f);
      var6.b(var0.a, var0.b, var0.c).b(var1, var2, var3, var4).d();
      var6.b(var0.a, var0.e, var0.c).b(var1, var2, var3, var4).d();
      var6.b(var0.d, var0.b, var0.c).b(var1, var2, var3, var4).d();
      var6.b(var0.d, var0.e, var0.c).b(var1, var2, var3, var4).d();
      var6.b(var0.d, var0.b, var0.f).b(var1, var2, var3, var4).d();
      var6.b(var0.d, var0.e, var0.f).b(var1, var2, var3, var4).d();
      var6.b(var0.a, var0.b, var0.f).b(var1, var2, var3, var4).d();
      var6.b(var0.a, var0.e, var0.f).b(var1, var2, var3, var4).d();
      var5.b();
   }

   private void b(int var1, int var2, int var3, int var4, int var5, int var6) {
      this.o.a(var1, var2, var3, var4, var5, var6);
   }

   public void a(cj var1) {
      int var2 = var1.n();
      int var3 = var1.o();
      int var4 = var1.p();
      this.b(var2 - 1, var3 - 1, var4 - 1, var2 + 1, var3 + 1, var4 + 1);
   }

   public void b(cj var1) {
      int var2 = var1.n();
      int var3 = var1.o();
      int var4 = var1.p();
      this.b(var2 - 1, var3 - 1, var4 - 1, var2 + 1, var3 + 1, var4 + 1);
   }

   public void a(int var1, int var2, int var3, int var4, int var5, int var6) {
      this.b(var1 - 1, var2 - 1, var3 - 1, var4 + 1, var5 + 1, var6 + 1);
   }

   public void a(String var1, cj var2) {
      bpj var3 = this.y.get(var2);
      if (var3 != null) {
         this.h.W().b(var3);
         this.y.remove(var2);
      }

      if (var1 != null) {
         aak var4 = aak.b(var1);
         if (var4 != null) {
            this.h.q.a(var4.g());
         }

         bpf var5 = bpf.a(new jy(var1), var2.n(), var2.o(), var2.p());
         this.y.put(var2, var5);
         this.h.W().a(var5);
      }
   }

   public void a(String var1, double var2, double var4, double var6, float var8, float var9) {
   }

   public void a(wn var1, String var2, double var3, double var5, double var7, float var9, float var10) {
   }

   public void a(int var1, boolean var2, double var3, double var5, double var7, double var9, double var11, double var13, int... var15) {
      try {
         this.b(var1, var2, var3, var5, var7, var9, var11, var13, var15);
      } catch (Throwable var19) {
         b var17 = McNames.profStart(var19, "Exception while adding particle");
         var17.a("Particle being added").a("ID", var1);
         if (var15 != null) {
            var17.a("Particle being added").a("Parameters", var15);
         }

         var17.a("Particle being added").a("Position", new bfr$1(this, var3, var5, var7));
         throw new e(var17);
      }
   }

   private void a(cy var1, double var2, double var4, double var6, double var8, double var10, double var12, int... var14) {
      this.a(var1.c(), var1.e(), var2, var4, var6, var8, var10, var12, var14);
   }

   private beb b(int var1, boolean var2, double var3, double var5, double var7, double var9, double var11, double var13, int... var15) {
      if (this.h != null && this.h.ac() != null && this.h.j != null) {
         int var16 = this.h.t.aM;
         if (var16 == 1 && this.k.s.nextInt(3) == 0) {
            var16 = 2;
         }

         double var17 = this.h.ac().s - var3;
         double var19 = this.h.ac().t - var5;
         double var21 = this.h.ac().u - var7;
         if (var2) {
            return this.h.j.a(var1, var3, var5, var7, var9, var11, var13, var15);
         } else {
            double var23 = 16.0;
            return var17 * var17 + var19 * var19 + var21 * var21 > 256.0
               ? null
               : (var16 > 1 ? null : this.h.j.a(var1, var3, var5, var7, var9, var11, var13, var15));
         }
      } else {
         return null;
      }
   }

   public void a(pk var1) {
   }

   public void b(pk var1) {
      db.getInstance().getWrapper().getActiveModProfile().getOofMod().axv().p(var1.getBadlionEntity());
   }

   public void k() {
   }

   public void a(int var1, cj var2, int var3) {
      switch (var1) {
         case 1013:
         case 1018:
            if (this.h.ac() != null) {
               double var4 = var2.n() - this.h.ac().s;
               double var6 = var2.o() - this.h.ac().t;
               double var8 = var2.p() - this.h.ac().u;
               double var10 = Math.sqrt(var4 * var4 + var6 * var6 + var8 * var8);
               double var12 = this.h.ac().s;
               double var14 = this.h.ac().t;
               double var16 = this.h.ac().u;
               if (var10 > 0.0) {
                  var12 += var4 / var10 * 2.0;
                  var14 += var6 / var10 * 2.0;
                  var16 += var8 / var10 * 2.0;
               }

               if (var1 == 1013) {
                  this.k.a(var12, var14, var16, "mob.wither.spawn", 1.0F, 1.0F, false);
               } else {
                  this.k.a(var12, var14, var16, "mob.enderdragon.end", 5.0F, 1.0F, false);
               }
            }
      }
   }

   public void a(wn var1, int var2, cj var3, int var4) {
      Random var5 = this.k.s;
      switch (var2) {
         case 1000:
            this.k.a(var3, "random.click", 1.0F, 1.0F, false);
            break;
         case 1001:
            this.k.a(var3, "random.click", 1.0F, 1.2F, false);
            break;
         case 1002:
            this.k.a(var3, "random.bow", 1.0F, 1.2F, false);
            break;
         case 1003:
            this.k.a(var3, "random.door_open", 1.0F, this.k.s.nextFloat() * 0.1F + 0.9F, false);
            break;
         case 1004:
            this.k.a(var3, "random.fizz", 0.5F, 2.6F + (var5.nextFloat() - var5.nextFloat()) * 0.8F, false);
            break;
         case 1005:
            if (zw.b(var4) instanceof aak) {
               this.k.a(var3, "records." + ((aak)zw.b(var4)).a);
            } else {
               this.k.a(var3, (String)null);
            }
            break;
         case 1006:
            this.k.a(var3, "random.door_close", 1.0F, this.k.s.nextFloat() * 0.1F + 0.9F, false);
            break;
         case 1007:
            this.k.a(var3, "mob.ghast.charge", 10.0F, (var5.nextFloat() - var5.nextFloat()) * 0.2F + 1.0F, false);
            break;
         case 1008:
            this.k.a(var3, "mob.ghast.fireball", 10.0F, (var5.nextFloat() - var5.nextFloat()) * 0.2F + 1.0F, false);
            break;
         case 1009:
            this.k.a(var3, "mob.ghast.fireball", 2.0F, (var5.nextFloat() - var5.nextFloat()) * 0.2F + 1.0F, false);
            break;
         case 1010:
            this.k.a(var3, "mob.zombie.wood", 2.0F, (var5.nextFloat() - var5.nextFloat()) * 0.2F + 1.0F, false);
            break;
         case 1011:
            this.k.a(var3, "mob.zombie.metal", 2.0F, (var5.nextFloat() - var5.nextFloat()) * 0.2F + 1.0F, false);
            break;
         case 1012:
            this.k.a(var3, "mob.zombie.woodbreak", 2.0F, (var5.nextFloat() - var5.nextFloat()) * 0.2F + 1.0F, false);
            break;
         case 1014:
            this.k.a(var3, "mob.wither.shoot", 2.0F, (var5.nextFloat() - var5.nextFloat()) * 0.2F + 1.0F, false);
            break;
         case 1015:
            this.k.a(var3, "mob.bat.takeoff", 0.05F, (var5.nextFloat() - var5.nextFloat()) * 0.2F + 1.0F, false);
            break;
         case 1016:
            this.k.a(var3, "mob.zombie.infect", 2.0F, (var5.nextFloat() - var5.nextFloat()) * 0.2F + 1.0F, false);
            break;
         case 1017:
            this.k.a(var3, "mob.zombie.unfect", 2.0F, (var5.nextFloat() - var5.nextFloat()) * 0.2F + 1.0F, false);
            break;
         case 1020:
            this.k.a(var3, "random.anvil_break", 1.0F, this.k.s.nextFloat() * 0.1F + 0.9F, false);
            break;
         case 1021:
            this.k.a(var3, "random.anvil_use", 1.0F, this.k.s.nextFloat() * 0.1F + 0.9F, false);
            break;
         case 1022:
            this.k.a(var3, "random.anvil_land", 0.3F, this.k.s.nextFloat() * 0.1F + 0.9F, false);
            break;
         case 2000:
            int var6 = var4 % 3 - 1;
            int var7 = var4 / 3 % 3 - 1;
            double var8 = var3.n() + var6 * 0.6 + 0.5;
            double var10 = var3.o() + 0.5;
            double var12 = var3.p() + var7 * 0.6 + 0.5;

            for (int var39 = 0; var39 < 10; var39++) {
               double var40 = var5.nextDouble() * 0.2 + 0.01;
               double var41 = var8 + var6 * 0.01 + (var5.nextDouble() - 0.5) * var7 * 0.5;
               double var42 = var10 + (var5.nextDouble() - 0.5) * 0.5;
               double var44 = var12 + var7 * 0.01 + (var5.nextDouble() - 0.5) * var6 * 0.5;
               double var45 = var6 * var40 + var5.nextGaussian() * 0.01;
               double var46 = -0.03 + var5.nextGaussian() * 0.01;
               double var48 = var7 * var40 + var5.nextGaussian() * 0.01;
               this.a(cy.l, var41, var42, var44, var45, var46, var48);
            }

            return;
         case 2001:
            afh var14 = afh.c(var4 & 4095);
            if (var14.t() != arm.a) {
               this.h.W().a(new bpf(new jy(var14.H.a()), (var14.H.d() + 1.0F) / 2.0F, var14.H.e() * 0.8F, var3.n() + 0.5F, var3.o() + 0.5F, var3.p() + 0.5F));
            }

            this.h.j.a(var3, var14.a(var4 >> 12 & 0xFF));
            break;
         case 2002:
            double var15 = var3.n();
            double var17 = var3.o();
            double var19 = var3.p();

            for (int var21 = 0; var21 < 8; var21++) {
               this.a(cy.K, var15, var17, var19, var5.nextGaussian() * 0.15, var5.nextDouble() * 0.2, var5.nextGaussian() * 0.15, zw.b(zy.bz), var4);
            }

            int var43 = zy.bz.g(var4);
            float var22 = (var43 >> 16 & 0xFF) / 255.0F;
            float var23 = (var43 >> 8 & 0xFF) / 255.0F;
            float var24 = (var43 >> 0 & 0xFF) / 255.0F;
            cy var25 = cy.n;
            if (zy.bz.h(var4)) {
               var25 = cy.o;
            }

            for (int var47 = 0; var47 < 100; var47++) {
               double var27 = var5.nextDouble() * 4.0;
               double var29 = var5.nextDouble() * Math.PI * 2.0;
               double var31 = Math.cos(var29) * var27;
               double var51 = 0.01 + var5.nextDouble() * 0.5;
               double var52 = Math.sin(var29) * var27;
               beb var53 = this.b(var25.c(), var25.e(), var15 + var31 * 0.1, var17 + 0.3, var19 + var52 * 0.1, var31, var51, var52);
               if (var53 != null) {
                  float var38 = 0.75F + var5.nextFloat() * 0.25F;
                  var53.b(var22 * var38, var23 * var38, var24 * var38);
                  var53.a((float)var27);
               }
            }

            this.k.a(var3, "game.potion.smash", 1.0F, this.k.s.nextFloat() * 0.1F + 0.9F, false);
            break;
         case 2003:
            double var26 = var3.n() + 0.5;
            double var28 = var3.o();
            double var30 = var3.p() + 0.5;

            for (int var49 = 0; var49 < 8; var49++) {
               this.a(cy.K, var26, var28, var30, var5.nextGaussian() * 0.15, var5.nextDouble() * 0.2, var5.nextGaussian() * 0.15, zw.b(zy.bH));
            }

            for (double var50 = 0.0; var50 < Math.PI * 2; var50 += Math.PI / 20) {
               this.a(cy.y, var26 + Math.cos(var50) * 5.0, var28 - 0.4, var30 + Math.sin(var50) * 5.0, Math.cos(var50) * -5.0, 0.0, Math.sin(var50) * -5.0);
               this.a(cy.y, var26 + Math.cos(var50) * 5.0, var28 - 0.4, var30 + Math.sin(var50) * 5.0, Math.cos(var50) * -7.0, 0.0, Math.sin(var50) * -7.0);
            }

            return;
         case 2004:
            for (int var32 = 0; var32 < 20; var32++) {
               double var33 = var3.n() + 0.5 + (this.k.s.nextFloat() - 0.5) * 2.0;
               double var35 = var3.o() + 0.5 + (this.k.s.nextFloat() - 0.5) * 2.0;
               double var37 = var3.p() + 0.5 + (this.k.s.nextFloat() - 0.5) * 2.0;
               this.k.a(cy.l, var33, var35, var37, 0.0, 0.0, 0.0, new int[0]);
               this.k.a(cy.A, var33, var35, var37, 0.0, 0.0, 0.0, new int[0]);
            }

            return;
         case 2005:
            ze.a(this.k, var3, var4);
      }
   }

   public void b(int var1, cj var2, int var3) {
      if (var3 >= 0 && var3 < 10) {
         kw var4 = this.x.get(var1);
         if (var4 == null || var4.b().n() != var2.n() || var4.b().o() != var2.o() || var4.b().p() != var2.p()) {
            var4 = new kw(var1, var2);
            this.x.put(var1, var4);
         }

         var4.a(var3);
         var4.b(this.w);
      } else {
         this.x.remove(var1);
      }
   }

   public void m() {
      this.ac = true;
   }

   public void a(Collection<akw> var1, Collection<akw> var2) {
      synchronized (this.n) {
         this.n.removeAll(var1);
         this.n.addAll(var2);
      }
   }

   public void startTileEntities() {
      if (this.tileEntityData != null) {
         this.renderingTileEntities = true;
         GL15.glBindBuffer(34962, this.tileEntityData.Mx());
         GL11.glVertexPointer(3, 5126, 24, 0L);
         GL11.glEnableClientState(32884);
         GL11.glTexCoordPointer(2, 5126, 24, 12L);
         GL11.glEnableClientState(32888);
         GL11.glNormalPointer(5120, 24, 20L);
         GL11.glEnableClientState(32885);
      }
   }

   public void finishTileEntities() {
      if (this.tileEntityData != null) {
         GL11.glDisableClientState(32884);
         GL11.glDisableClientState(32888);
         GL11.glDisableClientState(32885);
         GL15.glBindBuffer(34962, 0);
         this.renderingTileEntities = false;
      }
   }

   class a {
      final bht a;
      final cq b;
      final Set<cq> c = EnumSet.noneOf(cq.class);
      final int d;

      private a(bht var2, cq var3, int var4) {
         this.a = var2;
         this.b = var3;
         this.d = var4;
      }

      a(bht var2, cq var3, int var4, Object var5) {
         this(var2, var3, var4);
      }
   }

   public int getCountActiveRenderers() {
      return 0;
   }

   public int getCountEntitiesRendered() {
      return 0;
   }

   public int getCountTileEntitiesRendered() {
      return 0;
   }
}
