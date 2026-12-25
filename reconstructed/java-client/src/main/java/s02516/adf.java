package net.badlion.a;
import mc.*;


import com.google.gson.InstanceCreator;
import java.lang.reflect.Type;

public class adf implements InstanceCreator<adF> {
   public adF createInstance(Type var1) {
      return this.b(var1);
   }

   public adF b(Type var1) {
      return new adF();
   }
}
