// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.exitgames.photon.audioinaec.AppRTCAudioManager$AudioDevice (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.exitgames.photon.audioinaec;

public enum AppRTCAudioManager$AudioDevice {

    private static final AppRTCAudioManager$AudioDevice[] $VALUES;
    public static AppRTCAudioManager$AudioDevice BLUETOOTH;
    public static AppRTCAudioManager$AudioDevice EARPIECE;
    public static AppRTCAudioManager$AudioDevice NONE;
    public static AppRTCAudioManager$AudioDevice SPEAKER_PHONE;
    public static AppRTCAudioManager$AudioDevice WIRED_HEADSET;

    private static AppRTCAudioManager$AudioDevice[] $values() {
        return tmp;
    }

    static {
        AppRTCAudioManager$AudioDevice var1 = new AppRTCAudioManager$AudioDevice("SPEAKER_PHONE", 0);
        AppRTCAudioManager$AudioDevice.SPEAKER_PHONE = var1;
        AppRTCAudioManager$AudioDevice var2 = new AppRTCAudioManager$AudioDevice("WIRED_HEADSET", 1);
        AppRTCAudioManager$AudioDevice.WIRED_HEADSET = var2;
        AppRTCAudioManager$AudioDevice var3 = new AppRTCAudioManager$AudioDevice("EARPIECE", 2);
        AppRTCAudioManager$AudioDevice.EARPIECE = var3;
        AppRTCAudioManager$AudioDevice var4 = new AppRTCAudioManager$AudioDevice("BLUETOOTH", 3);
        AppRTCAudioManager$AudioDevice.BLUETOOTH = var4;
        AppRTCAudioManager$AudioDevice var5 = new AppRTCAudioManager$AudioDevice("NONE", 4);
        AppRTCAudioManager$AudioDevice.NONE = var5;
        AppRTCAudioManager$AudioDevice[] var6 = AppRTCAudioManager$AudioDevice.$values();
        AppRTCAudioManager$AudioDevice.$VALUES = var6;
        return;
    }

    private AppRTCAudioManager$AudioDevice(String p0, int p1) {
        super(p0, p1);
        return;
    }

    public static AppRTCAudioManager$AudioDevice valueOf(String p0) {
        Enum var1 = Enum.valueOf(AppRTCAudioManager$AudioDevice.class, p0);
        return var1;
    }

    public static AppRTCAudioManager$AudioDevice[] values() {
        Object var1 = AppRTCAudioManager$AudioDevice.$VALUES.clone();
        return var1;
    }
}
