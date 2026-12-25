package mc;

import mc.cq.b;

final class CqNamesB {
   private CqNamesB() {
   }

   static int ca() {
      return b.a.a();
   }

   static int cb() {
      return b.b.a();
   }

   static b ra() {
      return b.a;
   }
   static b rb() {
      return b.b;
   }


   static b caConst() {
      return b.a;
   }
}
