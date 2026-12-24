package mc;
import com.google.common.collect.ComparisonChain;
import com.google.common.collect.Ordering;
import com.mojang.authlib.GameProfile;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.regex.Matcher;
import net.badlion.a.KN;
import net.badlion.a.MT;
import net.badlion.a.WY;
import net.badlion.a.aCN;
import net.badlion.a.aPp;
import net.badlion.a.abF;
import net.badlion.a.ais;
import net.badlion.a.db;
import net.badlion.a.dt;
import net.badlion.a.gI;
import net.badlion.client.Wrapper;
import net.badlion.clientcommon.mods.render.cJ;
import net.badlion.clientcommon.util.W;
import net.badlion.clientcommon.util.aF;
import net.badlion.clientcommon.util.bk;
import net.badlion.clientcommon.util.h;

public class awh extends avp {
   public static final Ordering<bdc> a = Ordering.from(new a());
   private final ave f;
   private final avo g;
   public eu h;
   public eu i;
   private HashMap<UUID, aPp> playerInfoCache = new HashMap<>();
   private List<bdc> previousEntries;
   private long j;
   private boolean k;

   public awh(ave var1, avo var2) {
      this.f = var1;
      this.g = var2;
   }

   public String a(bdc var1) {
      return var1.getPlayerName();
   }

   public void a(boolean var1) {
      if (var1 && !this.k) {
         this.j = ave.J();
      }

      if (!this.k) {
         db.getInstance().eY().bsf();
         if (var1) {
            this.playerInfoCache.clear();
         }
      }

      this.k = var1;
   }

