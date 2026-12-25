package mc;
import java.util.Date;

public class ey extends es {
   public ey f() {
      return this.h();
   }

   private final String b;
   private Date date = new Date();

   public ey(String var1) {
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

   public ey h() {
      ey var1 = new ey(this.b);
      var1.setDate(this.date);
      var1.a(this.b().m());

      for (eu var3 : this.a()) {
         var1.a(var3.f());
      }

      return var1;
   }

   public eu createShallowCopy() {
      ey var1 = new ey(this.b);
      var1.setDate(this.date);
      var1.a(this.b().m());
      return var1;
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof ey)) {
         return false;
      } else {
         ey var2 = (ey)var1;
         return this.b.equals(var2.b) && super.equals(var1);
      }
   }

   public String toString() {
      return "SelectorComponent{pattern='" + this.b + '\'' + ", siblings=" + this.a + ", style=" + this.b() + '}';
   }
}
