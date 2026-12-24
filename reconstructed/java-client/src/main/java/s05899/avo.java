package mc;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import net.badlion.a.A;
import net.badlion.a.G;
import net.badlion.a.Mu;
import net.badlion.a.Ni;
import net.badlion.a.Nl;
import net.badlion.a.Xv;
import net.badlion.a.YC;
import net.badlion.a.aQl;
import net.badlion.a.aaW;
import net.badlion.a.afn;
import net.badlion.a.ais;
import net.badlion.a.as;
import net.badlion.a.asE;
import net.badlion.a.awy;
import net.badlion.a.axF;
import net.badlion.a.db;
import net.badlion.a.fE;
import net.badlion.a.yQ;
import net.badlion.client.Wrapper;
import net.badlion.clientcommon.hooks.m;
import net.badlion.clientcommon.mods.render.BedwarsTweaks;
import net.badlion.clientcommon.mods.render.aq;
import net.badlion.clientcommon.mods.render.f;
import net.badlion.clientcommon.util.aF;
import net.badlion.clientcommon.util.aP;
import net.badlion.clientcommon.util.bk;
import net.badlion.clientcommon.util.h;
import org.apache.commons.lang3.mutable.MutableInt;

public class avo extends avp {
   private static final jy f = new jy("textures/misc/vignette.png");
   private static final jy g = new jy("textures/gui/widgets.png");
   private static final jy h = new jy("textures/misc/pumpkinblur.png");
   private final Random i = new Random();
   private final ave j;
   private final bjh k;
   private final avt l;
   private final awk m;
   private int n;
   private String o = "";
   private int p;
   private boolean q;
   public float a = 1.0F;
   public int r;
   private zx s;
   private final avv t;
   private final awm u;
   private final awh v;
   private int w;
   private String x = "";
   private String y = "";
   private int z;
   private int A;
   private int B;
   private int C = 0;
   private int D = 0;
   private long E = 0L;
   private long F = 0L;
   private MutableInt expBar1 = new MutableInt(-1);
   private MutableInt expBar2 = new MutableInt(-1);
   private MutableInt expBar3 = new MutableInt(-1);
   private MutableInt expBar4 = new MutableInt(-1);
   private MutableInt expBar5 = new MutableInt(-1);
   private MutableInt itemStackName = new MutableInt(-1);
   private Nl hotbarFull = new Nl(new aQl(g), "hotbar_full", true);
   private Nl hotbarSingle = new Nl(new aQl(g), "hotbar_single", true);
   private Map<String, Nl> playerStatQuads = new HashMap<>();
   private Nl expBarQuad1 = new Nl(new aQl(d), "exp_bar_1", true);
   private Nl expBarQuad2 = new Nl(new aQl(d), "exp_bar_2", true);
   private Nl horseBar1 = new Nl(new aQl(d), "horse_bar_1", true);
   private Nl horseBar2 = new Nl(new aQl(d), "horse_bar_2", true);

   public avo(ave var1) {
      this.j = var1;
      this.k = var1.ag();
      this.t = new avv(var1);
      this.u = new awm(var1);
      this.l = new avt(var1);
      this.m = new awk(var1);
      this.v = new awh(var1, this);
      this.a();
   }

   public void a() {
      this.z = 10;
      this.A = 70;
      this.B = 20;
   }

