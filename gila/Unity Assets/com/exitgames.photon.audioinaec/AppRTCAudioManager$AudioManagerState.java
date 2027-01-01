// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.exitgames.photon.audioinaec.AppRTCAudioManager$AudioManagerState (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.exitgames.photon.audioinaec;

public enum AppRTCAudioManager$AudioManagerState {

    private static final AppRTCAudioManager$AudioManagerState[] $VALUES;
    public static AppRTCAudioManager$AudioManagerState PREINITIALIZED;
    public static AppRTCAudioManager$AudioManagerState RUNNING;
    public static AppRTCAudioManager$AudioManagerState UNINITIALIZED;

    private static AppRTCAudioManager$AudioManagerState[] $values() {
        return tmp;
    }

    static {
        AppRTCAudioManager$AudioManagerState var1 = new AppRTCAudioManager$AudioManagerState("UNINITIALIZED", 0);
        AppRTCAudioManager$AudioManagerState.UNINITIALIZED = var1;
        AppRTCAudioManager$AudioManagerState var2 = new AppRTCAudioManager$AudioManagerState("PREINITIALIZED", 1);
        AppRTCAudioManager$AudioManagerState.PREINITIALIZED = var2;
        AppRTCAudioManager$AudioManagerState var3 = new AppRTCAudioManager$AudioManagerState("RUNNING", 2);
        AppRTCAudioManager$AudioManagerState.RUNNING = var3;
        AppRTCAudioManager$AudioManagerState[] var4 = AppRTCAudioManager$AudioManagerState.$values();
        AppRTCAudioManager$AudioManagerState.$VALUES = var4;
        return;
    }

    private AppRTCAudioManager$AudioManagerState(String p0, int p1) {
        super(p0, p1);
        return;
    }

    public static AppRTCAudioManager$AudioManagerState valueOf(String p0) {
        Enum var1 = Enum.valueOf(AppRTCAudioManager$AudioManagerState.class, p0);
        return var1;
    }

    public static AppRTCAudioManager$AudioManagerState[] values() {
        Object var1 = AppRTCAudioManager$AudioManagerState.$VALUES.clone();
        return var1;
    }
}
