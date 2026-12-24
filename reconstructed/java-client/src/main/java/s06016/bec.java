package mc;
import mc.bdp.a;
import mc.bej.c;
import mc.bej.d;
import mc.bej.e;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.annotation.Nullable;
import net.badlion.a.aOk;
import net.badlion.a.aOr;
import net.badlion.a.ais;
import net.badlion.a.db;
import net.badlion.a.ft;
import net.badlion.client.Wrapper;
import net.badlion.clientcommon.util.bE;

public class bec {
   private static final jy b = new jy("textures/particle/particles.png");
   protected adm a;
   public List<beb>[][] c = new List[4][];
   private List<bep> d = new CopyOnWriteArrayList<>();
   private bmj e;
   private Random f = new Random();
   private Map<Integer, bed> g = Maps.newHashMap();
   private static final Map<aOk, cy> particleConvert = new HashMap<>();

   public bec(adm var1, bmj var2) {
      this.a = var1;
      this.e = var2;

      for (int var3 = 0; var3 < 4; var3++) {
         this.c[var3] = new List[2];

         for (int var4 = 0; var4 < 2; var4++) {
            this.c[var3][var4] = Lists.newArrayList();
         }
      }

      this.c();
   }

   private void c() {
      this.a(cy.a.c(), new a());
      this.a(cy.e.c(), new bdl.a());
      this.a(cy.f.c(), new bek.a());
      this.a(cy.g.c(), new beq.a());
      this.a(cy.N.c(), new ber.a());
      this.a(cy.h.c(), new bel.a());
      this.a(cy.i.c(), new bem.b());
      this.a(cy.j.c(), new bdm.b());
      this.a(cy.k.c(), new bdm.a());
      this.a(cy.l.c(), new beh.a());
      this.a(cy.m.c(), new bdx.a());
      this.a(cy.n.c(), new d());
      this.a(cy.o.c(), new bej.b());
      this.a(cy.p.c(), new c());
      this.a(cy.q.c(), new bej.a());
      this.a(cy.r.c(), new e());
      this.a(cy.s.c(), new bdn.b());
      this.a(cy.t.c(), new bdn.a());
      this.a(cy.u.c(), new bdt.a());
      this.a(cy.v.c(), new bem.a());
      this.a(cy.w.c(), new bem.b());
      this.a(cy.x.c(), new bea.a());
      this.a(cy.y.c(), new bef.a());
      this.a(cy.z.c(), new bdo.a());
      this.a(cy.A.c(), new bdr.a());
      this.a(cy.B.c(), new bdy.a());
      this.a(cy.C.c(), new bds.a());
      this.a(cy.D.c(), new bee.a());
      this.a(cy.E.c(), new beg.a());
      this.a(cy.F.c(), new bdk.c());
      this.a(cy.G.c(), new bei.a());
      this.a(cy.H.c(), new bdk.b());
      this.a(cy.I.c(), new bdt.b());
      this.a(cy.J.c(), new bdj.a());
      this.a(cy.K.c(), new bdk.a());
      this.a(cy.L.c(), new beo.a());
      this.a(cy.M.c(), new ben.a());
      this.a(cy.c.c(), new bdv.a());
      this.a(cy.b.c(), new bdu.a());
      this.a(cy.d.c(), new bdq.d());
      this.a(cy.P.c(), new bdz.a());
   }

   public void a(int var1, bed var2) {
      this.g.put(var1, var2);
   }

   public void a(pk var1, cy var2) {
      this.d.add(new bep(this.a, var1, var2));
   }

   public beb a(int var1, double var2, double var4, double var6, double var8, double var10, double var12, int... var14) {
      bed var15 = this.g.get(var1);
      if (var15 != null) {
         beb var16 = var15.a(var1, this.a, var2, var4, var6, var8, var10, var12, var14);
         if (var16 != null) {
            ft var17 = new ft(var2, var4, var6, var8, var10, var12, var16.getBadlionEntity());
            Wrapper.getInstance().getActiveModProfile().passEvent(var17);
            this.a(var16);
            return var16;
         }
      }

      return null;
   }

   public void a(beb var1) {
      if (ais.bhy.aGq()) {
         ais.bhy.b(new aOr(var1));
      }

      int var2 = var1.a();
      int var3 = var1.j() != 1.0F ? 0 : 1;
      if (this.c[var2][var3].size() >= 4000) {
         this.c[var2][var3].remove(0);
      }

      this.c[var2][var3].add(var1);
   }