   public void a(float var1) {
      if (!net.badlion.clientcommon.hooks.m.GuiIngameRenderGameOverlayPre(var1)) {
         avr var2 = new avr(this.j);
         int var3 = var2.a();
         int var4 = var2.b();
         this.j.o.j();
         db.getInstance().getWrapper().getActiveModProfile().passEvent(new fE());
         bfl.l();
         if (ave.w()) {
            this.a(this.j.h.c(var1), var2);
         } else {
            bfl.a(770, 771, 1, 0);
         }

         zx var5 = this.j.h.bi.e(3);
         if (this.j.t.aB == 0 && var5 != null && var5.b() == zw.a(afi.aU)) {
            this.e(var2);
         }

         if (!this.j.h.a(pe.k)) {
            float var6 = this.j.h.bI + (this.j.h.bH - this.j.h.bI) * var1;
            if (var6 > 0.0F) {
               this.b(var6, var2);
            }
         }

         db.jo.a(Ni.b.GUI_INGAME_OVERLAY);
         as var29 = as.eF;
         if (var29.NY()) {
            if (this.j.c.a()) {
               this.u.a(var2, var1);
            } else {
               this.a(var2, var1);
            }
         }

         var29.endSection();
         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
         this.j.P().a(d);
         bfl.l();
         if (this.b()) {
            bfl.a(775, 769, 1, 0);
            bfl.d();
            aq.renderDefaultCrosshair(var3, var4);
         }

         bfl.a(770, 771, 1, 0);
         this.j.A.a("bossHealth");
         this.j();
         this.j.A.b();
         if (this.j.c.b()) {
            this.d(var2);
         }

         bfl.k();
         if (this.j.h.cg() > 0) {
            this.j.A.a("sleep");
            bfl.i();
            bfl.c();
            int var7 = this.j.h.cg();
            float var8 = var7 / 100.0F;
            if (var8 > 1.0F) {
               var8 = 1.0F - (var7 - 100) / 10.0F;
            }

            int var9 = (int)(220.0F * var8) << 24 | 1052704;
            a(0, 0, var3, var4, var9);
            bfl.d();
            bfl.j();
            this.j.A.b();
         }

         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
         int var30 = var3 / 2 - 91;
         boolean var31 = net.badlion.clientcommon.util.h.cCx;
         net.badlion.clientcommon.util.h.cCx = db.jn.bBY();

         try {
            if (this.j.h.y()) {
               this.a(var2, var30);
            } else if (this.j.c.f()) {
               this.b(var2, var30);
            }

            if (this.j.t.D && !this.j.c.a()) {
               this.a(var2);
            } else if (this.j.h.v()) {
               this.u.a(var2);
            }
         } finally {
            net.badlion.clientcommon.util.h.cCx = var31;
         }

         if (this.j.t()) {
            this.b(var2);
         }

         if (this.j.t.aC) {
            this.t.a(var2);
         }

         if (this.p > 0) {
            this.j.A.a("overlayMessage");
            float var33 = this.p - var1;
            int var10 = (int)(var33 * 255.0F / 20.0F);
            if (var10 > 255) {
               var10 = 255;
            }

            if (var10 > 8) {
               bfl.E();
               bfl.b((float)(var3 / 2), (float)(var4 - 68), 0.0F);
               bfl.l();
               bfl.a(770, 771, 1, 0);
               int var11 = 16777215;
               if (this.q) {
                  var11 = ns.c(var33 / 50.0F, 0.7F, 0.6F) & 16777215;
               }

               this.f().a(this.o, -this.f().a(this.o) / 2, -4, var11 + (var10 << 24 & 0xFF000000));
               bfl.k();
               bfl.F();
            }

            this.j.A.b();
         }

         f var34 = db.getInstance().getWrapper().getActiveModProfile().getAnimations();
         BedwarsTweaks var35 = db.getInstance().getWrapper().getActiveModProfile().getBedwarsUI();
         boolean var36 = var35.isMovableTitles();
         if (!var34.isEnabled() || var34.bcU().isFalse()) {
            if (this.w > 0) {
               this.j.A.a("titleAndSubtitle");
               float var12 = this.w - var1;
               int var13 = 255;
               if (this.w > this.B + this.A) {
                  float var14 = this.z + this.A + this.B - var12;
                  var13 = (int)(var14 * 255.0F / this.z);
               }

               if (this.w <= this.B) {
                  var13 = (int)(var12 * 255.0F / this.B);
               }

               var13 = ns.a(var13, 0, 255);
               if (var13 > 8) {
                  if (!var34.isMovableTitles() && !var36) {
                     bfl.E();
                     bfl.b((float)(var3 / 2), (float)(var4 / 2), 0.0F);
                     bfl.l();
                     bfl.a(770, 771, 1, 0);
                     bfl.E();
                     bfl.a(4.0F, 4.0F, 4.0F);
                     int var40 = var13 << 24 & 0xFF000000;
                     this.f().a(this.x, -this.f().a(this.x) / 2, -10.0F, 16777215 | var40, true);
                     bfl.F();
                     bfl.E();
                     bfl.a(2.0F, 2.0F, 2.0F);
                     this.f().a(this.y, -this.f().a(this.y) / 2, 5.0F, 16777215 | var40, true);
                     bfl.F();
                     bfl.k();
                     bfl.F();
                  } else if (var36) {
                     var35.setTitle(axF.TITLE_TRAP, this.x, var13);
                     var35.setTitle(axF.SUBTITLE_TRAP, this.y, var13);
                  } else {
                     var34.setTitle(axF.TITLE, this.x, var13);
                     var34.setTitle(axF.SUBTITLE, this.y, var13);
                  }
               } else if (var36) {
                  var35.clearTitle(axF.TITLE_TRAP);
                  var35.clearTitle(axF.SUBTITLE_TRAP);
               } else {
                  var34.clearTitle(axF.TITLE);
                  var34.clearTitle(axF.SUBTITLE);
               }

               this.j.A.b();
            } else if (var36) {
               var35.clearTitle(axF.TITLE_TRAP);
               var35.clearTitle(axF.SUBTITLE_TRAP);
            } else {
               var34.clearTitle(axF.TITLE);
               var34.clearTitle(axF.SUBTITLE);
            }
         }

         auo var37 = this.j.f.Z();
         db.getInstance().getWrapper().getActiveModProfile().getScoreboard().bfO();
         bfl.l();
         bfl.a(770, 771, 1, 0);
         bfl.c();
         aF.glPushMatrix();
         aF.glTranslatef(0.0F, var4 - 48.0F, 0.0F);
         var31 = net.badlion.clientcommon.util.h.cCx;
         net.badlion.clientcommon.util.h.cCx = db.jn.Mm();
         boolean var41 = db.minecraft.UO().ace();

         try {
            this.j.A.a("chat");
            db.minecraft.UO().dF(db.getInstance().getWrapper().getActiveModProfile().getChat().arK());
            this.l.a(this.n);
            this.j.A.b();
            aF.glPopMatrix();
         } finally {
            net.badlion.clientcommon.util.h.cCx = var31;
            db.minecraft.UO().dF(var41);
         }

         this.j.p.a();
         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
         bfl.f();
         YC.callRenderGame();
         bfl.d();

         try {
            var41 = db.minecraft.UO().ace();
            var31 = net.badlion.clientcommon.util.h.cCx;
            net.badlion.clientcommon.util.h.cCx = db.jn.Mm();
            auk var39 = var37.a(0);
            Xv.a var15 = db.jG.dL(this.j.t.al.i());
            if (db.jG.k(var15) && (!this.j.E() || this.j.h.a.d().size() > 1 || var39 != null)) {
               if (!yQ.Ai() && ave.A().m == null) {
                  db.minecraft.UO().dF(db.getInstance().getWrapper().getActiveModProfile().getPlayerList().arK());
                  aF.glPushMatrix();
                  aF.glTranslatef(0.0F, 0.0F, 1000.0F);
                  this.v.a(true);
                  this.v.a(var3, var37, var39);
                  aF.glPopMatrix();
               }
            } else {
               this.v.a(false);
            }
         } finally {
            net.badlion.clientcommon.util.h.cCx = var31;
            db.minecraft.UO().dF(var41);
         }

         db.jn.b(bk.b.POST_HUD);
         net.badlion.clientcommon.hooks.m.GuiIngameRenderGameOverlayPost(var1);
      }
   }

