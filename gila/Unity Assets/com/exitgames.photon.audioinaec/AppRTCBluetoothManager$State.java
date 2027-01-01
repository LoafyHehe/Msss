// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.exitgames.photon.audioinaec.AppRTCBluetoothManager$State (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.exitgames.photon.audioinaec;

public enum AppRTCBluetoothManager$State {

    private static final AppRTCBluetoothManager$State[] $VALUES;
    public static AppRTCBluetoothManager$State ERROR;
    public static AppRTCBluetoothManager$State HEADSET_AVAILABLE;
    public static AppRTCBluetoothManager$State HEADSET_UNAVAILABLE;
    public static AppRTCBluetoothManager$State SCO_CONNECTED;
    public static AppRTCBluetoothManager$State SCO_CONNECTING;
    public static AppRTCBluetoothManager$State SCO_DISCONNECTING;
    public static AppRTCBluetoothManager$State UNINITIALIZED;

    private static AppRTCBluetoothManager$State[] $values() {
        return tmp;
    }

    static {
        AppRTCBluetoothManager$State var1 = new AppRTCBluetoothManager$State("UNINITIALIZED", 0);
        AppRTCBluetoothManager$State.UNINITIALIZED = var1;
        AppRTCBluetoothManager$State var2 = new AppRTCBluetoothManager$State("ERROR", 1);
        AppRTCBluetoothManager$State.ERROR = var2;
        AppRTCBluetoothManager$State var3 = new AppRTCBluetoothManager$State("HEADSET_UNAVAILABLE", 2);
        AppRTCBluetoothManager$State.HEADSET_UNAVAILABLE = var3;
        AppRTCBluetoothManager$State var4 = new AppRTCBluetoothManager$State("HEADSET_AVAILABLE", 3);
        AppRTCBluetoothManager$State.HEADSET_AVAILABLE = var4;
        AppRTCBluetoothManager$State var5 = new AppRTCBluetoothManager$State("SCO_DISCONNECTING", 4);
        AppRTCBluetoothManager$State.SCO_DISCONNECTING = var5;
        AppRTCBluetoothManager$State var6 = new AppRTCBluetoothManager$State("SCO_CONNECTING", 5);
        AppRTCBluetoothManager$State.SCO_CONNECTING = var6;
        AppRTCBluetoothManager$State var7 = new AppRTCBluetoothManager$State("SCO_CONNECTED", 6);
        AppRTCBluetoothManager$State.SCO_CONNECTED = var7;
        AppRTCBluetoothManager$State[] var8 = AppRTCBluetoothManager$State.$values();
        AppRTCBluetoothManager$State.$VALUES = var8;
        return;
    }

    private AppRTCBluetoothManager$State(String p0, int p1) {
        super(p0, p1);
        return;
    }

    public static AppRTCBluetoothManager$State valueOf(String p0) {
        Enum var1 = Enum.valueOf(AppRTCBluetoothManager$State.class, p0);
        return var1;
    }

    public static AppRTCBluetoothManager$State[] values() {
        Object var1 = AppRTCBluetoothManager$State.$VALUES.clone();
        return var1;
    }
}
