package mc;
import com.google.common.collect.Lists;
import mc.ew.a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.badlion.a.aQu;
import net.badlion.a.aQw;
import net.badlion.a.afn;
import net.badlion.a.db;
import net.badlion.a.eO;
import net.badlion.client.Wrapper;
import net.badlion.clientcommon.mods.render.I;
import net.badlion.clientcommon.util.aF;
import net.badlion.clientcommon.util.bk;
import net.badlion.clientcommon.util.h;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.input.Mouse;

public class avt extends avp {
   private static final Logger a = LogManager.getLogger();
   private final ave f;
   private final List<String> g = Lists.newArrayList();
   public final List<ava> h = Lists.newArrayList();
   private final List<ava> i = Lists.newArrayList();
   private final Map<ava, eu> drawnChatLineToText = new HashMap<>();
   private int j;
   private boolean k;

   public avt(ave var1) {
      this.f = var1;
   }

   public void a(int var1) {
      if (!db.getInstance().getWrapper().getActiveModProfile().getChat().bdD()) {
         if (this.f.t.m != wn.b.c) {
            I var2 = Wrapper.getInstance().getActiveModProfile().getChat();
            int var3 = this.i();
            boolean var4 = false;
            int var5 = 0;
            int var6 = this.i.size();
            float var7 = this.f.t.q * 0.9F + 0.1F;
            boolean var8 = db.getInstance().fD().shouldRender();
            if (var6 > 0 || var8) {
               if (this.e() || var8) {
                  var4 = true;
               }

               float var9 = this.h();
               int var10 = ns.f(this.f() / var9);
               aF.glPushMatrix();
               aF.glTranslatef(2.0F, 20.0F, 0.0F);
               aF.glScalef(var9, var9, 1.0F);
               int var11 = var2.bdu() + 9;

               for (int var12 = 0; var12 + this.j < this.i.size() && var12 < var3; var12++) {
                  ava var13 = this.i.get(var12 + this.j);
                  if (var13 != null) {
                     int var14 = var1 - var13.b();
                     if (var14 < 200 || var4) {
                        double var15 = var14 / 200.0;
                        var15 = 1.0 - var15;
                        var15 *= 10.0;
                        var15 = ns.a(var15, 0.0, 1.0);
                        var15 *= var15;
                        int var17 = (int)(255.0 * var15);
                        if (var4) {
                           var17 = 255;
                        }

                        var17 = (int)(var17 * var7);
                        var5++;
                        if (var17 > 3) {
                           int var18 = var2.bdt();
                           if (var12 == 0 && var2.isEnabled() && var2.bdF().booleanValue()) {
                              float var19 = (float)(System.currentTimeMillis() - var13.a().getDate().getTime());
                              float var20 = var2.bdG().floatValue() * 1000.0F;
                              if (var19 >= 0.0F && var19 <= var20) {
                                 var11 = (int)(var11 - var19 / var20 * 9.0F);
                              } else {
                                 var11 -= 9;
                              }
                           } else {
                              var11 -= 9;
                           }

                           a(var18, var11 - 9, var18 + var10 + 4, var11, var2.isEnabled() ? var2.bdx().brc() : var17 / 2 << 24);
                           eu var33 = var13.a();
                           String var34 = var2.a(var33.getDate());
                           if (var34 != null) {
                              var33 = new fa(var34).a(var33);
                           }

                           if (db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().triviaAskerSolver.aUZ()) {
                              var33 = (eu)db.getInstance()
                                 .getWrapper()
                                 .getActiveModProfile()
                                 .getSkyblockAddons()
                                 .triviaAskerSolver
                                 .a(new aQu(var33), true)
                                 .ajt();
                           }

                           boolean var21 = db.jn.Mm();
                           if (!var21) {
                              bfl.l();
                           }

                           if (var21) {
                              db.jn.a(bk.b.GUI_INGAME_BLUR, var13.getRenderStringId(), new aQu(var33), var18, var11 - 8, 16777215 + (var17 << 24), true);
                           } else {
                              this.f.k.a(var33.d(), (float)var18, (float)(var11 - 8), 16777215 + (var17 << 24));
                           }

                           if (!var21) {
                              bfl.c();
                              bfl.k();
                           }
                        }
                     }
                  }
               }

               if (var4 && var6 != 0) {
                  int var22 = this.f.k.a;
                  aF.glTranslatef(-3.0F, 0.0F, 0.0F);
                  int var23 = var6 * var22 + var6;
                  int var24 = var5 * var22 + var5;
                  int var29 = this.j * var24 / var6;
                  int var16 = var24 * var24 / var23;
                  if (var23 != var24) {
                     int var31 = var29 > 0 ? 170 : 96;
                     int var32 = this.k ? 13382451 : 3355562;
                     a(var2.bdt(), -var29 + var2.bdu(), 2 + var2.bdt(), -var29 - var16 + var2.bdu(), var32 + (var31 << 24));
                     a(2 + var2.bdt(), -var29 + var2.bdu(), 1 + var2.bdt(), -var29 - var16 + var2.bdu(), 13421772 + (var31 << 24));
                  }
               }

               aF.glPopMatrix();
            }
         }
      }
   }

