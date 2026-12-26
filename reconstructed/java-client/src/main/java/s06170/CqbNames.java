package mc;

final class CqbNames {
   private CqbNames() {
   }

   static java.util.List<cq.b> values() {
      return java.util.Arrays.asList(Enum.valueOf(cq.b.class, "a"), Enum.valueOf(cq.b.class, "b"));
   }

   static cq.b first() {
      return Enum.valueOf(cq.b.class, "a");
   }
}
