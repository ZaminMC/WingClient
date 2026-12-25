package mc;
import com.google.common.collect.Iterators;
import com.google.common.collect.Lists;
import java.util.Arrays;
import java.util.Date;
import java.util.IllegalFormatException;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class fb extends es {
   public fb f() {
      return this.h();
   }

   private final String d;
   private final Object[] e;
   private final Object f = new Object();
   private long g = -1L;
   List<eu> b = Lists.newArrayList();
   public static final Pattern c = Pattern.compile("%(?:(\\d+)\\$)?([A-Za-z%]|$)");
   private Date date = new Date();

   public fb(String var1, Object... var2) {
      this.d = var1;
      this.e = var2;

      for (Object var6 : var2) {
         if (var6 instanceof eu) {
            ((eu)var6).b().a(this.b());
         }
      }
   }

   public Date getDate() {
      return this.date;
   }

   public void setDate(Date var1) {
      this.date = var1;
   }

   synchronized void g() {
      synchronized (this.f) {
         long var2 = di.a();
         if (var2 == this.g) {
            return;
         }

         this.g = var2;
         this.b.clear();
      }

      try {
         this.b(di.a(this.d));
      } catch (fc var6) {
         this.b.clear();

         try {
            this.b(di.b(this.d));
         } catch (fc var5) {
            throw var6;
         }
      }
   }

   protected void b(String var1) {
      boolean var2 = false;
      Matcher var3 = c.matcher(var1);
      int var4 = 0;
      int var5 = 0;

      try {
         while (var3.find(var5)) {
            int var7 = var3.start();
            int var6 = var3.end();
            if (var7 > var5) {
               fa var8 = new fa(String.format(var1.substring(var5, var7)));
               var8.b().a(this.b());
               this.b.add(var8);
            }

            String var14 = var3.group(2);
            String var9 = var1.substring(var7, var6);
            if ("%".equals(var14) && "%%".equals(var9)) {
               fa var15 = new fa("%");
               var15.b().a(this.b());
               this.b.add(var15);
            } else {
               if (!"s".equals(var14)) {
                  throw new fc(this, "Unsupported format: '" + var9 + "'");
               }

               String var10 = var3.group(1);
               int var11 = var10 != null ? Integer.parseInt(var10) - 1 : var4++;
               if (var11 < this.e.length) {
                  this.b.add(this.a(var11));
               }
            }

            var5 = var6;
         }

         if (var5 < var1.length()) {
            fa var13 = new fa(String.format(var1.substring(var5)));
            var13.b().a(this.b());
            this.b.add(var13);
         }
      } catch (IllegalFormatException var12) {
         throw new fc(this, var12);
      }
   }

   private eu a(int var1) {
      if (var1 >= this.e.length) {
         throw new fc(this, var1);
      } else {
         Object var2 = this.e[var1];
         Object var3;
         if (var2 instanceof eu) {
            var3 = (eu)var2;
         } else {
            var3 = new fa(var2 == null ? "null" : var2.toString());
            ((eu)var3).b().a(this.b());
         }

         return (eu)var3;
      }
   }

   public eu a(ez var1) {
      super.a(var1);

      for (Object var5 : this.e) {
         if (var5 instanceof eu) {
            ((eu)var5).b().a(this.b());
         }
      }

      if (this.g > -1L) {
         for (eu var7 : this.b) {
            var7.b().a(var1);
         }
      }

      return this;
   }

   public Iterator<eu> iterator() {
      this.g();
      return Iterators.concat(a(this.b), a(this.a));
   }

   public String e() {
      this.g();
      StringBuilder var1 = new StringBuilder();

      for (eu var3 : this.b) {
         var1.append(var3.e());
      }

      return var1.toString();
   }

   public fb h() {
      Object[] var1 = new Object[this.e.length];

      for (int var2 = 0; var2 < this.e.length; var2++) {
         if (this.e[var2] instanceof eu) {
            var1[var2] = ((eu)this.e[var2]).f();
         } else {
            var1[var2] = this.e[var2];
         }
      }

      fb var5 = new fb(this.d, var1);
      var5.setDate(this.date);
      var5.a(this.b().m());

      for (eu var4 : this.a()) {
         var5.a(var4.f());
      }

      return var5;
   }

   public eu createShallowCopy() {
      Object[] var1 = new Object[this.e.length];

      for (int var2 = 0; var2 < this.e.length; var2++) {
         if (this.e[var2] instanceof eu) {
            var1[var2] = ((eu)this.e[var2]).f();
         } else {
            var1[var2] = this.e[var2];
         }
      }

      fb var3 = new fb(this.d, var1);
      var3.setDate(this.date);
      var3.a(this.b().m());
      return var3;
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof fb)) {
         return false;
      } else {
         fb var2 = (fb)var1;
         return Arrays.equals(this.e, var2.e) && this.d.equals(var2.d) && super.equals(var1);
      }
   }

   public int hashCode() {
      int var1 = super.hashCode();
      var1 = 31 * var1 + this.d.hashCode();
      return 31 * var1 + Arrays.hashCode(this.e);
   }

   public String toString() {
      return "TranslatableComponent{key='" + this.d + '\'' + ", args=" + Arrays.toString(this.e) + ", siblings=" + this.a + ", style=" + this.b() + '}';
   }

   public String i() {
      return this.d;
   }

   public Object[] j() {
      return this.e;
   }
}
