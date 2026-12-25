package mc;

final class auhNames {
   private auhNames() {}

   public static final auh.a A = Enum.valueOf(auh.a.class, "a");
   public static final auh.a B = Enum.valueOf(auh.a.class, "b");
   public static final auh.a C = Enum.valueOf(auh.a.class, "c");

   public static auh.a[] values() {
      return auh.a.class.getEnumConstants();
   }
}
