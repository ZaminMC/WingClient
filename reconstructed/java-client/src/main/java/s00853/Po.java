package net.badlion.a;
import mc.*;


import org.lwjgl.opengl.GL20;

public class Po extends Pk<Integer> {
   protected void d(int var0, java.lang.Object var1) {
      this.a(var1, var2);
   }


   public Po(String var1) {
      super(var1);
   }

   protected void a(int var1, Integer var2) {
      GL20.glUniform1i(var1, var2);
   }
}
