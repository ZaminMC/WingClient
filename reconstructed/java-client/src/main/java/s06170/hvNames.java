package mc;

final class hvNames {
   private hvNames() {}

   public static final hv.a A = Enum.valueOf(hv.a.class, "a");
   public static final hv.a B = Enum.valueOf(hv.a.class, "b");
   public static final hv.a C = Enum.valueOf(hv.a.class, "c");
   public static final hv.a D = Enum.valueOf(hv.a.class, "d");
   public static final hv.a E = Enum.valueOf(hv.a.class, "e");

   public static hv.a[] values() {
      return hv.a.class.getEnumConstants();
   }
}