   public void a() {
      for (int var1 = 0; var1 < 4; var1++) {
         this.a(var1);
      }

      ArrayList var4 = Lists.newArrayList();

      for (bep var3 : this.d) {
         var3.t_();
         if (var3.I) {
            var4.add(var3);
         }
      }

      this.d.removeAll(var4);
   }

   private void a(int var1) {
      for (int var2 = 0; var2 < 2; var2++) {
         this.a(this.c[var1][var2]);
      }
   }

   private void a(List<beb> var1) {
      ArrayList var2 = Lists.newArrayList();

      for (int var3 = 0; var3 < var1.size(); var3++) {
         beb var4 = (beb)var1.get(var3);
         this.d(var4);
         if (var4.I) {
            var2.add(var3);
         }
      }

      if (!var2.isEmpty()) {
         for (int var5 = var2.size() - 1; var5 >= 0; var5--) {
            int var6 = (Integer)var2.get(var5);
            var1.remove(var6);
         }
      }
   }

   private void d(beb var1) {
      try {
         var1.t_();
      } catch (Throwable var6) {
         b var3 = McNames.profStart(var6, "Ticking Particle");
         mc.c var4 = var3.a("Particle being ticked");
         int var5 = var1.a();
         var4.a("Particle", new bec$1(this, var1));
         var4.a("Particle Type", new bec$2(this, var5));
         throw McNames.profCrash(var3);
      }
   }

   public void a(pk var1, float var2) {
      float var3 = auz.b();
      float var4 = auz.d();
      float var5 = auz.e();
      float var6 = auz.f();
      float var7 = auz.c();
      beb.aw = var1.P + (var1.s - var1.P) * var2;
      beb.ax = var1.Q + (var1.t - var1.Q) * var2;
      beb.ay = var1.R + (var1.u - var1.R) * var2;
      bfl.l();
      bfl.b(770, 771);
      bfl.a(516, 0.003921569F);

      for (int var8 = 0; var8 < 3; var8++) {
         for (int var9 = 0; var9 < 2; var9++) {
            if (!this.c[var8][var9].isEmpty()) {
               switch (var9) {
                  case 0:
                     bfl.a(false);
                     break;
                  case 1:
                     bfl.a(true);
               }

               switch (var8) {
                  case 0:
                  default:
                     this.e.a(b);
                     break;
                  case 1:
                     this.e.a(bmh.g);
               }

               bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
               bfx var10 = bfx.a();
               bfd var11 = var10.c();
               var11.a(7, bms.d);
               bE.Q(var11);
               ArrayList var12 = new ArrayList();

               for (int var13 = 0; var13 < this.c[var8][var9].size(); var13++) {
                  beb var14 = this.c[var8][var9].get(var13);
                  if (var14 != null) {
                     if (db.ju.a(var14.getBadlionEntity())) {
                        var12.add(var14);
                     } else {
                        try {
                           var14.a(var11, var1, var2, var3, var7, var4, var5, var6);
                        } catch (Throwable var19) {
                           b var16 = McNames.profStart(var19, "Rendering Particle");
                           mc.c var17 = var16.a("Particle being rendered");
                           var17.a("Particle", new bec$3(this, var14));
                           var17.a("Particle Type", new bec$4(this, var8));
                           throw McNames.profCrash(var16);
                        }
                     }
                  }
               }

               bE.bCy();
               var10.b();
               if (!var12.isEmpty()) {
                  db.ju.LL();
                  bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
                  var11.a(7, bms.d);
                  bE.Q(var11);

                  for (beb var21 : var12) {
                     var21.a(var11, var1, var2, var3, var7, var4, var5, var6);
                  }

                  bE.bCy();
                  var10.b();
                  db.ju.LM();
               }
            }
         }
      }

      bfl.a(true);
      bfl.k();
      bfl.a(516, 0.1F);
   }

   public void b(pk var1, float var2) {
      float var3 = (float) (Math.PI / 180.0);
      float var4 = ns.b(var1.y * (float) (Math.PI / 180.0));
      float var5 = ns.a(var1.y * (float) (Math.PI / 180.0));
      float var6 = -var5 * ns.a(var1.z * (float) (Math.PI / 180.0));
      float var7 = var4 * ns.a(var1.z * (float) (Math.PI / 180.0));
      float var8 = ns.b(var1.z * (float) (Math.PI / 180.0));

      for (int var9 = 0; var9 < 2; var9++) {
         List var10 = this.c[3][var9];
         if (!var10.isEmpty()) {
            bfx var11 = bfx.a();
            bfd var12 = var11.c();

            for (int var13 = 0; var13 < var10.size(); var13++) {
               beb var14 = (beb)var10.get(var13);
               var14.a(var12, var1, var2, var4, var8, var5, var6, var7);
            }
         }
      }
   }