   public void a(int var1, auo var2, auk var3) {
      if (!ais.bhB.apN()) {
         bcy var4 = this.f.h.a;
         List<bdc> var5 = a.sortedCopy(var4.d());
         int var6 = 0;
         int var7 = 0;
         abF var8 = Wrapper.getInstance().getActiveModProfile().getPlayerList();
         KN var9 = db.customFontManager;
         abF.b var10 = var8.arS();
         boolean var11 = var8.arR();
         boolean var12 = db.getInstance().eY().bse();
         Iterator var13 = var5.iterator();
         bdc var14 = null;

         while (var13.hasNext()) {
            bdc var15 = (bdc)var13.next();
            if (var8.arX() && !var8.g(var15.a().getId(), this.a(var15))) {
               var13.remove();
            } else if (var8.arH() && ave.A().h.aK().equals(var15.a().getId())) {
               var14 = var15;
            }
         }

         if (var14 != null) {
            var5.remove(var14);
            var5.add(0, var14);
         }

         for (bdc var16 : var5) {
            int var17 = var8.arJ() ? (int)((int)var9.a(MT.OPEN_SANS_SEMIBOLD, 32.0F, this.a(var16)) * 0.25F) : this.f.k.a(this.a(var16));
            var6 = Math.max(var6, var17);
            if (var3 != null && !AuuNames.isB(var3.e())) {
               String var18 = " " + var2.c(var16.a().getName(), var3).c();
               var17 = var8.arJ() ? (int)((int)var9.a(MT.OPEN_SANS_SEMIBOLD, 32.0F, var18) * 0.25F) : this.f.k.a(var18);
               var7 = Math.max(var7, var17);
            }
         }

         if (!var5.equals(this.previousEntries)) {
            this.playerInfoCache.clear();
         }

         if (this.previousEntries != null) {
            this.previousEntries.clear();
         }

         this.previousEntries = var5;
         var5 = var5.subList(0, Math.min(var5.size(), 80));
         int var46 = var5.size();
         int var47 = var46;

         int var49;
         for (var49 = 1; var47 > 20; var47 = (var46 + var49 - 1) / var49) {
            var49++;
         }

         boolean var50 = this.f.E() || this.f.u().a().f();
         int var19;
         if (var3 != null) {
            if (AuuNames.isB(var3.e())) {
               var19 = 90;
            } else {
               var19 = var7;
            }
         } else {
            var19 = 0;
         }

         if (var8.arI() != abF.a.AUTO) {
            var1 = ave.A().d / var8.arI().getScaleFactor();
            float var20 = 1.0F / new avr(ave.A()).e() * var8.arI().getScaleFactor();
            aF.glPushMatrix();
            aF.glScalef(var20, var20, 1.0F);
         }

         int var51 = Math.min(var49 * ((var50 ? 9 : 0) + var6 + var19 + 13), var1 - 50) / var49 + (var12 ? (var10 == abF.b.BEFORE_PING ? 9 : 12) : 0);
         int var21 = var1 / 2 - (var51 * var49 + (var49 - 1) * 5) / 2;
         int var22 = 10;
         int var23 = var51 * var49 + (var49 - 1) * 5;
         List<String> var24 = null;
         List<String> var25 = null;
         if (this.i != null) {
            var24 = this.f.k.c(this.i.d(), var1 - 50);

            for (String var27 : var24) {
               var23 = (int)Math.max((float)var23, var8.arJ() ? var9.a(MT.OPEN_SANS_SEMIBOLD, 32.0F, var27) * 0.25F : this.f.k.a(var27));
            }
         }

         if (this.h != null) {
            var25 = this.f.k.c(this.h.d(), var1 - 50);

            for (String var55 : var25) {
               var23 = (int)Math.max((float)var23, var8.arJ() ? var9.a(MT.OPEN_SANS_SEMIBOLD, 32.0F, var55) * 0.25F : this.f.k.a(var55));
            }
         }

         int var54 = var22;
         if (var24 != null && !var8.arL()) {
            if (var8.asa()) {
               gI.b(
                  var1 / 2 - var23 / 2 - 1,
                  var22 - 1,
                  var1 / 2 + var23 / 2 + 1,
                  var22 + var24.size() * (var8.arJ() ? 8 : this.f.k.a),
                  4.0F,
                  0.0F,
                  4.0F,
                  0.0F,
                  var8.arC()
               );
               db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
            } else {
               a(var1 / 2 - var23 / 2 - 1, var22 - 1, var1 / 2 + var23 / 2 + 1, var22 + var24.size() * (var8.arJ() ? 8 : this.f.k.a), var8.arB());
            }

            for (String var28 : var24) {
               if (var8.arJ()) {
                  int var29 = (int)((int)db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, 32.0F, var28) * 0.25F);
                  aF.glPushMatrix();
                  aF.glTranslated(var1 / 2 - var29 / 2, var22 - 2.0F, 0.0);
                  aF.glScalef(0.25F, 0.25F, 1.0F);
                  db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, 0.0F, 0.0F, 32.0F, var28, aCN.afV, var8.arV());
                  aF.glPopMatrix();
               } else {
                  int var63 = this.f.k.a(var28);
                  this.f.k.a(var28, var1 / 2 - var63 / 2, var22, -1, var8.arV());
               }

               var22 += var8.arJ() ? 8 : this.f.k.a;
            }

            var22++;
         }

         if (var8.isEnabled() && var8.arD().isEnabled()) {
            int var57 = var8.arE().intValue();
            int var60 = var25 != null && !var8.arM() ? var25.size() * this.f.k.a : 0;
            db.iY.e(var1 / 2 - var23 / 2 - 2.0F, var54 - 2.0F, var1 / 2 + var23 / 2 + 2.0F, var22 + var47 * 9 + 2.0F + var60, var57 / 10.0F, var8.arD());
         }

         if (var8.r(var1 / 2 - var23 / 2 - 1, var22 - 1, var1 / 2 + var23 / 2 + 1, var22 + var47 * 9)) {
            a(var1 / 2 - var23 / 2 - 1, var22 - 1, var1 / 2 + var23 / 2 + 1, var22 + var47 * 9, var8.arB());
         }

