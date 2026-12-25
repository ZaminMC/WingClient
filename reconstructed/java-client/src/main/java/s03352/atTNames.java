package net.badlion.a;

final class atTNames {
   private atTNames() {}

   static atT.c[] values() {
      return atT.c.class.getEnumConstants();
   }

   static final atT.c KILL = Enum.valueOf(atT.c.class, "KILL");
   static final atT.c NONE = Enum.valueOf(atT.c.class, "NONE");
}