   protected void a(avr var1, float var2) {
      boolean var3 = aaW.a(aaW.c.HOTBAR);
      if (var3) {
         aaW var4 = Wrapper.getInstance().getActiveModProfile().getGuiMod();
         var1 = new A(var4.aqf(), var4.aqe());
      }

      if (this.j.ac() instanceof wn) {
         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
         wn var13 = (wn)this.j.ac();
         int var5 = ((avr)var1).a() / 2;
         int var7 = ((avr)var1).b();
         float var9 = this.e;
         if (!Mu.awC.isEnabled() && db.jo.Mm()) {
            db.jo.a(this.hotbarFull, var5 - 91, var7 - 22, -90, 182, 22, 0, 0, 256, 256);
            db.jo.a(this.hotbarSingle, var5 - 91 - 1 + var13.bi.c * 20, var7 - 22 - 1, -90, 24, 22, 0, 22, 256, 256);
         } else {
            this.j.P().a(g);
            this.e = -90.0F;
            this.b(var5 - 91, var7 - 22, 0, 0, 182, 22);
            this.b(var5 - 91 - 1 + var13.bi.c * 20, var7 - 22 - 1, 0, 22, 24, 22);
            this.e = var9;
         }

         bfl.B();
         bfl.l();
         bfl.a(770, 771, 1, 0);
         avc.c();

         for (int var10 = 0; var10 < 9; var10++) {
            int var11 = ((avr)var1).a() / 2 - 90 + var10 * 20 + 2;
            int var12 = ((avr)var1).b() - 16 - 3;
            this.a(var10, var11, var12, var2, var13);
         }

         avc.a();
         bfl.C();
         bfl.k();
      }

      aaW.eG(var3);
   }

   public void a(avr var1, int var2) {
      boolean var3 = aaW.a(aaW.c.HOTBAR);
      if (var3) {
         aaW var4 = Wrapper.getInstance().getActiveModProfile().getGuiMod();
         var1 = new A(var4.aqf(), var4.aqe());
         var2 = ((avr)var1).a() / 2 - 91;
      }

      this.j.A.a("jumpBar");
      this.j.P().a(avp.d);
      float var11 = this.j.h.z();
      short var5 = 182;
      int var6 = (int)(var11 * (var5 + 1));
      int var7 = ((avr)var1).b() - 32 + 3;
      if (db.jo.Mm()) {
         db.jo.a(this.horseBar1, var2, var7, 0, 182, 5, 0, 84, 256, 256);
      } else {
         this.b(var2, var7, 0, 84, 182, 5);
      }

      if (var6 > 0) {
         if (db.jo.Mm()) {
            db.jo.a(this.horseBar2, var2, var7, 0, var6, 5, 0, 89, 256, 256);
         } else {
            this.b(var2, var7, 0, 89, var6, 5);
         }
      }

      this.j.A.b();
      aaW.eG(var3);
   }

