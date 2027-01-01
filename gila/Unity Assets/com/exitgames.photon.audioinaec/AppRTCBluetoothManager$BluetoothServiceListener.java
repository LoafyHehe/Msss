// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.exitgames.photon.audioinaec.AppRTCBluetoothManager$BluetoothServiceListener (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.exitgames.photon.audioinaec;

import android.bluetooth.BluetoothProfile;

class AppRTCBluetoothManager$BluetoothServiceListener implements BluetoothProfile$ServiceListener {

    final AppRTCBluetoothManager this$0;

    private AppRTCBluetoothManager$BluetoothServiceListener(AppRTCBluetoothManager p0) {
        this.this$0 = p0;
        super();
        return;
    }

    AppRTCBluetoothManager$BluetoothServiceListener(AppRTCBluetoothManager p0, AppRTCBluetoothManager$1 p1) {
        this(p0);
        return;
    }

    public void onServiceConnected(int p0, BluetoothProfile p1) {
        if (p0 == 1) {
            AppRTCBluetoothManager$State var1 = AppRTCBluetoothManager.access$100(this.this$0);
            if (var1 != AppRTCBluetoothManager$State.UNINITIALIZED) {
                StringBuilder var2 = new StringBuilder("BluetoothServiceListener.onServiceConnected: BT state=");
                AppRTCBluetoothManager$State var3 = AppRTCBluetoothManager.access$100(this.this$0);
                var2.append(var3);
                String var4 = var2.toString();
                int var5 = Log.d("[PV] [AI] AppRTCBluetoothManager", var4);
                BluetoothHeadset var6 = AppRTCBluetoothManager.access$202(this.this$0, p1);
                AppRTCBluetoothManager.access$300(this.this$0);
                StringBuilder var7 = new StringBuilder("onServiceConnected done: BT state=");
                AppRTCBluetoothManager$State var8 = AppRTCBluetoothManager.access$100(this.this$0);
                var7.append(var8);
                String var9 = var7.toString();
                int var10 = Log.d("[PV] [AI] AppRTCBluetoothManager", var9);
            }
        }
        return;
    }

    public void onServiceDisconnected(int p0) {
        if (p0 == 1) {
            AppRTCBluetoothManager$State var1 = AppRTCBluetoothManager.access$100(this.this$0);
            if (var1 != AppRTCBluetoothManager$State.UNINITIALIZED) {
                StringBuilder var2 = new StringBuilder("BluetoothServiceListener.onServiceDisconnected: BT state=");
                AppRTCBluetoothManager$State var3 = AppRTCBluetoothManager.access$100(this.this$0);
                var2.append(var3);
                String var4 = var2.toString();
                int var5 = Log.d("[PV] [AI] AppRTCBluetoothManager", var4);
                this.this$0.stopScoAudio();
                BluetoothHeadset var6 = AppRTCBluetoothManager.access$202(this.this$0, null);
                BluetoothDevice var7 = AppRTCBluetoothManager.access$402(this.this$0, null);
                AppRTCBluetoothManager$State var8 = AppRTCBluetoothManager.access$102(this.this$0, AppRTCBluetoothManager$State.HEADSET_UNAVAILABLE);
                AppRTCBluetoothManager.access$300(this.this$0);
                StringBuilder var9 = new StringBuilder("onServiceDisconnected done: BT state=");
                AppRTCBluetoothManager$State var10 = AppRTCBluetoothManager.access$100(this.this$0);
                var9.append(var10);
                String var11 = var9.toString();
                int var12 = Log.d("[PV] [AI] AppRTCBluetoothManager", var11);
            }
        }
        return;
    }
}
