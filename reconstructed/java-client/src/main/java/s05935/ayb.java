package mc;
import net.badlion.a.Up;
import net.badlion.a.aPS;

public class ayb extends axu {
   private axu f;
   protected String a = "Video Settings";
   private avh g;
   private awd h;
   private static final avh.a[] i = new avh.a[]{
      avhANames.l, avhANames.f, avhANames.m, avhANames.i, avhANames.h, avhANames.g, avhANames.n, avhANames.d, avhANames.k, avhANames.o, avhANames.v, avhANames.w, avhANames.D, avhANames.P, avhANames.x, avhANames.R
   };
   private avs fullscreenButton = null;
   private final Up fullscreenTooltip = Up.dF("This button is disabled on Mac OS due to graphics driver instability.");

   public ayb(axu var1, avh var2) {
      this.f = var1;
      this.g = var2;
   }

   @Override
   public void b() {
      this.a = bnq.a("options.videoTitle", new Object[0]);
      this.n.clear();
      this.n.add(new avs(200, this.l / 2 - 100, this.m - 27, bnq.a("gui.done", new Object[0])));
      if (!bqs.P) {
         avh.a[] var1 = new avh.a[i.length - 1];
         int var2 = 0;

         for (avh.a var6 : i) {
            if (var6 == avhANames.x) {
               break;
            }

            var1[var2] = var6;
            var2++;
         }

         this.h = new awf(this.j, this.l, this.m, 32, this.m - 32, 25, var1);
      } else {
         this.h = new awf(this.j, this.l, this.m, 32, this.m - 32, 25, i);
      }

      if (ave.a) {
         for (int var7 = 0; var7 < this.h.b(); var7++) {
            awf.a var8 = (awf.a)this.h.b(var7);
            if (var8.b instanceof awe && ((awe)var8.b).c() == avhANames.v) {
               var8.b.l = false;
               this.fullscreenButton = var8.b;
            } else if (var8.c instanceof awe && ((awe)var8.c).c() == avhANames.v) {
               var8.c.l = false;
               this.fullscreenButton = var8.c;
            }
         }
      }
   }

   @Override
   public void k() {
      super.k();
      this.h.p();
   }

   @Override
   protected void a(avs var1) {
      if (var1.l && var1.k == 200) {
         this.j.t.b();
         this.j.a(this.f);
      }
   }

   @Override
   protected void a(int var1, int var2, int var3) {
      int var4 = this.g.aL;
      super.a(var1, var2, var3);
      this.h.b(var1, var2, var3);
      if (this.g.aL != var4) {
         avr var5 = new avr(this.j);
         int var6 = var5.a();
         int var7 = var5.b();
         this.a(this.j, var6, var7);
      }
   }

   @Override
   protected void b(int var1, int var2, int var3) {
      int var4 = this.g.aL;
      super.b(var1, var2, var3);
      this.h.c(var1, var2, var3);
      if (this.g.aL != var4) {
         avr var5 = new avr(this.j);
         int var6 = var5.a();
         int var7 = var5.b();
         this.a(this.j, var6, var7);
      }
   }

   @Override
   public void a(int var1, int var2, float var3) {
      this.c();
      this.h.a(var1, var2, var3);
      this.a(this.q, this.a, this.l / 2, 5, 16777215);
      super.a(var1, var2, var3);
      if (this.fullscreenButton != null && this.fullscreenButton.a()) {
         this.fullscreenTooltip.a(new aPS(this), var1, var2);
      }
   }
}