   public void b(avr var1, int var2) {
      if (ais.bhe.shouldRenderExperienceBar()) {
         boolean var3 = aaW.a(aaW.c.HOTBAR);
         if (var3) {
            aaW var4 = Wrapper.getInstance().getActiveModProfile().getGuiMod();
            var1 = new A(var4.aqf(), var4.aqe());
            var2 = ((avr)var1).a() / 2 - 91;
         }

         this.j.A.a("expBar");
         this.j.P().a(avp.d);
         int var11 = this.j.h.ck();
         if (var11 > 0) {
            short var5 = 182;
            int var6 = (int)(this.j.h.bD * (var5 + 1));
            int var7 = ((avr)var1).b() - 32 + 3;
            if (db.jo.Mm()) {
               db.jo.a(this.expBarQuad1, var2, var7, 0, 182, 5, 0, 64, 256, 256);
            } else {
               this.b(var2, var7, 0, 64, 182, 5);
            }

            if (var6 > 0) {
               if (db.jo.Mm()) {
                  db.jo.a(this.expBarQuad2, var2, var7, 0, var6, 5, 0, 69, 256, 256);
               } else {
                  this.b(var2, var7, 0, 69, var6, 5);
               }
            }
         }

         this.j.A.b();
         if (this.j.h.bB > 0) {
            this.j.A.a("expLevel");
            int var12 = 8453920;
            String var13 = "" + this.j.h.bB;
            int var14 = (((avr)var1).a() - this.f().a(var13)) / 2;
            int var8 = ((avr)var1).b() - 31 - 4;
            boolean var9 = false;
            if (db.jn.bBY()) {
               db.jn.a(this.expBar1, var13, var14 + 1, var8, 0, false);
               db.jn.a(this.expBar2, var13, var14 - 1, var8, 0, false);
               db.jn.a(this.expBar3, var13, var14, var8 + 1, 0, false);
               db.jn.a(this.expBar4, var13, var14, var8 - 1, 0, false);
               db.jn.a(this.expBar5, var13, var14, var8, var12, false);
            } else {
               this.f().a(var13, var14 + 1, var8, 0);
               this.f().a(var13, var14 - 1, var8, 0);
               this.f().a(var13, var14, var8 + 1, 0);
               this.f().a(var13, var14, var8 - 1, 0);
               this.f().a(var13, var14, var8, var12);
            }

            this.j.A.b();
         }

         aaW.eG(var3);
      }
   }

   public void a(avr var1) {
      boolean var2 = aaW.a(aaW.c.HOTBAR);
      if (var2) {
         aaW var3 = Wrapper.getInstance().getActiveModProfile().getGuiMod();
         var1 = new A(var3.aqf(), var3.aqe());
      }

      this.j.A.a("selectedItemName");
      if (this.r > 0 && this.s != null) {
         Object var7 = this.s.q();
         if (this.s.s()) {
            var7 = "" + ANames.uEnum() + var7;
         }

         int var4 = (((avr)var1).a() - this.f().a((String)var7)) / 2;
         int var5 = ((avr)var1).b() - 59;
         if (!this.j.c.b()) {
            var5 += 14;
         }

         int var6 = (int)(this.r * 256.0F / 10.0F);
         if (var6 > 255) {
            var6 = 255;
         }

         if (var6 > 0) {
            if (db.jn.bBY() && this.r > 10) {
               db.jn.a(this.itemStackName, (String)var7, var4, var5, 16777215 + (var6 << 24), true);
            } else {
               bfl.E();
               bfl.l();
               bfl.a(770, 771, 1, 0);
               this.f().a((String)var7, (float)var4, (float)var5, 16777215 + (var6 << 24));
               bfl.k();
               bfl.F();
            }
         }
      }

      this.j.A.b();
      aaW.eG(var2);
   }

   public void b(avr var1) {
      this.j.A.a("demo");
      String var2 = "";
      if (this.j.f.K() >= 120500L) {
         var2 = bnq.a("demo.demoExpired", new Object[0]);
      } else {
         var2 = bnq.a("demo.remainingTime", new Object[]{nx.a((int)(120500L - this.j.f.K()))});
      }

      int var3 = this.f().a(var2);
      this.f().a(var2, (float)(var1.a() - var3 - 10), 5.0F, 16777215);
      this.j.A.b();
   }

   protected boolean b() {
      if (this.j.t.aC && !this.j.h.cq() && !this.j.t.w) {
         return false;
      } else if (this.j.c.a()) {
         if (this.j.i != null) {
            return true;
         } else {
            if (this.j.s != null && AuhNames.isB(this.j.s.a)) {
               cj var1 = this.j.s.a();
               if (this.j.f.s(var1) instanceof og) {
                  return true;
               }
            }

            return false;
         }
      } else {
         return true;
      }
   }

   public void c(avr var1) {
      this.m.a(var1.a() - 10, 10);
   }

   private void a(auk var1, avr var2) {
      db.getInstance().getWrapper().getActiveModProfile().getScoreboard().bfO();
   }

