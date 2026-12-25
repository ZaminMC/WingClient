package net.badlion.odin;

import net.badlion.odin.settings.OdinSettings;

public class OdinNative {
   private static OdinNative instance;
   public static OdinNative getInstance() { return instance; }
   public static boolean isAvailable() { return false; }
   public Object version() { return null; }
   public long JoinRoom(String room, float x, float y, float z, boolean teleport, boolean unknown) { return 0L; }
   public boolean UpdateUserExtraData(String data) { return false; }
   public boolean LeaveRoom(String room) { return false; }
   public AudioDevices GetAudioDevices() { return new AudioDevices(); }
   public boolean SetAudioDevice(boolean input, String deviceId) { return false; }
   public boolean SetMuted(boolean input, boolean output, boolean self) { return false; }
   public void Shutdown() { }
   public boolean Startup(Object bridge, OdinSettings settings) { return true; }
   public boolean UpdateSettings(OdinSettings settings) { return true; }

   public static class AudioDevices {
      public java.util.List<Object> getInputDevices() { return java.util.Collections.emptyList(); }
      public java.util.List<Object> getOutputDevices() { return java.util.Collections.emptyList(); }
   }
}
