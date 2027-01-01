// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.exitgames.photon.audioinaec.AppRTCBluetoothManager$BluetoothHeadsetBroadcastReceiver (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.exitgames.photon.audioinaec;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

class AppRTCBluetoothManager$BluetoothHeadsetBroadcastReceiver extends BroadcastReceiver {

    final AppRTCBluetoothManager this$0;

    private AppRTCBluetoothManager$BluetoothHeadsetBroadcastReceiver(AppRTCBluetoothManager p0) {
        this.this$0 = p0;
        super();
        return;
    }

    AppRTCBluetoothManager$BluetoothHeadsetBroadcastReceiver(AppRTCBluetoothManager p0, AppRTCBluetoothManager$1 p1) {
        this(p0);
        return;
    }

    public void onReceive(Context p0, Intent p1) {
        AppRTCBluetoothManager$State var1 = AppRTCBluetoothManager.access$100(this.this$0);
        if (var1 == AppRTCBluetoothManager$State.UNINITIALIZED) {
            return;
        }
        String var2 = p1.getAction();
        boolean var3 = var2.equals("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED");
        if (var3) {
            int var4 = p1.getIntExtra("android.bluetooth.profile.extra.STATE", 0);
            StringBuilder var5 = new StringBuilder("BluetoothHeadsetBroadcastReceiver.onReceive: a=ACTION_CONNECTION_STATE_CHANGED, s=");
            String var6 = AppRTCBluetoothManager.access$500(this.this$0, var4);
            var5.append(var6);
            var5.append(", sb=");
            boolean var7 = this.isInitialStickyBroadcast();
            var5.append(var7);
            var5.append(", BT state: ");
            AppRTCBluetoothManager$State var8 = AppRTCBluetoothManager.access$100(this.this$0);
            var5.append(var8);
            String var9 = var5.toString();
            int var10 = Log.d("[PV] [AI] AppRTCBluetoothManager", var9);
            if (var4 == 2) {
                this.this$0.scoConnectionAttempts = 0;
                AppRTCBluetoothManager.access$300(this.this$0);
            } else {
                if (var4 != 1) {
                    if (var4 != 3) {
                        if (var4 == 0) {
                            this.this$0.stopScoAudio();
                            AppRTCBluetoothManager.access$300(this.this$0);
                            boolean var11 = var2.equals("android.bluetooth.headset.profile.action.AUDIO_STATE_CHANGED");
                            if (var11) {
                                int var12 = p1.getIntExtra("android.bluetooth.profile.extra.STATE", 10);
                                StringBuilder var13 = new StringBuilder("BluetoothHeadsetBroadcastReceiver.onReceive: a=ACTION_AUDIO_STATE_CHANGED, s=");
                                String var14 = AppRTCBluetoothManager.access$500(this.this$0, var12);
                                var13.append(var14);
                                var13.append(", sb=");
                                boolean var15 = this.isInitialStickyBroadcast();
                                var13.append(var15);
                                var13.append(", BT state: ");
                                AppRTCBluetoothManager$State var16 = AppRTCBluetoothManager.access$100(this.this$0);
                                var13.append(var16);
                                String var17 = var13.toString();
                                int var18 = Log.d("[PV] [AI] AppRTCBluetoothManager", var17);
                                if (var12 != 12) { break; }
                                AppRTCBluetoothManager.access$600(this.this$0);
                                AppRTCBluetoothManager$State var19 = AppRTCBluetoothManager.access$100(this.this$0);
                                if (var19 != AppRTCBluetoothManager$State.SCO_CONNECTING) { break; }
                                int var20 = Log.d("[PV] [AI] AppRTCBluetoothManager", "+++ Bluetooth audio SCO is now connected");
                                AppRTCBluetoothManager$State var21 = AppRTCBluetoothManager.access$102(this.this$0, AppRTCBluetoothManager$State.SCO_CONNECTED);
                                this.this$0.scoConnectionAttempts = 0;
                                AppRTCBluetoothManager.access$300(this.this$0);
                                int var22 = Log.w("[PV] [AI] AppRTCBluetoothManager", "Unexpected state BluetoothHeadset.STATE_AUDIO_CONNECTED");
                                if (var12 != 11) { break; }
                                int var23 = Log.d("[PV] [AI] AppRTCBluetoothManager", "+++ Bluetooth audio SCO is now connecting...");
                                if (var12 != 10) { break; }
                                int var24 = Log.d("[PV] [AI] AppRTCBluetoothManager", "+++ Bluetooth audio SCO is now disconnected");
                                boolean var25 = this.isInitialStickyBroadcast();
                                if (!var25) { break; }
                                int var26 = Log.d("[PV] [AI] AppRTCBluetoothManager", "Ignore STATE_AUDIO_DISCONNECTED initial sticky broadcast.");
                                return;
                                AppRTCBluetoothManager.access$300(this.this$0);
                            }
                        }
                    }
                }
            }
        }
        StringBuilder var27 = new StringBuilder("onReceive done: BT state=");
        AppRTCBluetoothManager$State var28 = AppRTCBluetoothManager.access$100(this.this$0);
        var27.append(var28);
        String var29 = var27.toString();
        int var30 = Log.d("[PV] [AI] AppRTCBluetoothManager", var29);
        return;
    }
}
