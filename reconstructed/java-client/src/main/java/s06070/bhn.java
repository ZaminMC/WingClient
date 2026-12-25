package mc;
import com.google.common.collect.Lists;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;
import net.badlion.a.agf;
import net.badlion.a.db;
import net.badlion.client.Wrapper;

public class bhn {
   private final bht a;
   private final ReentrantLock b = new ReentrantLock();
   private final List<Runnable> c = Lists.newArrayList();
   private final bhn.b d;
   private bfg e;
   private bhq f;
   private bhn.a g = bhnANames.a;
   private boolean h;

   public bhn(bht var1, bhn.b var2) {
      this.a = var1;
      this.d = var2;
   }

   public bhn.a a() {
      return this.g;
   }

   public bht b() {
      return this.a;
   }

   public bhq c() {
      return this.f;
   }

   public void a(bhq var1) {
      this.f = var1;
   }

   public bfg d() {
      return this.e;
   }

   public void a(bfg var1) {
      this.e = var1;
   }

   public void a(bhn.a var1) {
      this.b.lock();

      try {
         this.g = var1;
      } finally {
         this.b.unlock();
      }
   }

   public void e() {
      this.b.lock();

      try {
         if (this.d == bhnBNames.a && this.g != bhnANames.d) {
            if (agf.aAa()) {
               this.a.o = false;
            } else {
               this.a.a(!db.getInstance().ft() || !Wrapper.getInstance().getActiveModProfile().getBetterframesConfig().hasChunkBuildOptimizations18());
            }
         }

         this.h = true;
         this.g = bhnANames.d;

         for (Runnable var2 : this.c) {
            var2.run();
         }
      } finally {
         this.b.unlock();
      }
   }

   public void a(Runnable var1) {
      this.b.lock();

      try {
         this.c.add(var1);
         if (this.h) {
            var1.run();
         }
      } finally {
         this.b.unlock();
      }
   }

   public ReentrantLock f() {
      return this.b;
   }

   public bhn.b g() {
      return this.d;
   }

   public boolean h() {
      return this.h;
   }

   public static enum a {
      a,
      b,
      c,
      d;
   }

   public static enum b {
      a,
      b;
   }
}