   public void a() {
      this.i.clear();
      this.h.clear();
      this.g.clear();
      this.drawnChatLineToText.clear();
   }

   public void a(eu var1) {
      this.a(var1, 0);
   }

   public void a(eu var1, int var2) {
      aQu var3 = new aQu(var1.f());
      ArrayList var4 = new ArrayList();

      for (eu var6 : this.splitForRender(var1)) {
         var4.add(new aQu(var6));
      }

      eO var10 = new eO(var3, var4, () -> new aQw(this.i));
      Wrapper.getInstance().getActiveModProfile().passEvent(var10);
      if (!var10.isCancelled()) {
         var3 = (aQu)var10.kE();
         var3 = (aQu)db.getInstance().getWrapper().getActiveModProfile().getChat().B(var3);
         var1 = var3.bJH();
         this.a(var1, var2, this.f.q.e(), false);
         a.info("[CHAT] " + var1.c());
      }
   }

   private List<eu> splitForRender(eu var1) {
      I var2 = Wrapper.getInstance().getActiveModProfile().getChat();
      int var3 = ns.d(this.f() / this.h());
      int var4 = this.f.k.a(var2.a(var1.getDate()));
      return avu.a(var1, var3 - var4, this.f.k, false, false);
   }

   public void a(eu var1, int var2, int var3, boolean var4) {
      boolean var5 = net.badlion.clientcommon.util.h.cCx;
      net.badlion.clientcommon.util.h.cCx = db.jn.Mm();
      var1 = (eu)afn.nickManager.apply(new aQu(var1)).ajt();

      try {
         if (var2 != 0) {
            this.c(var2);
         }

         List<eu> var6 = this.splitForRender(var1);
         boolean var7 = this.e();

         for (eu var9 : var6) {
            if (var7 && this.j > 0) {
               this.k = true;
               this.b(1);
            }

            this.i.add(0, new ava(var3, var9, var2));
            this.drawnChatLineToText.put(this.i.get(0), var1);
         }

         I var14 = db.getInstance().getWrapper().getActiveModProfile().getChat();
         if (!var14.bdv().getValue()) {
            while (this.i.size() > var14.bdw().getValue().intValue()) {
               ava var15 = this.i.remove(this.i.size() - 1);
               this.drawnChatLineToText.remove(var15);
            }
         }

         if (!var4) {
            this.h.add(0, new ava(var3, var1, var2));
            if (!var14.bdv().getValue()) {
               while (this.h.size() > var14.bdw().getValue().intValue()) {
                  this.h.remove(this.h.size() - 1);
               }
            }
         }
      } finally {
         net.badlion.clientcommon.util.h.cCx = var5;
      }
   }

   public void b() {
      this.i.clear();
      this.drawnChatLineToText.clear();
      this.d();

      for (int var1 = this.h.size() - 1; var1 >= 0; var1--) {
         ava var2 = this.h.get(var1);
         this.a(var2.a(), var2.c(), var2.b(), true);
      }
   }

   public List<String> c() {
      return this.g;
   }