   private void d(avr var1) {
      boolean var2 = aaW.a(aaW.c.HOTBAR);
      if (var2) {
         aaW var3 = Wrapper.getInstance().getActiveModProfile().getGuiMod();
         var1 = new A(var3.aqf(), var3.aqe());
      }

      if (this.j.ac() instanceof wn) {
         wn var43 = (wn)this.j.ac();
         int var4 = ns.f(var43.bn());
         boolean var5 = this.F > this.n && (this.F - this.n) / 3L % 2L == 1L;
         if (G.hasLegacyHeartAnimation() && var4 >= this.D) {
            var5 = false;
         }

         if (var4 < this.C && var43.Z > 0) {
            this.E = ave.J();
            this.F = this.n + 20;
         } else if (var4 > this.C && var43.Z > 0) {
            this.E = ave.J();
            this.F = this.n + 10;
         }

         if (ave.J() - this.E > 1000L) {
            this.C = var4;
            this.D = var4;
            this.E = ave.J();
         }

         this.C = var4;
         int var6 = this.D;
         this.i.setSeed(this.n * 312871);
         boolean var7 = false;
         xg var8 = var43.cl();
         int var9 = var8.a();
         int var10 = var8.b();
         qc var11 = var43.a(vy.a);
         int var12 = ((avr)var1).a() / 2 - 91;
         int var13 = ((avr)var1).a() / 2 + 91;
         int var14 = ((avr)var1).b() - 39;
         float var15 = (float)var11.e();
         float var16 = var43.bN();
         int var17 = ns.f((var15 + var16) / 2.0F / 10.0F);
         int var18 = Math.max(10 - (var17 - 2), 3);
         int var19 = var14 - (var17 - 1) * var18 - 10;
         int var21 = ais.bhe.shouldRenderFoodAndArmorBars() ? var43.br() : 0;
         int var22 = -1;
         if (var43.a(pe.l)) {
            var22 = this.n % ns.f(var15 + 5.0F);
         }

         this.j.A.a("armor");

         for (int var23 = 0; var23 < 10; var23++) {
            if (var21 > 0) {
               int var24 = var12 + var23 * 8;
               if (var23 * 2 + 1 < var21) {
                  if (db.jo.Mm()) {
                     String var29 = "armor-" + var23 + "-0";
                     Nl var30 = this.playerStatQuads.get(var29);
                     if (var30 == null) {
                        var30 = new Nl(new aQl(d), var29, true);
                        this.playerStatQuads.put(var29, var30);
                     }

                     db.jo.a(var30, var24, var19, 0, 9, 9, 34, 9, 256, 256);
                  } else {
                     this.b(var24, var19, 34, 9, 9, 9);
                  }
               }

               if (var23 * 2 + 1 == var21) {
                  if (db.jo.Mm()) {
                     String var61 = "armor-" + var23 + "-1";
                     Nl var66 = this.playerStatQuads.get(var61);
                     if (var66 == null) {
                        var66 = new Nl(new aQl(d), var61, true);
                        this.playerStatQuads.put(var61, var66);
                     }

                     db.jo.a(var66, var24, var19, 0, 9, 9, 25, 9, 256, 256);
                  } else {
                     this.b(var24, var19, 25, 9, 9, 9);
                  }
               }

               if (var23 * 2 + 1 > var21) {
                  if (db.jo.Mm()) {
                     String var62 = "armor-" + var23 + "-2";
                     Nl var67 = this.playerStatQuads.get(var62);
                     if (var67 == null) {
                        var67 = new Nl(new aQl(d), var62, true);
                        this.playerStatQuads.put(var62, var67);
                     }

                     db.jo.a(var67, var24, var19, 0, 9, 9, 16, 9, 256, 256);
                  } else {
                     this.b(var24, var19, 16, 9, 9, 9);
                  }
               }
            }
         }

         this.j.A.c("health");
         if (ais.bhe.shouldRenderHealthBar()) {
            float var44 = var16;

            for (int var46 = ns.f((var15 + var16) / 2.0F) - 1; var46 >= 0; var46--) {
               byte var25 = 16;
               if (var43.a(pe.u)) {
                  var25 += 36;
               } else if (var43.a(pe.v)) {
                  var25 += 72;
               }

               byte var26 = 0;
               if (var5) {
                  var26 = 1;
               }

               int var27 = ns.f((var46 + 1) / 10.0F) - 1;
               int var28 = var12 + var46 % 10 * 8;
               int var63 = var14 - var27 * var18;
               if (var4 <= 4) {
                  var63 += this.i.nextInt(2);
               }

               if (var46 == var22) {
                  var63 -= 2;
               }

               byte var68 = 0;
               if (var43.o.P().t()) {
                  var68 = 5;
               }

               if (db.jo.Mm()) {
                  String var40 = "health-" + var46 + "-0";
                  Nl var41 = this.playerStatQuads.get(var40);
                  if (var41 == null) {
                     var41 = new Nl(new aQl(d), var40, true);
                     this.playerStatQuads.put(var40, var41);
                  }

                  db.jo.a(var41, var28, var63, 0, 9, 9, 16 + var26 * 9, 9 * var68, 256, 256);
               } else {
                  this.b(var28, var63, 16 + var26 * 9, 9 * var68, 9, 9);
               }

               if (var5) {
                  if (db.jo.Mm()) {
                     String var74 = "health-" + var46 + "-1";
                     Nl var76 = this.playerStatQuads.get(var74);
                     if (var76 == null) {
                        var76 = new Nl(new aQl(d), var74, true);
                        this.playerStatQuads.put(var74, var76);
                     }

                     if (var46 * 2 + 1 < var6) {
                        db.jo.a(var76, var28, var63, 0, 9, 9, var25 + 54, 9 * var68, 256, 256);
                     }

                     if (var46 * 2 + 1 == var6) {
                        db.jo.a(var76, var28, var63, 0, 9, 9, var25 + 63, 9 * var68, 256, 256);
                     }
                  } else {
                     if (var46 * 2 + 1 < var6) {
                        this.b(var28, var63, var25 + 54, 9 * var68, 9, 9);
                     }

                     if (var46 * 2 + 1 == var6) {
                        this.b(var28, var63, var25 + 63, 9 * var68, 9, 9);
                     }
                  }
               }

               if (db.jo.Mm()) {
                  String var75 = "health-" + var46 + "-2";
                  Nl var77 = this.playerStatQuads.get(var75);
                  if (var77 == null) {
                     var77 = new Nl(new aQl(d), var75, true);
                     this.playerStatQuads.put(var75, var77);
                  }

                  if (var44 > 0.0F) {
                     if (var44 == var16 && var16 % 2.0F == 1.0F) {
                        db.jo.a(var77, var28, var63, 0, 9, 9, var25 + 153, 9 * var68, 256, 256);
                     } else {
                        db.jo.a(var77, var28, var63, 0, 9, 9, var25 + 144, 9 * var68, 256, 256);
                     }

                     var44 -= 2.0F;
                  } else {
                     if (var46 * 2 + 1 < var4) {
                        db.jo.a(var77, var28, var63, 0, 9, 9, var25 + 36, 9 * var68, 256, 256);
                     }

                     if (var46 * 2 + 1 == var4) {
                        db.jo.a(var77, var28, var63, 0, 9, 9, var25 + 45, 9 * var68, 256, 256);
                     }
                  }
               } else if (var44 > 0.0F) {
                  if (var44 == var16 && var16 % 2.0F == 1.0F) {
                     this.b(var28, var63, var25 + 153, 9 * var68, 9, 9);
                  } else {
                     this.b(var28, var63, var25 + 144, 9 * var68, 9, 9);
                  }

                  var44 -= 2.0F;
               } else {
                  if (var46 * 2 + 1 < var4) {
                     aP.b(var28, var63, var25 + 36, 9 * var68, 9, 9, (int)this.e);
                  }

                  if (var46 * 2 + 1 == var4) {
                     aP.b(var28, var63, var25 + 45, 9 * var68, 9, 9, (int)this.e);
                  }
               }
            }
         }

         pk var45 = var43.m;
         if (var45 == null && ais.bhe.shouldRenderFoodAndArmorBars()) {
            this.j.A.c("food");

            for (int var48 = 0; var48 < 10; var48++) {
               int var51 = var14;
               byte var54 = 16;
               byte var57 = 0;
               if (var43.a(pe.s)) {
                  var54 += 36;
                  var57 = 13;
               }

               if (var43.cl().e() <= 0.0F && this.n % (var9 * 3 + 1) == 0) {
                  var51 = var14 + (this.i.nextInt(3) - 1);
               }

               if (var7) {
                  var57 = 1;
               }

               int var60 = var13 - var48 * 8 - 9;
               float var35 = db.minecraft.UP().YY();
               if (db.jo.Mm() && !awy.bkJ().dC(var35)) {
                  String var36 = "food-" + var48 + "-0";
                  Nl var37 = this.playerStatQuads.get(var36);
                  if (var37 == null) {
                     var37 = new Nl(new aQl(d), var36, true);
                     this.playerStatQuads.put(var36, var37);
                  }

                  db.jo.a(var37, var60, var51, 0, 9, 9, 16 + var57 * 9, 27, 256, 256);
               } else {
                  this.b(var60, var51, 16 + var57 * 9, 27, 9, 9);
               }

               if (awy.bkJ().dC(var35)) {
                  awy.bkJ().a(var60, var51, 16 + var57 * 9, 27, 9, 9, this.e, var48, var35);
               }

               if (db.jo.Mm() && !awy.bkJ().dC(var35)) {
                  String var72 = "food-" + var48 + "-2";
                  Nl var73 = this.playerStatQuads.get(var72);
                  if (var73 == null) {
                     var73 = new Nl(new aQl(d), var72, true);
                     this.playerStatQuads.put(var72, var73);
                  }

                  if (var48 * 2 + 1 < var9) {
                     db.jo.a(var73, var60, var51, 0, 9, 9, var54 + 36, 27, 256, 256);
                  }

                  if (var48 * 2 + 1 == var9) {
                     db.jo.a(var73, var60, var51, 0, 9, 9, var54 + 45, 27, 256, 256);
                  }
               } else {
                  if (var48 * 2 + 1 < var9) {
                     this.b(var60, var51, var54 + 36, 27, 9, 9);
                  }

                  if (var48 * 2 + 1 == var9) {
                     this.b(var60, var51, var54 + 45, 27, 9, 9);
                  }
               }
            }
         } else if (var45 instanceof pr && net.badlion.clientcommon.hooks.m.shouldRenderMountHealth()) {
            this.j.A.c("mountHealth");
            pr var47 = (pr)var45;
            int var50 = (int)Math.ceil(var47.bn());
            float var53 = var47.bu();
            int var56 = (int)(var53 + 0.5F) / 2;
            if (var56 > 30) {
               var56 = 30;
            }

            int var59 = var14;

            for (int var64 = 0; var56 > 0; var64 += 20) {
               int var69 = Math.min(var56, 10);
               var56 -= var69;

               for (int var31 = 0; var31 < var69; var31++) {
                  byte var32 = 52;
                  byte var33 = 0;
                  if (var7) {
                     var33 = 1;
                  }

                  int var34 = var13 - var31 * 8 - 9;
                  if (db.jo.Mm()) {
                     String var78 = "mounthealth-" + var64 + "-" + var31 + "-0";
                     Nl var42 = this.playerStatQuads.get(var78);
                     if (var42 == null) {
                        var42 = new Nl(new aQl(d), var78, true);
                        this.playerStatQuads.put(var78, var42);
                     }

                     db.jo.a(var42, var34, var59, 0, 9, 9, 52 + var33 * 9, 9, 256, 256);
                  } else {
                     this.b(var34, var59, 52 + var33 * 9, 9, 9, 9);
                  }

                  if (db.jo.Mm()) {
                     String var79 = "mounthealth-" + var64 + "-" + var31 + "-1";
                     Nl var80 = this.playerStatQuads.get(var79);
                     if (var80 == null) {
                        var80 = new Nl(new aQl(d), var79, true);
                        this.playerStatQuads.put(var79, var80);
                     }

                     if (var31 * 2 + 1 + var64 < var50) {
                        db.jo.a(var80, var34, var59, 0, 9, 9, 88, 9, 256, 256);
                     }

                     if (var31 * 2 + 1 + var64 == var50) {
                        db.jo.a(var80, var34, var59, 0, 9, 9, 97, 9, 256, 256);
                     }
                  } else {
                     if (var31 * 2 + 1 + var64 < var50) {
                        this.b(var34, var59, 88, 9, 9, 9);
                     }

                     if (var31 * 2 + 1 + var64 == var50) {
                        this.b(var34, var59, 97, 9, 9, 9);
                     }
                  }
               }

               var59 -= 10;
            }
         }

         this.j.A.c("air");
         if (var43.a(arm.h)) {
            int var49 = this.j.h.az();
            int var52 = ns.f((var49 - 2) * 10.0 / 300.0);
            int var55 = ns.f(var49 * 10.0 / 300.0) - var52;

            for (int var58 = 0; var58 < var52 + var55; var58++) {
               int var65 = var13 - var58 * 8 - 9;
               if (db.jo.Mm()) {
                  String var70 = "air-" + var58 + "-0";
                  Nl var71 = this.playerStatQuads.get(var70);
                  if (var71 == null) {
                     var71 = new Nl(new aQl(d), var70, true);
                     this.playerStatQuads.put(var70, var71);
                  }

                  if (var58 < var52) {
                     db.jo.a(var71, var65, var19, 0, 9, 9, 16, 18, 256, 256);
                  } else {
                     db.jo.a(var71, var65, var19, 0, 9, 9, 25, 18, 256, 256);
                  }
               } else if (var58 < var52) {
                  this.b(var65, var19, 16, 18, 9, 9);
               } else {
                  this.b(var65, var19, 25, 18, 9, 9);
               }
            }
         }

         this.j.A.b();
      }

      aaW.eG(var2);
   }

