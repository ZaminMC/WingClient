package mc;
import com.google.common.base.Predicate;
import com.google.common.collect.Iterators;
import com.google.common.collect.Maps;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;

public enum cq implements nw {
   a(0, 1, -1, "down", CqNamesB.rb(), CqNames.rb(), new df(0, -1, 0)),
   b(1, 0, -1, "up", CqNamesB.ra(), CqNames.rb(), new df(0, 1, 0)),
   c(2, 3, 2, "north", CqNamesB.rb(), CqNames.rc(), new df(0, 0, -1)),
   d(3, 2, 0, "south", CqNamesB.ra(), CqNames.rc(), new df(0, 0, 1)),
   e(4, 5, 1, "west", CqNamesB.rb(), CqNames.ra(), new df(-1, 0, 0)),
   f(5, 4, 3, "east", CqNamesB.ra(), CqNames.ra(), new df(1, 0, 0));

   private final int g;
   private final int h;
   private final int i;
   private final String j;
   private final cq.a k;
   private final cq.b l;
   private final df m;
   public static final cq[] n = new cq[6];
   private static final cq[] o = new cq[4];
   private static final Map<String, cq> p = Maps.newHashMap();

   private cq(int var3, int var4, int var5, String var6, cq.b var7, cq.a var8, df var9) {
      this.g = var3;
      this.i = var5;
      this.h = var4;
      this.j = var6;
      this.k = var8;
      this.l = var7;
      this.m = var9;
   }

   public int a() {
      return this.g;
   }

   public int b() {
      return this.i;
   }

   public cq.b c() {
      return this.l;
   }

   public cq d() {
      return a(this.h);
   }

   public cq a(cq.a var1) {
      switch (var1) {
         case a:
            if (this != e && this != f) {
               return this.n();
            }

            return this;
         case b:
            if (this != b && this != a) {
               return this.e();
            }

            return this;
         case c:
            if (this != c && this != d) {
               return this.p();
            }

            return this;
         default:
            throw new IllegalStateException("Unable to get CW facing for axis " + var1);
      }
   }

   public cq e() {
      switch (this) {
         case c:
            return f;
         case f:
            return d;
         case d:
            return e;
         case e:
            return c;
         default:
            throw new IllegalStateException("Unable to get Y-rotated facing of " + this);
      }
   }

   private cq n() {
      switch (this) {
         case c:
            return a;
         case f:
         case e:
         default:
            throw new IllegalStateException("Unable to get X-rotated facing of " + this);
         case d:
            return b;
         case b:
            return c;
         case a:
            return d;
      }
   }

   private cq p() {
      switch (this) {
         case f:
            return a;
         case d:
         default:
            throw new IllegalStateException("Unable to get Z-rotated facing of " + this);
         case e:
            return b;
         case b:
            return f;
         case a:
            return e;
      }
   }

   public cq f() {
      switch (this) {
         case c:
            return e;
         case f:
            return c;
         case d:
            return f;
         case e:
            return d;
         default:
            throw new IllegalStateException("Unable to get CCW facing of " + this);
      }
   }

   public int g() {
      return this.k == CqNames.ra() ? this.l.a() : 0;
   }

   public int h() {
      return this.k == CqNames.rb() ? this.l.a() : 0;
   }

   public int i() {
      return this.k == CqNames.rc() ? this.l.a() : 0;
   }

   public String j() {
      return this.j;
   }

   public cq.a k() {
      return this.k;
   }

   public static cq a(String var0) {
      return var0 == null ? null : p.get(var0.toLowerCase());
   }

   public static cq a(int var0) {
      return n[ns.a(var0 % n.length)];
   }

   public static cq b(int var0) {
      return o[ns.a(var0 % o.length)];
   }

   public static cq a(double var0) {
      return b(ns.c(var0 / 90.0 + 0.5) & 3);
   }

   public static cq a(Random var0) {
      return values()[var0.nextInt(values().length)];
   }

   public static cq a(float var0, float var1, float var2) {
      cq var3 = c;
      float var4 = Float.MIN_VALUE;

      for (cq var8 : values()) {
         float var9 = var0 * var8.m.n() + var1 * var8.m.o() + var2 * var8.m.p();
         if (var9 > var4) {
            var4 = var9;
            var3 = var8;
         }
      }

      return var3;
   }

   @Override
   public String toString() {
      return this.j;
   }

   public String l() {
      return this.j;
   }

   public static cq a(cq.b var0, cq.a var1) {
      for (cq var5 : values()) {
         if (var5.c() == var0 && var5.k() == var1) {
            return var5;
         }
      }

      throw new IllegalArgumentException("No such direction: " + var0 + " " + var1);
   }

   public df m() {
      return this.m;
   }

   static {
      for (cq var3 : values()) {
         n[var3.g] = var3;
         if (var3.k().c()) {
            o[var3.i] = var3;
         }

         p.put(var3.j().toLowerCase(), var3);
      }
   }

   public static enum a implements Predicate<cq>, nw {
      a("x", CqNamesC.ra()),
      b("y", CqNamesC.rb()),
      c("z", CqNamesC.ra());

      private static final Map<String, cq.a> d = Maps.newHashMap();
      private final String e;
      private final cq.c f;

      private a(String var3, cq.c var4) {
         this.e = var3;
         this.f = var4;
      }

      public static cq.a a(String var0) {
         return var0 == null ? null : d.get(var0.toLowerCase());
      }

      public String a() {
         return this.e;
      }

      public boolean b() {
         return this.f == CqNamesC.cb();
      }

      public boolean c() {
         return this.f == CqNamesC.ca();
      }

      @Override
      public String toString() {
         return this.e;
      }

      public boolean apply(cq var1) {
         return var1 != null && var1.k() == this;
      }

      public cq.c d() {
         return this.f;
      }

      public String l() {
         return this.e;
      }

      static {
         for (cq.a var3 : values()) {
            d.put(var3.a().toLowerCase(), var3);
         }
      }
   }

   public static enum b {
      a(1, "Towards positive"),
      b(-1, "Towards negative");

      private final int c;
      private final String d;

      private b(int var3, String var4) {
         this.c = var3;
         this.d = var4;
      }

      public int a() {
         return this.c;
      }

      @Override
      public String toString() {
         return this.d;
      }
   }

   public static enum c implements Predicate<cq>, Iterable<cq> {
      a,
      b;

      public cq[] a() {
         switch (this) {
            case a:
               return new cq[]{cq.c, cq.f, cq.d, cq.e};
            case b:
               return new cq[]{cq.b, cq.a};
            default:
               throw new Error("Someone's been tampering with the universe!");
         }
      }

      public cq a(Random var1) {
         cq[] var2 = this.a();
         return var2[var1.nextInt(var2.length)];
      }

      public boolean apply(cq var1) {
         return var1 != null && var1.k().d() == this;
      }

      @Override
      public Iterator<cq> iterator() {
         return Iterators.forArray(this.a());
      }
   }
}