         for (int var58 = 0; var58 < var46; var58++) {
            int var61 = var58 / var47;
            int var64 = var58 % var47;
            int var30 = var21 + var61 * var51 + var61 * 5;
            int var31 = var22 + var64 * 9;
            UUID var32 = var58 < var5.size() ? ((bdc)var5.get(var58)).a().getId() : null;
            boolean var33 = var8.arY() && ave.A().h.aK().equals(var32);
            if (!var8.arG() || var33) {
               a(var30, var31, var30 + var51, var31 + 8, var33 ? var8.arZ() : var8.arF());
            }

            bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
            bfl.d();
            bfl.l();
            bfl.a(770, 771, 1, 0);
            if (var58 < var5.size()) {
               bdc var34 = (bdc)var5.get(var58);
               boolean var35 = false;
               if (var11 && var10 != abF.b.BEFORE_PING) {
                  var35 = this.renderBadlionIcon(var34, var30, var31);
                  if (var10 == abF.b.BEFORE_HEAD || var10 == abF.b.BEFORE_HEAD_COMPACT && var35) {
                     var30 += 9;
                  }
               }

               String var36 = this.a(var34);
               GameProfile var37 = var34.a();
               if (var50 && !var8.arN()) {
                  wn var38 = this.f.f.b(var37.getId());
                  boolean var39 = var38 != null && var38.a(wo.a) && (var37.getName().equals("Dinnerbone") || var37.getName().equals("Grumm"));
                  this.f.P().a(var34.g());
                  int var40 = 8 + (var39 ? 8 : 0);
                  int var41 = 8 * (var39 ? -1 : 1);
                  avp.a(var30, var31, 8.0F, var40, 8, var41, 8, 8, 64.0F, 64.0F);
                  if (var38 != null && var38.a(wo.g)) {
                     int var42 = 8 + (var39 ? 8 : 0);
                     int var43 = 8 * (var39 ? -1 : 1);
                     avp.a(var30, var31, 40.0F, var42, 8, var43, 8, 8, 64.0F, 64.0F);
                  }

                  var30 += 9;
               }

               var36 = var8.fr(var36);
               if (var34.b() == adp.a.e) {
                  var36 = ANames.uEnum() + var36;
                  if (var8.arJ()) {
                     aF.glPushMatrix();
                     aF.glTranslated(var30, var31 - 1.0F, 0.0);
                     aF.glScalef(0.25F, 0.25F, 1.0F);
                     db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, 0.0F, 0.0F, 32.0F, var36, aCN.afV, var8.arT());
                     aF.glPopMatrix();
                  } else if (db.jn.Mm()) {
                     db.jn.a(bk.b.POST_HUD, var34.renderStringId, var36, var30, var31, -1862270977, var8.arT());
                  } else {
                     this.f.k.a(var36, var30, var31, -1862270977, var8.arT());
                  }
               } else if (var8.arJ()) {
                  aF.glPushMatrix();
                  aF.glTranslated(var30, var31 - 1.0F, 0.0);
                  aF.glScalef(0.25F, 0.25F, 1.0F);
                  db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, 0.0F, 0.0F, 32.0F, var36, aCN.afV, var8.arT());
                  aF.glPopMatrix();
               } else if (db.jn.Mm()) {
                  db.jn.a(bk.b.POST_HUD, var34.renderStringId, var36, var30, var31, -1, var8.arT());
               } else {
                  this.f.k.a(var36, var30, var31, -1, var8.arT());
               }

               if (var11 && !var35 && var10 == abF.b.BEFORE_HEAD_COMPACT || var8.arN()) {
                  var30 += 9;
               }

               if (var3 != null && var34.b() != adp.a.e) {
                  int var69 = var30 + var6 + 1;
                  int var71 = var69 + var19;
                  if (var71 - var69 > 5) {
                     this.a(var3, var31, var37.getName(), var69, var71, var34);
                  }
               }

               byte var70 = 0;
               if (var50) {
                  var70 += 9;
               }

               if (var10 == abF.b.BEFORE_HEAD || var10 == abF.b.BEFORE_HEAD_COMPACT) {
                  var70 += 9;
               }

