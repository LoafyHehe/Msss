// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.exitgames.photon.audioinaec.AppRTCAudioManager$2 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.exitgames.photon.audioinaec;

class AppRTCAudioManager$2 {

    static final int[] $SwitchMap$com$exitgames$photon$audioinaec$AppRTCAudioManager$AudioDevice;

    static {
        AppRTCAudioManager$AudioDevice[] var1 = AppRTCAudioManager$AudioDevice.values();
        AppRTCAudioManager$2.$SwitchMap$com$exitgames$photon$audioinaec$AppRTCAudioManager$AudioDevice = new int[var1.length];
        int var2 = AppRTCAudioManager$AudioDevice.SPEAKER_PHONE.ordinal();
        new int[var1.length][var2] = 1;
        int var3 = AppRTCAudioManager$AudioDevice.EARPIECE.ordinal();
        AppRTCAudioManager$2.$SwitchMap$com$exitgames$photon$audioinaec$AppRTCAudioManager$AudioDevice[var3] = 2;
        int var4 = AppRTCAudioManager$AudioDevice.WIRED_HEADSET.ordinal();
        AppRTCAudioManager$2.$SwitchMap$com$exitgames$photon$audioinaec$AppRTCAudioManager$AudioDevice[var4] = 3;
        int var5 = AppRTCAudioManager$AudioDevice.BLUETOOTH.ordinal();
        AppRTCAudioManager$2.$SwitchMap$com$exitgames$photon$audioinaec$AppRTCAudioManager$AudioDevice[var5] = 4;
        return;
    }
}
