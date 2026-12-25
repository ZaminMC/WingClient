package net.badlion.a;
import mc.*;


class jf implements At.a {
   private final je BD;
   jf(je var1) {
      this.BD = var1;
   }

   @Override
   public void onClick() {
      this.BD.close(true);
   }
}
