package mc;
import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import java.util.List;
import java.util.Set;
import net.badlion.a.WD;
import net.badlion.a.aQh;
import net.badlion.a.db;
import net.badlion.a.yM;
import net.badlion.client.Wrapper;
import net.badlion.clientcommon.util.aP;
import org.lwjgl.input.Keyboard;

public class avb implements Comparable<avb> {
   public static final nm<avb> b = new nm();
   private static final List<avb> a = Lists.newArrayList();
   private static final Set<String> c = Sets.newHashSet();
   private final String d;
   private final int e;
   private final String f;
   private int g;
   private boolean h;
   private int i;
   private WD badlionKeyBinding;

   public static void a(int var0) {
      if (var0 != 0) {
         avb var1 = (avb)b.a(var0);
         if (var1 != null) {
            var1.i++;
         }
      }
   }

   public static void a(int var0, boolean var1) {
      int var2 = yM.TF;
      db.jH.k(var0, var1);
      if (!Keyboard.isRepeatEvent() || var0 < 0) {
         net.badlion.a.fp var3 = new net.badlion.a.fp(var0, var1, aP.bBE(), aP.bBH(), aP.bBF());
         boolean var4 = db.jI.e(var0, var1);
         if (!var4) {
            Wrapper.getInstance().getActiveModProfile().passEvent(var3);
         }

         if (var3.isCancelled() || yM.TF > var2) {
            return;
         }
      }

      if (var0 != 0) {
         avb var5 = (avb)b.a(var0);
         if (var5 != null) {
            var5.h = var1;
         }
      }
   }

   public static void a() {
      for (avb var1 : a) {
         var1.j();
      }
   }

   public static void b() {
      b.c();

      for (avb var1 : a) {
         b.a(var1.g, var1);
      }
   }

   public static Set<String> c() {
      return c;
   }

   public avb(String var1, int var2, String var3) {
      this.d = var1;
      this.g = var2;
      this.e = var2;
      this.f = var3;
      a.add(this);
      b.a(var2, this);
      c.add(var3);
   }

   public static List<avb> getKeybindArray() {
      return a;
   }

   public static nm<avb> getHash() {
      return b;
   }

   public boolean d() {
      return this.h;
   }

   public String e() {
      return this.f;
   }

   public boolean f() {
      if (this.i == 0) {
         return false;
      } else {
         this.i--;
         return true;
      }
   }

   private void j() {
      this.i = 0;
      this.h = false;
   }

   public String g() {
      return this.d;
   }

   public int h() {
      return this.e;
   }

   public int i() {
      return this.g;
   }

   public void b(int var1) {
      this.g = var1;
   }

   public int compareTo(avb var1) {
      int var2 = bnq.a(this.f, new Object[0]).compareTo(bnq.a(var1.f, new Object[0]));
      if (var2 == 0) {
         var2 = bnq.a(this.d, new Object[0]).compareTo(bnq.a(var1.d, new Object[0]));
      }

      return var2;
   }

   public void setPressed(boolean var1) {
      this.h = var1;
   }

   public static void onReplaceRemoveKeyBind(avb var0) {
      a.remove(var0);
      if (b.b(var0.g) && b.a(var0.g) == var0) {
         b.d(var0.g);
      }
   }

   public WD getBadlionKeyBinding() {
      WD var1 = this.badlionKeyBinding;
      return var1 == null ? (this.badlionKeyBinding = new aQh(this)) : var1;
   }
}
