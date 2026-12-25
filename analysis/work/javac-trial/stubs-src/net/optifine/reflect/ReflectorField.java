package net.optifine.reflect;

public class ReflectorField {
   private Object value;
   public ReflectorField() {}
   public ReflectorField(ReflectorClass cls, String fieldName) {}
   public Object getValue() { return value; }
   public void setValue(Object v) { this.value = v; }

   public boolean exists() { return this.getTargetField() != null; }
   public java.lang.reflect.Field getTargetField() { return null; }

}
