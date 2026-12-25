package net.badlion.a;
import mc.*;


class jg implements At.a {
   private final je BD;
   jg(je var1) {
      this.BD = var1;
   }

   @Override
   public void onClick() {
      this.BD.close();
   }
}