   public void a(String var1) {
      if (this.g.isEmpty() || !this.g.get(this.g.size() - 1).equals(var1)) {
         this.g.add(var1);
      }
   }

   public void d() {
      this.j = 0;
      this.k = false;
   }

   public void b(int var1) {
      eu var2 = this.a(Mouse.getX(), Mouse.getY());
      if (var2 != null) {
         ez var3 = var2.b();
         if (!var3.g()) {
            ew var4 = var3.i();
            if (var4 != null && var4.a() == ew.a.a) {
               return;
            }
         }
      }

      this.j += var1;
      int var5 = this.i.size();
      if (this.j > var5 - this.i()) {
         this.j = var5 - this.i();
      }

      if (this.j <= 0) {
         this.j = 0;
         this.k = false;
      }

      db.jK.bz(0);
   }

   public eu a(int var1, int var2) {
      boolean var3 = net.badlion.clientcommon.util.h.cCx;
      net.badlion.clientcommon.util.h.cCx = db.jn.Mm();
      I var4 = Wrapper.getInstance().getActiveModProfile().getChat();

      try {
         if (!this.e()) {
            return null;
         } else {
            avr var5 = new avr(this.f);
            int var6 = var5.e();
            float var7 = this.h();
            int var8 = var1 / var6 - 3;
            int var9 = var2 / var6 - 27;
            var8 = ns.d(var8 / var7);
            var9 = ns.d(var9 / var7);
            var8 += var4.bdt();
            var9 += var4.bdu();
            if (this.i.size() > 0) {
               ava var10 = this.i.get(0);
               float var11 = (float)(System.currentTimeMillis() - var10.a().getDate().getTime());
               float var12 = var4.bdG().floatValue() * 1000.0F;
               if (var11 >= 0.0F && var11 <= var12) {
                  var8 = (int)(var8 + var11 / var12 * 9.0F);
               }
            }

            if (var8 < 0 || var9 < 0) {
               var4.kw(null);
               return null;
            } else {
               int var26 = Math.min(this.i(), this.i.size());
               if (var8 > ns.d(this.f() / this.h()) || var9 >= this.f.k.a * var26 + var26 || var9 >= this.g()) {
                  return null;
               } else {
                  int var28 = var9 / this.f.k.a + this.j;
                  if (var28 >= 0 && var28 < this.i.size()) {
                     ava var30 = this.i.get(var28);
                     String var13 = McNames.chatA(this.drawnChatLineToText.get(var30).c());
                     var4.kw(var13);
                     int var14 = 0;
                     var14 += this.f.k.a(var4.a(var30.a().getDate()));

                     for (eu var16 : var30.a()) {
                        if (var16 instanceof fa) {
                           var14 += this.f.k.a(avu.a(((fa)var16).g(), false));
                           if (var14 > var8) {
                              return var16;
                           }
                        }
                     }
                  }

                  return null;
               }
            }
         }
      } finally {
         net.badlion.clientcommon.util.h.cCx = var3;
      }
   }

   public boolean e() {
      return this.f.m instanceof awv;
   }

   public void c(int var1) {
      Iterator var2 = this.i.iterator();

      while (var2.hasNext()) {
         ava var3 = (ava)var2.next();
         if (var3.c() == var1) {
            var2.remove();
            this.drawnChatLineToText.remove(var3);
         }
      }

      var2 = this.h.iterator();

      while (var2.hasNext()) {
         ava var5 = (ava)var2.next();
         if (var5.c() == var1) {
            var2.remove();
            break;
         }
      }
   }

   public int f() {
      return a(this.f.t.F);
   }

   public int g() {
      return b(!this.e() && !db.getInstance().fD().shouldRender() ? this.f.t.G : this.f.t.H);
   }

   public float h() {
      return this.f.t.E;
   }

   public static int a(float var0) {
      short var1 = 320;
      byte var2 = 40;
      return ns.d(var0 * (var1 - var2) + var2);
   }

   public static int b(float var0) {
      short var1 = 180;
      byte var2 = 20;
      return ns.d(var0 * (var1 - var2) + var2);
   }

   public int i() {
      return this.g() / 9;
   }
}