   private void j() {
      Wrapper.bossBarRender(this);
   }

   private void e(avr var1) {
      if (!db.getInstance().getWrapper().getActiveModProfile().getPackTweaks().arb()) {
         bfl.i();
         bfl.a(false);
         bfl.a(770, 771, 1, 0);
         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
         bfl.c();
         this.j.P().a(h);
         bfx var2 = bfx.a();
         bfd var3 = var2.c();
         var3.a(7, bms.g);
         var3.b(0.0, (double)var1.b(), -90.0).a(0.0, 1.0).d();
         var3.b((double)var1.a(), (double)var1.b(), -90.0).a(1.0, 1.0).d();
         var3.b((double)var1.a(), 0.0, -90.0).a(1.0, 0.0).d();
         var3.b(0.0, 0.0, -90.0).a(0.0, 0.0).d();
         var2.b();
         bfl.a(true);
         bfl.j();
         bfl.d();
         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      }
   }

   private void a(float var1, avr var2) {
      var1 = 1.0F - var1;
      var1 = ns.a(var1, 0.0F, 1.0F);
      ams var3 = this.j.f.af();
      float var4 = (float)var3.a(this.j.h);
      double var5 = Math.min(var3.o() * var3.p() * 1000.0, Math.abs(var3.j() - var3.h()));
      double var7 = Math.max((double)var3.q(), var5);
      if (var4 < var7) {
         var4 = 1.0F - (float)(var4 / var7);
      } else {
         var4 = 0.0F;
      }

      this.a = (float)(this.a + (var1 - this.a) * 0.01);
      bfl.i();
      bfl.a(false);
      bfl.a(0, 769, 1, 0);
      if (var4 > 0.0F) {
         bfl.c(0.0F, var4, var4, 1.0F);
      } else {
         bfl.c(this.a, this.a, this.a, 1.0F);
      }

      if (net.badlion.clientcommon.hooks.m.KZ()) {
         bfl.c(0.0F, 1.0F, 1.0F, 1.0F);
      }

      this.j.P().a(f);
      bfx var9 = bfx.a();
      bfd var10 = var9.c();
      var10.a(7, bms.g);
      var10.b(0.0, (double)var2.b(), -90.0).a(0.0, 1.0).d();
      var10.b((double)var2.a(), (double)var2.b(), -90.0).a(1.0, 1.0).d();
      var10.b((double)var2.a(), 0.0, -90.0).a(1.0, 0.0).d();
      var10.b(0.0, 0.0, -90.0).a(0.0, 0.0).d();
      var9.b();
      bfl.a(true);
      bfl.j();
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      bfl.a(770, 771, 1, 0);
   }

