package mc;

public final class cqNames {
   private cqNames() {}

   public static cq.a[] values() {
      return cq.a.class.getEnumConstants();
   }

   public static final cq.a A = Enum.valueOf(cq.a.class, "a");
   public static final cq.a B = Enum.valueOf(cq.a.class, "b");
   public static final cq.a C = Enum.valueOf(cq.a.class, "c");
}
