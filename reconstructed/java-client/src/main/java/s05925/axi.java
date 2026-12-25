package mc;
import com.google.common.base.Predicate;
import net.badlion.a.yQ;
import org.lwjgl.input.Keyboard;

public class axi extends axu {
   private final axu a;
   private final bde f;
   private avw g;
   private avw h;
   private avs i;
   private Predicate<String> r = new axi$1(this);

   public axi(axu var1, bde var2) {
      this.a = var1;
      this.f = var2;
   }

   @Override
   public void e() {
      this.h.a();
      this.g.a();
   }

   @Override
   public void b() {
      Keyboard.enableRepeatEvents(true);
      this.n.clear();
      this.n.add(new avs(0, this.l / 2 - 100, this.m / 4 + 96 + 18, bnq.a("addServer.add", new Object[0])));
      this.n.add(new avs(1, this.l / 2 - 100, this.m / 4 + 120 + 18, bnq.a("gui.cancel", new Object[0])));
      this.n.add(this.i = new avs(2, this.l / 2 - 100, this.m / 4 + 72, bnq.a("addServer.resourcePack", new Object[0]) + ": " + this.f.b().a().d()));
      this.h = new avw(0, this.q, this.l / 2 - 100, 66, 200, 20);
      this.h.b(true);
      this.h.a(this.f.a);
      this.g = new avw(1, this.q, this.l / 2 - 100, 106, 200, 20);
      this.g.f(128);
      this.g.a(this.f.b);
      this.g.a(this.r);
      this.n.get(0).l = this.g.b().length() > 0 && this.g.b().split(":").length > 0 && this.h.b().length() > 0;
   }

   @Override
   public void m() {
      Keyboard.enableRepeatEvents(false);
   }

   @Override
   protected void a(avs var1) {
      if (var1.l) {
         if (var1.k == 2) {
            this.f.a(bdeANames.values()[(this.f.b().ordinal() + 1) % bdeANames.values().length]);
            this.i.j = bnq.a("addServer.resourcePack", new Object[0]) + ": " + this.f.b().a().d();
         } else if (var1.k == 1) {
            this.a.a(false, 0);
         } else if (var1.k == 0) {
            this.f.a = this.h.b();
            this.f.b = this.g.b();
            this.a.a(true, 0);
         }
      }
   }

   @Override
   protected void a(char var1, int var2) {
      this.h.a(var1, var2);
      this.g.a(var1, var2);
      if (var2 == 15) {
         this.h.b(!this.h.m());
         this.g.b(!this.g.m());
      }

      if (var2 == 28 || var2 == 156) {
         this.a(this.n.get(0));
      }

      this.n.get(0).l = this.g.b().length() > 0 && this.g.b().split(":").length > 0 && this.h.b().length() > 0;
   }

   @Override
   protected void a(int var1, int var2, int var3) {
      super.a(var1, var2, var3);
      this.g.a(var1, var2, var3);
      this.h.a(var1, var2, var3);
      if (this.h.m() || this.g.m()) {
         yQ.bc(true);
      }
   }

   @Override
   public void a(int var1, int var2, float var3) {
      this.c();
      this.a(this.q, bnq.a("addServer.title", new Object[0]), this.l / 2, 17, 16777215);
      this.c(this.q, bnq.a("addServer.enterName", new Object[0]), this.l / 2 - 100, 53, 10526880);
      this.c(this.q, bnq.a("addServer.enterIp", new Object[0]), this.l / 2 - 100, 94, 10526880);
      this.h.g();
      this.g.g();
      super.a(var1, var2, var3);
   }
}