   public void a(adm var1) {
      this.a = var1;

      for (int var2 = 0; var2 < 4; var2++) {
         for (int var3 = 0; var3 < 2; var3++) {
            this.c[var2][var3].clear();
         }
      }

      this.d.clear();
   }

   public void a(cj var1, alz var2) {
      if (Wrapper.getInstance().getActiveModProfile().getBetterframesConfig().getBlockHarvestParticles().booleanValue()) {
         if (var2.c().t() != arm.a) {
            var2 = var2.c().a(var2, this.a, var1);
            byte var3 = 4;

            for (int var4 = 0; var4 < var3; var4++) {
               for (int var5 = 0; var5 < var3; var5++) {
                  for (int var6 = 0; var6 < var3; var6++) {
                     double var7 = var1.n() + (var4 + 0.5) / var3;
                     double var9 = var1.o() + (var5 + 0.5) / var3;
                     double var11 = var1.p() + (var6 + 0.5) / var3;
                     this.a(new beo(this.a, var7, var9, var11, var7 - var1.n() - 0.5, var9 - var1.o() - 0.5, var11 - var1.p() - 0.5, var2).a(var1));
                  }
               }
            }
         }
      }
   }

   public void a(cj var1, cq var2) {
      if (Wrapper.getInstance().getActiveModProfile().getBetterframesConfig().getBlockHarvestParticles().booleanValue()) {
         alz var3 = this.a.p(var1);
         afh var4 = var3.c();
         if (var4.b() != -1) {
            int var5 = var1.n();
            int var6 = var1.o();
            int var7 = var1.p();
            float var8 = 0.1F;
            double var9 = var5 + this.f.nextDouble() * (var4.C() - var4.B() - var8 * 2.0F) + var8 + var4.B();
            double var11 = var6 + this.f.nextDouble() * (var4.E() - var4.D() - var8 * 2.0F) + var8 + var4.D();
            double var13 = var7 + this.f.nextDouble() * (var4.G() - var4.F() - var8 * 2.0F) + var8 + var4.F();
            if (var2 == cq.a) {
               var11 = var6 + var4.D() - var8;
            }

            if (var2 == cq.b) {
               var11 = var6 + var4.E() + var8;
            }

            if (var2 == cq.c) {
               var13 = var7 + var4.F() - var8;
            }

            if (var2 == cq.d) {
               var13 = var7 + var4.G() + var8;
            }

            if (var2 == cq.e) {
               var9 = var5 + var4.B() - var8;
            }

            if (var2 == cq.f) {
               var9 = var5 + var4.C() + var8;
            }

            this.a(new beo(this.a, var9, var11, var13, 0.0, 0.0, 0.0, var3).a(var1).a(0.2F).h(0.6F));
         }
      }
   }

   public void b(beb var1) {
      this.a(var1, 1, 0);
   }

   public void c(beb var1) {
      this.a(var1, 0, 1);
   }

   private void a(beb var1, int var2, int var3) {
      for (int var4 = 0; var4 < 4; var4++) {
         if (this.c[var4][var2].contains(var1)) {
            this.c[var4][var2].remove(var1);
            this.c[var4][var3].add(var1);
         }
      }
   }

   public String b() {
      int var1 = 0;

      for (int var2 = 0; var2 < 4; var2++) {
         for (int var3 = 0; var3 < 2; var3++) {
            var1 += this.c[var2][var3].size();
         }
      }

      return "" + var1;
   }

   @Nullable
   public static cy getParticle(aOk var0) {
      return particleConvert.get(var0);
   }

   static {
      particleConvert.put(aOk.WATER_DROP, cy.N);
      particleConvert.put(aOk.WATER_BUBBLE, cy.e);
      particleConvert.put(aOk.SPELL_MOB, cy.p);
      particleConvert.put(aOk.EXPLODE, cy.a);
      particleConvert.put(aOk.SMOKE, cy.l);
      particleConvert.put(aOk.SNOW_PUFF, cy.F);
      particleConvert.put(aOk.FLAME, cy.A);
      particleConvert.put(aOk.CLOUD, cy.D);
      particleConvert.put(aOk.NOTE, cy.x);
      particleConvert.put(aOk.HEART, cy.I);
      particleConvert.put(aOk.VILLAGER_ANGRY, cy.u);
      particleConvert.put(aOk.VILLAGER_HAPPY, cy.v);
      particleConvert.put(aOk.CRIT, cy.j);
      particleConvert.put(aOk.CRIT_ENCHANT, cy.k);
      particleConvert.put(aOk.ENCHANT_GLYPHS, cy.z);
   }
}