   private void b(float var1, avr var2) {
      if (var1 < 1.0F) {
         var1 *= var1;
         var1 *= var1;
         var1 = var1 * 0.8F + 0.2F;
      }

      bfl.c();
      bfl.i();
      bfl.a(false);
      bfl.a(770, 771, 1, 0);
      bfl.c(1.0F, 1.0F, 1.0F, var1);
      this.j.P().a(bmh.g);
      bmi var3 = this.j.ae().a().a(afi.aY.Q());
      float var4 = var3.e();
      float var5 = var3.g();
      float var6 = var3.f();
      float var7 = var3.h();
      bfx var8 = bfx.a();
      bfd var9 = var8.c();
      var9.a(7, bms.g);
      var9.b(0.0, (double)var2.b(), -90.0).a((double)var4, (double)var7).d();
      var9.b((double)var2.a(), (double)var2.b(), -90.0).a((double)var6, (double)var7).d();
      var9.b((double)var2.a(), 0.0, -90.0).a((double)var6, (double)var5).d();
      var9.b(0.0, 0.0, -90.0).a((double)var4, (double)var5).d();
      var8.b();
      bfl.a(true);
      bfl.j();
      bfl.d();
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
   }

   private void a(int var1, int var2, int var3, float var4, wn var5) {
      zx var6 = var5.bi.a[var1];
      if (var6 != null) {
         asE.b(var2, var3, var6.getBadlionItemStack());
         float var7 = var6.c - var4;
         if (var7 > 0.0F) {
            bfl.E();
            float var8 = 1.0F + var7 / 5.0F;
            bfl.b((float)(var2 + 8), (float)(var3 + 12), 0.0F);
            bfl.a(1.0F / var8, (var8 + 1.0F) / 2.0F, 1.0F);
            bfl.b((float)(-(var2 + 8)), (float)(-(var3 + 12)), 0.0F);
         }

         this.k.b(var6, var2, var3);
         if (var7 > 0.0F) {
            bfl.F();
         }

         this.k.a(this.j.k, var6, var2, var3);
      }
   }

