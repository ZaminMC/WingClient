package mc;
import java.util.Date;
import java.util.List;

public class fa extends es {
   public fa f() {
      return this.h();
   }

   public String b;
   public transient int width = -1;
   public transient String formattedString;
   private Date date = new Date();

   public fa(String var1) {
      this.b = var1;
   }

   public String g() {
      return this.b;
   }

   public String e() {
      return this.b;
   }

   public Date getDate() {
      return this.date;
   }

   public void setDate(Date var1) {
      this.date = var1;
   }

   public String getCachedFormattedText() {
      if (this.formattedString == null) {
         this.formattedString = this.d();
      }

      return this.formattedString;
   }

   public eu a(eu var1) {
      this.formattedString = null;
      return super.a(var1);
   }

   public List<eu> a() {
      this.formattedString = null;
      return super.a();
   }

   public eu a(String var1) {
      this.formattedString = null;
      return super.a(var1);
   }

   public eu a(ez var1) {
      this.formattedString = null;
      return super.a(var1);
   }

   public ez b() {
      this.formattedString = null;
      return super.b();
   }

   public fa h() {
      fa var1 = new fa(this.b);
      var1.a(this.b().m());
      var1.setDate(this.date);

      for (eu var3 : this.a()) {
         var1.a(var3.f());
      }

      return var1;
   }

   public eu createShallowCopy() {
      fa var1 = new fa(this.b);
      var1.a(this.b().m());
      var1.setDate(this.date);
      return var1;
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof fa)) {
         return false;
      } else {
         fa var2 = (fa)var1;
         return this.b.equals(var2.g()) && super.equals(var1);
      }
   }

   public String toString() {
      return "TextComponent{text='" + this.b + '\'' + ", siblings=" + this.a + ", style=" + this.b() + '}';
   }
}
