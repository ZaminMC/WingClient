package net.badlion.a;
import mc.*;


import org.lwjgl.opengl.GL20;

public class Po extends Pk<Integer> {
   protected void d(int var1, java.lang.Object var2) {
      this.a(var1, (Integer)(var2));
   }




   public Po(String var1) {
      super(var1);
   }

   protected void a(int var1, Integer var2) {
      GL20.glUniform1i(var1, var2);
   }
}
