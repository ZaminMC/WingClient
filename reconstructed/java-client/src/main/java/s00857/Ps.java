package net.badlion.a;
import mc.*;


import java.nio.FloatBuffer;

public class Ps extends Pk<FloatBuffer> {
   protected void d(int var1, java.lang.Object var2) {
      this.e(var1, (FloatBuffer)(var2));
   }




   private final boolean aFG;

   public Ps(String var1) {
      this(var1, false);
   }

   public Ps(String var1, boolean var2) {
      super(var1);
      this.aFG = var2;
   }

   protected void e(int var1, FloatBuffer var2) {
      db.jh.glUniformMatrix4(var1, this.aFG, var2);
   }
}
