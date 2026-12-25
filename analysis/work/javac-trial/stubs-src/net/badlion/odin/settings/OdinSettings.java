package net.badlion.odin.settings;

public class OdinSettings {
   public OdinSettings(Object a, Object b) { }
   public OdinSettings(Object a) { }
   public OdinCaptureType captureType = OdinCaptureType.SCREEN;
   public AudioDeviceList audioDevices = new AudioDeviceList();
   public Object get(String key) { return null; }
   public void set(String key, Object value) {}
}
