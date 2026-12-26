package mc;


final class WnNames {
   private WnNames() {
   }

   static int ca() {
      return Enum.valueOf(wn.a.class, "a").ordinal();
   }

   static int cb() {
      return Enum.valueOf(wn.a.class, "b").ordinal();
   }

   static int cc() {
      return Enum.valueOf(wn.a.class, "c").ordinal();
   }

   static int cd() {
      return Enum.valueOf(wn.a.class, "d").ordinal();
   }

   static int ce() {
      return Enum.valueOf(wn.a.class, "e").ordinal();
   }

   static int cf() {
      return Enum.valueOf(wn.a.class, "f").ordinal();
   }

   static a ra() {
      return a.a;
   }
   static a rb() {
      return a.b;
   }
   static a rc() {
      return a.c;
   }
   static a rd() {
      return a.d;
   }
   static a re() {
      return a.e;
   }
   static a rf() {
      return a.f;
   }
}