               this.a(var51, var30 - var70, var31, var34);
            }
         }

         if (var25 != null && !var8.arM()) {
            var22 = var22 + var47 * 9 + 1;
            if (var8.asa()) {
               gI.b(
                  var1 / 2 - var23 / 2 - 1, var22 - 1, var1 / 2 + var23 / 2 + 1, var22 + var25.size() * this.f.k.a, 0.0F, 4.0F, 0.0F, 4.0F, new aCN(var8.arB())
               );
               db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
            } else {
               a(var1 / 2 - var23 / 2 - 1, var22 - 1, var1 / 2 + var23 / 2 + 1, var22 + var25.size() * this.f.k.a, var8.arB());
            }

            for (String var62 : var25) {
               if (var8.arJ()) {
                  int var65 = (int)((int)db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, 32.0F, var62) * 0.25F);
                  aF.glPushMatrix();
                  aF.glTranslated(var1 / 2 - var65 / 2, var22 - 2.0F, 0.0);
                  aF.glScalef(0.25F, 0.25F, 1.0F);
                  db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, 0.0F, 0.0F, 32.0F, var62, aCN.afV, var8.arV());
                  aF.glPopMatrix();
               } else {
                  int var66 = this.f.k.a(var62);
                  this.f.k.a(var62, var1 / 2 - var66 / 2, var22, -1, var8.arV());
               }

               var22 += var8.arJ() ? 8 : this.f.k.a;
            }
         }

         if (var8.arI() != abF.a.AUTO) {
            aF.glPopMatrix();
         }
      }
   }

   protected void a(int var1, int var2, int var3, bdc var4) {
      abF var5 = Wrapper.getInstance().getActiveModProfile().getPlayerList();
      abF.b var6 = var5.arS();
      avn var7 = ave.A().k;
      boolean var8 = db.jn.Mm();
      if (var5.arO()) {
         dt.w("tab-draw-ping-string");
         int var13 = var4.c();
         String var15;
         if (var5.arQ()) {
            var15 = var13 < 0 ? "§cN/A" : (var13 < 150 ? "§a" + var13 : (var13 < 300 ? "§2" + var13 : "§c" + var13));
         } else {
            var15 = var13 < 0 ? "§cN/A" : "§f" + var13;
         }

         int var11 = (int)(11.0F - (var5.arJ() ? db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, 24.0F, var15) * 0.25F : var7.a(var15)));
         var11 /= 2;
         if (!var5.arP()) {
            if (var5.arJ()) {
               aF.glPushMatrix();
               aF.glTranslated(var2 + var1 - 11 + var11, var3, 0.0);
               aF.glScalef(0.25F, 0.25F, 1.0F);
               db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, 0.0F, 0.0F, 24.0F, var15, aCN.afV, var5.arU());
               aF.glPopMatrix();
            } else {
               aF.glPushMatrix();
               aF.glScalef(0.7F, 0.7F, 1.0F);
               if (var8) {
                  db.jn
                     .a(
                        bk.b.POST_HUD,
                        var4.renderStringIdPing,
                        var15,
                        (int)((var2 + var1 - 11 + var11 + 1) * 1.4285715F),
                        (int)(var3 * 1.0F / 0.7F + 2.0F),
                        aCN.afV,
                        var5.arU()
                     );
               } else {
                  var7.a(var15, (var2 + var1 - 11 + var11 + 1) * 1.4285715F, var3 * 1.0F / 0.7F + 2.0F, -1, var5.arU());
               }

               aF.glPopMatrix();
            }
         }

         dt.x("tab-draw-ping-string");
         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
         bfl.l();
         if (var6 == abF.b.BEFORE_PING && var5.arR()) {
            if (!var5.arP()) {
               if (var13 < 100) {
                  var11 = 11 - db.badlionFontRenderer.a("999", 8.0F, TitleNames.title());
                  var11 /= 2;
               }
            } else {
               var11 = 11;
            }

            this.renderBadlionIcon(var4, var2 + var1 - 19 + var11, var3);
         }
      } else {
         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
         this.e += 100.0F;
         if (!var5.arP()) {
            if (var5.arQ()) {
               int var9 = var4.c();
               if (var9 < 0) {
                  W.bindHexColorRGBA(-65536);
               } else if (var9 < 150) {
                  W.bindHexColorRGBA(-16711936);
               } else if (var9 < 300) {
                  W.bindHexColorRGBA(-256);
               } else {
                  W.bindHexColorRGBA(-65536);
               }

               db.minecraft.UM().q(cJ.cep);
            } else {
               this.f.P().a(d);
            }

            byte var12 = 0;
            byte var10 = 0;
            if (var4.c() < 0) {
               var10 = 5;
            } else if (var4.c() < 150) {
               var10 = 0;
            } else if (var4.c() < 300) {
               var10 = 1;
            } else if (var4.c() < 600) {
               var10 = 2;
            } else if (var4.c() < 1000) {
               var10 = 3;
            } else {
               var10 = 4;
            }

            if (var5.arQ()) {
               db.iY.b(var2 + var1 - 11, var3, var12 * 10, var10 * 8, 10, 8, 10.0F, 40.0F);
            } else {
               this.b(var2 + var1 - 11, var3, 0 + var12 * 10, 176 + var10 * 8, 10, 8);
            }
         }

         if (var6 == abF.b.BEFORE_PING && Wrapper.getInstance().getActiveModProfile().getPlayerList().arR()) {
            this.renderBadlionIcon(var4, var2 + var1 - (var5.arP() ? 8 : 19), var3);
         }

         this.e -= 100.0F;
      }
   }

   private boolean renderBadlionIcon(bdc var1, int var2, int var3) {
      return db.getInstance().eY().a(this.getBlcPlayerInfo(var1), var2, var3);
   }

   private aPp getBlcPlayerInfo(bdc var1) {
      aPp var2 = this.playerInfoCache.get(var1.a().getId());
      if (var2 != null) {
         return var2;
      } else {
         if (var1.a().getId().version() != 4) {
            String var3 = WY.stripColorCodesIncludingInvalid(this.a(var1));
            String[] var4 = var3.split(" ");

            for (String var8 : var4) {
               Matcher var9 = ais.TD.matcher(var8);
               if (var9.matches()) {
                  UUID var10 = ave.A().f.getPlayerUUIDByName(var8);
                  if (var10 != null) {
                     var2 = new aPp(new bdc(new GameProfile(var10, var8)));
                  }
                  break;
               }
            }
         } else {
            var2 = new aPp(var1);
         }

         this.playerInfoCache.put(var1.a().getId(), var2);
         return var2;
      }
   }

   private void a(auk var1, int var2, String var3, int var4, int var5, bdc var6) {
      int var7 = var1.a().c(var3, var1).c();
      if (var1.e() == AuuNames.rb()) {
         this.f.P().a(d);
         if (this.j == var6.p()) {
            if (var7 < var6.l()) {
               var6.a(ave.J());
               var6.b((long)(this.g.e() + 20));
            } else if (var7 > var6.l()) {
               var6.a(ave.J());
               var6.b((long)(this.g.e() + 10));
            }
         }

         if (ave.J() - var6.n() > 1000L || this.j != var6.p()) {
            var6.b(var7);
            var6.c(var7);
            var6.a(ave.J());
         }

         var6.c(this.j);
         var6.b(var7);
         int var8 = ns.f(Math.max(var7, var6.m()) / 2.0F);
         int var9 = Math.max(ns.f(var7 / 2), Math.max(ns.f(var6.m() / 2), 10));
         boolean var10 = var6.o() > this.g.e() && (var6.o() - this.g.e()) / 3L % 2L == 1L;
         if (var8 > 0) {
            float var11 = Math.min((float)(var5 - var4 - 4) / var9, 9.0F);
            if (var11 > 3.0F) {
               for (int var12 = var8; var12 < var9; var12++) {
                  this.a(var4 + var12 * var11, var2, var10 ? 25 : 16, 0, 9, 9);
               }

               for (int var18 = 0; var18 < var8; var18++) {
                  this.a(var4 + var18 * var11, var2, var10 ? 25 : 16, 0, 9, 9);
                  if (var10) {
                     if (var18 * 2 + 1 < var6.m()) {
                        this.a(var4 + var18 * var11, var2, 70, 0, 9, 9);
                     }

                     if (var18 * 2 + 1 == var6.m()) {
                        this.a(var4 + var18 * var11, var2, 79, 0, 9, 9);
                     }
                  }

                  if (var18 * 2 + 1 < var7) {
                     this.a(var4 + var18 * var11, var2, var18 >= 10 ? 160 : 52, 0, 9, 9);
                  }

                  if (var18 * 2 + 1 == var7) {
                     this.a(var4 + var18 * var11, var2, var18 >= 10 ? 169 : 61, 0, 9, 9);
                  }
               }
            } else {
               float var19 = ns.a(var7 / 20.0F, 0.0F, 1.0F);
               int var13 = (int)((1.0F - var19) * 255.0F) << 16 | (int)(var19 * 255.0F) << 8;
               String var14 = "" + var7 / 2.0F;
               boolean var15 = Wrapper.getInstance().getActiveModProfile().getPlayerList().arJ();
               KN var16 = db.customFontManager;
               if (var5 - (var15 ? var16.a(MT.OPEN_SANS_SEMIBOLD, 32.0F, var14 + "hp") * 0.25F : this.f.k.a(var14 + "hp")) >= var4) {
                  var14 = var14 + "hp";
               }

               if (var15) {
                  aF.glPushMatrix();
                  aF.glTranslatef((var5 + var4) / 2 - var16.a(MT.OPEN_SANS_SEMIBOLD, 32.0F, var14 + "hp") * 0.25F / 2.0F, var2, 0.0F);
                  aF.glScalef(0.25F, 0.25F, 1.0F);
                  var16.a(MT.OPEN_SANS_SEMIBOLD, 0.0F, 0.0F, 32.0F, var14, new aCN(var13), Wrapper.getInstance().getActiveModProfile().getPlayerList().arT());
                  aF.glPopMatrix();
               } else {
                  this.f.k.a(var14, (var5 + var4) / 2 - this.f.k.a(var14) / 2, var2, var13, Wrapper.getInstance().getActiveModProfile().getPlayerList().arT());
               }
            }
         }
      } else {
         String var17 = ANames.oEnum() + "" + var7;
         if (Wrapper.getInstance().getActiveModProfile().getPlayerList().arJ()) {
            aF.glPushMatrix();
            aF.glTranslatef(var5 - db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, 32.0F, var17) * 0.25F, var2 - 0.5F, 0.0F);
            aF.glScalef(0.25F, 0.25F, 1.0F);
            db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, 0.0F, 0.0F, 32.0F, var17, aCN.afV, Wrapper.getInstance().getActiveModProfile().getPlayerList().arT());
            aF.glPopMatrix();
         } else {
            this.f.k.a(var17, var5 - this.f.k.a(var17), var2, 16777215, Wrapper.getInstance().getActiveModProfile().getPlayerList().arT());
         }
      }
   }

   public void a(eu var1) {
      this.h = var1;
   }

   public void b(eu var1) {
      this.i = var1;
   }

   public void a() {
      this.i = null;
      this.h = null;
   }

   static class a implements Comparator<bdc> {
      a() {
      }

      public int compare(bdc var1, bdc var2) {
         aul var3 = var1.i();
         aul var4 = var2.i();
         return ComparisonChain.start()
            .compareTrueFirst(var1.b() != adp.a.e, var2.b() != adp.a.e)
            .compare(var3 != null ? var3.b() : "", var4 != null ? var4.b() : "")
            .compare(var1.a().getName(), var2.a().getName())
            .result();
      }
   }
}
