package net.badlion.a;
import mc.*;


import com.google.gson.InstanceCreator;
import java.lang.reflect.Type;

public class adg implements InstanceCreator<adl> {
   public adl createInstance(Type var1) {
      return this.c(var1);
   }

   public adl c(Type var1) {
      return new adl();
   }
}
