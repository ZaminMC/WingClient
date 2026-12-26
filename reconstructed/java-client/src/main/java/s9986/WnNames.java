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

   static wn.a ra() {
      return Enum.valueOf(wn.a.class, "a");
   }
   static wn.a rb() {
      return Enum.valueOf(wn.a.class, "b");
   }
   static wn.a rc() {
      return Enum.valueOf(wn.a.class, "c");
   }
   static wn.a rd() {
      return Enum.valueOf(wn.a.class, "d");
   }
   static wn.a re() {
      return Enum.valueOf(wn.a.class, "e");
   }
   static wn.a rf() {
      return Enum.valueOf(wn.a.class, "f");
   }
}
