package mc;

import mc.adp.a;
import com.google.common.base.Objects;
import com.mojang.authlib.GameProfile;
import net.badlion.a.R;
import net.badlion.a.afn;
import net.badlion.a.cK;
import net.badlion.a.db;
import net.badlion.clientcommon.util.an;
import net.badlion.clientcommon.util.ao;
import org.apache.commons.lang3.mutable.MutableInt;

public class bdc {
   private final GameProfile a;
   private a b;
   private int c;
   private boolean d = false;
   private jy e;
   private jy f;
   private String g;
   private eu h;
   private int i = 0;
   private int j = 0;
   private long k = 0L;
   private long l = 0L;
   private long m = 0L;
   public final MutableInt renderStringId = new MutableInt(-1);
   public final MutableInt renderStringIdPing = new MutableInt(-1);
   private final an displayNameCache = new an();
   private final ao cache = cK.eP();
   private String rawName;

   public bdc(GameProfile var1) {
      this.a = var1;
   }

   public bdc(gz.b var1) {
      this.a = var1.a();
      this.b = var1.c();
      this.c = var1.b();
      this.h = var1.d();
      this.cache.set(this.h);
   }

   public GameProfile a() {
      return this.a;
   }

   public a b() {
      return this.b;
   }

   public int c() {
      return this.c;
   }

   static jy a(bdc var0, jy var1) {
      var0.e = var1;
      return var1;
   }

   static String a(bdc var0, String var1) {
      var0.g = var1;
      return var1;
   }

   static String a(bdc var0) {
      return var0.g;
   }

   static jy b(bdc var0, jy var1) {
      var0.f = var1;
      return var1;
   }

   protected void a(a var1) {
      this.b = var1;
   }

   protected void a(int var1) {
      this.c = var1;
   }

   public boolean e() {
      return this.e != null;
   }

   public String f() {
      String var1 = R.getPlayerSkinType(this.a.getId());
      if (var1 != null) {
         return var1;
      } else {
         return this.g == null ? bmz.b(this.a.getId()) : this.g;
      }
   }

   public jy g() {
      this.j();
      jy var1 = R.getPlayerSkin(this.a.getId());
      return var1 != null ? var1 : (jy)Objects.firstNonNull(this.e, bmz.a(this.a.getId()));
   }

   public jy h() {
      jy var1 = R.getPlayerLocationCape(this.a.getId());
      if (var1 != null) {
         return var1;
      } else {
         if (this.f == null) {
            this.j();
         }

         return this.f;
      }
   }

   public aul i() {
      return ave.A().f.Z().h(this.a().getName());
   }

   protected void j() {
      synchronized (this) {
         if (!this.d) {
            this.d = true;
            db.getInstance().eY().J(this.a.getId());
            ave.A().ab().a(this.a, new bdc$1(this), true);
         }
      }
   }

   public void a(eu var1) {
      this.h = var1;
      this.cache.set(var1);
   }

   public eu k() {
      return this.h;
   }

   public int l() {
      return this.i;
   }

   public void b(int var1) {
      this.i = var1;
   }

   public int m() {
      return this.j;
   }

   public void c(int var1) {
      this.j = var1;
   }

   public long n() {
      return this.k;
   }

   public void a(long var1) {
      this.k = var1;
   }

   public long o() {
      return this.l;
   }

   public void b(long var1) {
      this.l = var1;
   }

   public long p() {
      return this.m;
   }

   public void c(long var1) {
      this.m = var1;
   }

   public String getPlayerName() {
      ao var1 = this.cache;
      if (var1.bBi()) {
         this.displayNameCache.invalidate();
      }

      eu var2 = (eu)var1.bBg();
      if (var2 != null) {
         return var1.bBk();
      } else {
         an var3 = this.displayNameCache;
         aul var4 = this.i();
         String var5;
         String var6;
         if (var4 == null) {
            var5 = null;
            var6 = null;
         } else {
            var5 = var4.e();
            var6 = var4.f();
         }

         if (var3.a(var4, var5, var6)) {
            this.rawName = afn.nickManager.apply(aul.a(var4, this.a().getName()));
         }

         return this.rawName;
      }
   }
}