   public void c() {
      if (this.p > 0) {
         this.p--;
      }

      if (this.w > 0) {
         this.w--;
         if (this.w <= 0) {
            this.x = "";
            this.y = "";
         }
      }

      this.n++;
      this.m.a();
      if (this.j.h != null) {
         zx var1 = this.j.h.bi.h();
         if (var1 == null) {
            this.r = 0;
         } else if (this.s != null && var1.b() == this.s.b() && zx.a(var1, this.s) && (var1.e() || var1.i() == this.s.i())) {
            if (this.r > 0) {
               this.r--;
            }
         } else {
            this.r = 40;
         }

         this.s = var1;
      }
   }

   public void a(String var1) {
      this.a(bnq.a("record.nowPlaying", new Object[]{var1}), true);
   }

   public void a(String var1, boolean var2) {
      this.o = var1;
      this.p = 60;
      this.q = var2;
   }

   public void a(String var1, String var2, int var3, int var4, int var5) {
      if (var1 == null && var2 == null && var3 < 0 && var4 < 0 && var5 < 0) {
         this.x = "";
         this.y = "";
         this.w = 0;
      } else if (var1 != null) {
         this.x = afn.nickManager.apply(var1);
         this.w = this.z + this.A + this.B;
      } else if (var2 != null) {
         this.y = afn.nickManager.apply(var2);
      } else {
         if (var3 >= 0) {
            this.z = var3;
         }

         if (var4 >= 0) {
            this.A = var4;
         }

         if (var5 >= 0) {
            this.B = var5;
         }

         if (this.w > 0) {
            this.w = this.z + this.A + this.B;
         }
      }
   }

   public void a(eu var1, boolean var2) {
      this.a(var1.c(), var2);
   }

   public avt d() {
      return this.l;
   }

   public int e() {
      return this.n;
   }

   public avn f() {
      return this.j.k;
   }

   public awm g() {
      return this.u;
   }

   public awh h() {
      return this.v;
   }

   public void i() {
      this.v.a();
      if (!this.x.isEmpty() || !this.y.isEmpty()) {
         this.x = "";
         this.y = "";
      }

      this.a();
   }
}
