package mc;
import com.google.common.collect.Maps;
import java.util.Map;

public class avq {
   private static final jy a = new jy("textures/map/map_icons.png");
   private final bmj b;
   private final Map<String, avq.a> c = Maps.newHashMap();

   public avq(bmj var1) {
      this.b = var1;
   }

   public void a(atg var1) {
      this.b(var1).a();
   }

   public void a(atg var1, boolean var2) {
      this.b(var1).a(var2);
   }

   public avq.a b(atg var1) {
      avq.a var2 = this.c.get(var1.a);
      if (var2 == null) {
         var2 = new avq.a(var1, null);
         this.c.put(var1.a, var2);
      }

      return var2;
   }

   public void a() {
      for (avq.a var2 : this.c.values()) {
         this.b.c(var2.d);
      }

      this.c.clear();
   }

   public class a {
      private final atg b;
      private final blz c;
      public final jy d;
      private final int[] e;

      private a(atg var2) {
         this.b = var2;
         this.c = new blz(128, 128);
         this.e = this.c.e();
         this.d = avq.this.b.a("map/" + var2.a, this.c);

         for (int var3 = 0; var3 < this.e.length; var3++) {
            this.e[var3] = 0;
         }
      }

      a( atg v0,  avq$1 v1) {
         this(v0);
      }

      private void a() {
         for (int var1 = 0; var1 < 16384; var1++) {
            int var2 = this.b.f[var1] & 255;
            if (var2 / 4 == 0) {
               this.e[var1] = (var1 + var1 / 128 & 1) * 8 + 16 << 24;
            } else {
               this.e[var1] = arn.a[var2 / 4].a(var2 & 3);
            }
         }

         this.c.d();
      }

      private void a(boolean var1) {
         byte var2 = 0;
         byte var3 = 0;
         bfx var4 = bfx.a();
         bfd var5 = var4.c();
         float var6 = 0.0F;
         avq.this.b.a(this.d);
         bfl.l();
         bfl.a(1, 771, 0, 1);
         bfl.c();
         var5.a(7, bms.g);
         var5.b((double)(var2 + 0 + var6), (double)(var3 + 128 - var6), -0.01F).a(0.0, 1.0).d();
         var5.b((double)(var2 + 128 - var6), (double)(var3 + 128 - var6), -0.01F).a(1.0, 1.0).d();
         var5.b((double)(var2 + 128 - var6), (double)(var3 + 0 + var6), -0.01F).a(1.0, 0.0).d();
         var5.b((double)(var2 + 0 + var6), (double)(var3 + 0 + var6), -0.01F).a(0.0, 0.0).d();
         var4.b();
         bfl.d();
         bfl.k();
         avq.this.b.a(avq.a);
         int var7 = 0;

         for (atf var9 : this.b.h.values()) {
            if (!var1 || var9.a() == 1) {
               bfl.E();
               bfl.b(var2 + var9.b() / 2.0F + 64.0F, var3 + var9.c() / 2.0F + 64.0F, -0.02F);
               bfl.b(var9.d() * 360 / 16.0F, 0.0F, 0.0F, 1.0F);
               bfl.a(4.0F, 4.0F, 3.0F);
               bfl.b(-0.125F, 0.125F, 0.0F);
               byte var10 = var9.a();
               float var11 = (var10 % 4 + 0) / 4.0F;
               float var12 = (var10 / 4 + 0) / 4.0F;
               float var13 = (var10 % 4 + 1) / 4.0F;
               float var14 = (var10 / 4 + 1) / 4.0F;
               var5.a(7, bms.g);
               float var15 = -0.001F;
               var5.b(-1.0, 1.0, (double)(var7 * -0.001F)).a((double)var11, (double)var12).d();
               var5.b(1.0, 1.0, (double)(var7 * -0.001F)).a((double)var13, (double)var12).d();
               var5.b(1.0, -1.0, (double)(var7 * -0.001F)).a((double)var13, (double)var14).d();
               var5.b(-1.0, -1.0, (double)(var7 * -0.001F)).a((double)var11, (double)var14).d();
               var4.b();
               bfl.F();
               var7++;
            }
         }

         bfl.E();
         bfl.b(0.0F, 0.0F, -0.04F);
         bfl.a(1.0F, 1.0F, 1.0F);
         bfl.F();
      }
   }
}
