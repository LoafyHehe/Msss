// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.exitgames.photon.audioinaec.AppRTCBluetoothManager (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.exitgames.photon.audioinaec;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothHeadset;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.os.Handler;

public class AppRTCBluetoothManager {

    private static final int BLUETOOTH_SCO_TIMEOUT_MS = 4000;
    private static final int MAX_SCO_CONNECTION_ATTEMPTS = 2;
    private static final String TAG = "[PV] [AI] AppRTCBluetoothManager";
    private final AppRTCAudioManager apprtcAudioManager;
    private final Context apprtcContext;
    private final AudioManager audioManager;
    private BluetoothAdapter bluetoothAdapter;
    private BluetoothDevice bluetoothDevice;
    private BluetoothHeadset bluetoothHeadset;
    private final BroadcastReceiver bluetoothHeadsetReceiver;
    private final BluetoothProfile$ServiceListener bluetoothServiceListener;
    private AppRTCBluetoothManager$State bluetoothState;
    private final Runnable bluetoothTimeoutRunnable;
    private final Handler handler;
    int scoConnectionAttempts;

    protected AppRTCBluetoothManager(Context p0, AppRTCAudioManager p1) {
        super();
        AppRTCBluetoothManager$1 var1 = new AppRTCBluetoothManager$1(this);
        this.bluetoothTimeoutRunnable = var1;
        int var2 = Log.d("[PV] [AI] AppRTCBluetoothManager", "ctor");
        ThreadUtils.checkIsOnMainThread();
        this.apprtcContext = p0;
        this.apprtcAudioManager = p1;
        AudioManager var3 = this.getAudioManager(p0);
        this.audioManager = var3;
        this.bluetoothState = AppRTCBluetoothManager$State.UNINITIALIZED;
        AppRTCBluetoothManager$BluetoothServiceListener var4 = new AppRTCBluetoothManager$BluetoothServiceListener(this, null);
        this.bluetoothServiceListener = var4;
        AppRTCBluetoothManager$BluetoothHeadsetBroadcastReceiver var5 = new AppRTCBluetoothManager$BluetoothHeadsetBroadcastReceiver(this, null);
        this.bluetoothHeadsetReceiver = var5;
        Looper var6 = Looper.getMainLooper();
        Handler var7 = new Handler(var6);
        this.handler = var7;
        return;
    }

    static void access$000(AppRTCBluetoothManager p0) {
        p0.bluetoothTimeout();
        return;
    }

    static AppRTCBluetoothManager$State access$100(AppRTCBluetoothManager p0) {
        return p0.bluetoothState;
    }

    static AppRTCBluetoothManager$State access$102(AppRTCBluetoothManager p0, AppRTCBluetoothManager$State p1) {
        p0.bluetoothState = p1;
        return p1;
    }

    static BluetoothHeadset access$202(AppRTCBluetoothManager p0, BluetoothHeadset p1) {
        p0.bluetoothHeadset = p1;
        return p1;
    }

    static void access$300(AppRTCBluetoothManager p0) {
        p0.updateAudioDeviceState();
        return;
    }

    static BluetoothDevice access$402(AppRTCBluetoothManager p0, BluetoothDevice p1) {
        p0.bluetoothDevice = p1;
        return p1;
    }

    static String access$500(AppRTCBluetoothManager p0, int p1) {
        String var1 = p0.stateToString(p1);
        return var1;
    }

    static void access$600(AppRTCBluetoothManager p0) {
        p0.cancelTimer();
        return;
    }

    private void bluetoothTimeout() {
        ThreadUtils.checkIsOnMainThread();
        if (this.bluetoothState != AppRTCBluetoothManager$State.UNINITIALIZED) {
            if (this.bluetoothHeadset != null) {
                StringBuilder var1 = new StringBuilder("bluetoothTimeout: BT state=");
                var1.append(this.bluetoothState);
                var1.append(", attempts: ");
                var1.append(this.scoConnectionAttempts);
                var1.append(", SCO is on: ");
                boolean var2 = this.isScoOn();
                var1.append(var2);
                String var3 = var1.toString();
                int var4 = Log.d("[PV] [AI] AppRTCBluetoothManager", var3);
                if (this.bluetoothState == AppRTCBluetoothManager$State.SCO_CONNECTING) {
                    List var5 = this.bluetoothHeadset.getConnectedDevices();
                    int var6 = var5.size();
                    if (var6 > 0) {
                        Object var7 = var5.get(0);
                        this.bluetoothDevice = var7;
                        boolean var8 = this.bluetoothHeadset.isAudioConnected(var7);
                        if (var8) {
                            StringBuilder var9 = new StringBuilder("SCO connected with ");
                            String var10 = this.bluetoothDevice.getName();
                            var9.append(var10);
                            String var11 = var9.toString();
                            int var12 = Log.d("[PV] [AI] AppRTCBluetoothManager", var11);
                            this.bluetoothState = AppRTCBluetoothManager$State.SCO_CONNECTED;
                            this.scoConnectionAttempts = 0;
                        } else {
                            StringBuilder var13 = new StringBuilder("SCO is not connected with ");
                            String var14 = this.bluetoothDevice.getName();
                            var13.append(var14);
                            String var15 = var13.toString();
                            int var16 = Log.d("[PV] [AI] AppRTCBluetoothManager", var15);
                            int var17 = Log.w("[PV] [AI] AppRTCBluetoothManager", "BT failed to connect after timeout");
                            this.stopScoAudio();
                        }
                    }
                    this.updateAudioDeviceState();
                    StringBuilder var18 = new StringBuilder("bluetoothTimeout done: BT state=");
                    var18.append(this.bluetoothState);
                    String var19 = var18.toString();
                    int var20 = Log.d("[PV] [AI] AppRTCBluetoothManager", var19);
                }
            }
        }
        return;
    }

    private void cancelTimer() {
        ThreadUtils.checkIsOnMainThread();
        int var1 = Log.d("[PV] [AI] AppRTCBluetoothManager", "cancelTimer");
        this.handler.removeCallbacks(this.bluetoothTimeoutRunnable);
        return;
    }

    static AppRTCBluetoothManager create(Context p0, AppRTCAudioManager p1) {
        StringBuilder var1 = new StringBuilder("create");
        String var2 = AppRTCUtils.getThreadInfo();
        var1.append(var2);
        String var3 = var1.toString();
        int var4 = Log.d("[PV] [AI] AppRTCBluetoothManager", var3);
        AppRTCBluetoothManager var5 = new AppRTCBluetoothManager(p0, p1);
        return var5;
    }

    private boolean isScoOn() {
        boolean var1 = this.audioManager.isBluetoothScoOn();
        return var1;
    }

    private void startTimer() {
        ThreadUtils.checkIsOnMainThread();
        int var1 = Log.d("[PV] [AI] AppRTCBluetoothManager", "startTimer");
        boolean var2 = this.handler.postDelayed(this.bluetoothTimeoutRunnable, 4000L);
        return;
    }

    private String stateToString(int p0) {
        if (p0 != 0) {
            if (p0 != 1) {
                if (p0 != 2) {
                    if (p0 != 3) {
                        switch (p0) { /* cases omitted */ }
                        return "INVALID";
                        return "TURNING_OFF";
                        return "ON";
                        return "TURNING_ON";
                        return "OFF";
                    }
                    return "DISCONNECTING";
                }
                return "CONNECTED";
            }
            return "CONNECTING";
        }
        return "DISCONNECTED";
    }

    private void updateAudioDeviceState() {
        ThreadUtils.checkIsOnMainThread();
        int var1 = Log.d("[PV] [AI] AppRTCBluetoothManager", "updateAudioDeviceState");
        this.apprtcAudioManager.updateAudioDeviceState();
        return;
    }

    protected AudioManager getAudioManager(Context p0) {
        Object var1 = p0.getSystemService("audio");
        return var1;
    }

    protected boolean getBluetoothProfileProxy(Context p0, BluetoothProfile$ServiceListener p1, int p2) {
        boolean var1 = this.bluetoothAdapter.getProfileProxy(p0, p1, p2);
        return var1;
    }

    public AppRTCBluetoothManager$State getState() {
        ThreadUtils.checkIsOnMainThread();
        return this.bluetoothState;
    }

    protected boolean hasPermission(Context p0, String p1) {
        int var1 = Process.myPid();
        int var2 = Process.myUid();
        int var3 = this.apprtcContext.checkPermission(p1, var1, var2);
        if (var3 == 0) {
            return true;
        }
        return false;
    }

    protected void logBluetoothAdapterInfo(BluetoothAdapter p0) {
        StringBuilder var1 = new StringBuilder("BluetoothAdapter: enabled=");
        boolean var2 = p0.isEnabled();
        var1.append(var2);
        var1.append(", state=");
        int var3 = p0.getState();
        String var4 = this.stateToString(var3);
        var1.append(var4);
        var1.append(", name=");
        String var5 = p0.getName();
        var1.append(var5);
        var1.append(", address=");
        String var6 = p0.getAddress();
        var1.append(var6);
        String var7 = var1.toString();
        int var8 = Log.d("[PV] [AI] AppRTCBluetoothManager", var7);
        Set var9 = p0.getBondedDevices();
        boolean var10 = var9.isEmpty();
        if (!var10) {
            int var11 = Log.d("[PV] [AI] AppRTCBluetoothManager", "paired devices:");
            Iterator var12 = var9.iterator();
            boolean var13 = var12.hasNext();
            if (var13) {
                Object var14 = var12.next();
                StringBuilder var15 = new StringBuilder(" name=");
                String var16 = var14.getName();
                var15.append(var16);
                var15.append(", address=");
                String var17 = var14.getAddress();
                var15.append(var17);
                String var18 = var15.toString();
                int var19 = Log.d("[PV] [AI] AppRTCBluetoothManager", var18);
                continue;
            }
        }
        return;
    }

    protected void registerReceiver(BroadcastReceiver p0, IntentFilter p1) {
        Intent var1 = this.apprtcContext.registerReceiver(p0, p1);
        return;
    }

    public void start() {
        ThreadUtils.checkIsOnMainThread();
        int var1 = Log.d("[PV] [AI] AppRTCBluetoothManager", "start");
        boolean var2 = this.hasPermission(this.apprtcContext, "android.permission.BLUETOOTH");
        if (!var2) {
            StringBuilder var3 = new StringBuilder("Process (pid=");
            int var4 = Process.myPid();
            var3.append(var4);
            var3.append(") lacks BLUETOOTH permission");
            String var5 = var3.toString();
            int var6 = Log.w("[PV] [AI] AppRTCBluetoothManager", var5);
            return;
        }
        if (this.bluetoothState != AppRTCBluetoothManager$State.UNINITIALIZED) {
            int var7 = Log.w("[PV] [AI] AppRTCBluetoothManager", "Invalid BT state");
            return;
        }
        this.bluetoothHeadset = null;
        this.bluetoothDevice = null;
        this.scoConnectionAttempts = 0;
        BluetoothAdapter var8 = BluetoothAdapter.getDefaultAdapter();
        this.bluetoothAdapter = var8;
        if (var8 == null) {
            int var9 = Log.w("[PV] [AI] AppRTCBluetoothManager", "Device does not support Bluetooth");
            return;
        }
        boolean var10 = this.audioManager.isBluetoothScoAvailableOffCall();
        if (!var10) {
            int var11 = Log.e("[PV] [AI] AppRTCBluetoothManager", "Bluetooth SCO audio is not available off call");
            return;
        }
        this.logBluetoothAdapterInfo(this.bluetoothAdapter);
        boolean var12 = this.getBluetoothProfileProxy(this.apprtcContext, this.bluetoothServiceListener, 1);
        if (!var12) {
            int var13 = Log.e("[PV] [AI] AppRTCBluetoothManager", "BluetoothAdapter.getProfileProxy(HEADSET) failed");
            return;
        }
        IntentFilter var14 = new IntentFilter();
        var14.addAction("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED");
        var14.addAction("android.bluetooth.headset.profile.action.AUDIO_STATE_CHANGED");
        this.registerReceiver(this.bluetoothHeadsetReceiver, var14);
        StringBuilder var15 = new StringBuilder("HEADSET profile state: ");
        int var16 = this.bluetoothAdapter.getProfileConnectionState(1);
        String var17 = this.stateToString(var16);
        var15.append(var17);
        String var18 = var15.toString();
        int var19 = Log.d("[PV] [AI] AppRTCBluetoothManager", var18);
        int var20 = Log.d("[PV] [AI] AppRTCBluetoothManager", "Bluetooth proxy for headset profile has started");
        this.bluetoothState = AppRTCBluetoothManager$State.HEADSET_UNAVAILABLE;
        StringBuilder var21 = new StringBuilder("start done: BT state=");
        var21.append(this.bluetoothState);
        String var22 = var21.toString();
        int var23 = Log.d("[PV] [AI] AppRTCBluetoothManager", var22);
        return;
    }

    public boolean startScoAudio() {
        ThreadUtils.checkIsOnMainThread();
        StringBuilder var1 = new StringBuilder("startSco: BT state=");
        var1.append(this.bluetoothState);
        var1.append(", attempts: ");
        var1.append(this.scoConnectionAttempts);
        var1.append(", SCO is on: ");
        boolean var2 = this.isScoOn();
        var1.append(var2);
        String var3 = var1.toString();
        int var4 = Log.d("[PV] [AI] AppRTCBluetoothManager", var3);
        if (this.scoConnectionAttempts >= 2) {
            int var5 = Log.e("[PV] [AI] AppRTCBluetoothManager", "BT SCO connection fails - no more attempts");
            return false;
        }
        if (this.bluetoothState != AppRTCBluetoothManager$State.HEADSET_AVAILABLE) {
            int var6 = Log.e("[PV] [AI] AppRTCBluetoothManager", "BT SCO connection fails - no headset available");
            return false;
        }
        int var7 = Log.d("[PV] [AI] AppRTCBluetoothManager", "Starting Bluetooth SCO and waits for ACTION_AUDIO_STATE_CHANGED...");
        this.bluetoothState = AppRTCBluetoothManager$State.SCO_CONNECTING;
        this.audioManager.startBluetoothSco();
        this.audioManager.setBluetoothScoOn(true);
        this.scoConnectionAttempts = (this.scoConnectionAttempts + 1);
        this.startTimer();
        StringBuilder var8 = new StringBuilder("startScoAudio done: BT state=");
        var8.append(this.bluetoothState);
        var8.append(", SCO is on: ");
        boolean var9 = this.isScoOn();
        var8.append(var9);
        String var10 = var8.toString();
        int var11 = Log.d("[PV] [AI] AppRTCBluetoothManager", var10);
        return true;
    }

    public void stop() {
        ThreadUtils.checkIsOnMainThread();
        StringBuilder var1 = new StringBuilder("stop: BT state=");
        var1.append(this.bluetoothState);
        String var2 = var1.toString();
        int var3 = Log.d("[PV] [AI] AppRTCBluetoothManager", var2);
        if (this.bluetoothAdapter != null) {
            this.stopScoAudio();
            if (this.bluetoothState != AppRTCBluetoothManager$State.UNINITIALIZED) { break; }
        }
        return;
        this.unregisterReceiver(this.bluetoothHeadsetReceiver);
        this.cancelTimer();
        if (this.bluetoothHeadset != null) {
            this.bluetoothAdapter.closeProfileProxy(1, this.bluetoothHeadset);
            this.bluetoothHeadset = null;
        }
        this.bluetoothAdapter = null;
        this.bluetoothDevice = null;
        this.bluetoothState = AppRTCBluetoothManager$State.UNINITIALIZED;
        StringBuilder var4 = new StringBuilder("stop done: BT state=");
        var4.append(this.bluetoothState);
        String var5 = var4.toString();
        int var6 = Log.d("[PV] [AI] AppRTCBluetoothManager", var5);
        return;
    }

    public void stopScoAudio() {
        ThreadUtils.checkIsOnMainThread();
        StringBuilder var1 = new StringBuilder("stopScoAudio: BT state=");
        var1.append(this.bluetoothState);
        var1.append(", SCO is on: ");
        boolean var2 = this.isScoOn();
        var1.append(var2);
        String var3 = var1.toString();
        int var4 = Log.d("[PV] [AI] AppRTCBluetoothManager", var3);
        if (this.bluetoothState != AppRTCBluetoothManager$State.SCO_CONNECTING) {
            if (this.bluetoothState != AppRTCBluetoothManager$State.SCO_CONNECTED) {
                return;
            }
        }
        this.cancelTimer();
        this.audioManager.stopBluetoothSco();
        this.audioManager.setBluetoothScoOn(false);
        this.bluetoothState = AppRTCBluetoothManager$State.SCO_DISCONNECTING;
        StringBuilder var5 = new StringBuilder("stopScoAudio done: BT state=");
        var5.append(this.bluetoothState);
        var5.append(", SCO is on: ");
        boolean var6 = this.isScoOn();
        var5.append(var6);
        String var7 = var5.toString();
        int var8 = Log.d("[PV] [AI] AppRTCBluetoothManager", var7);
        return;
    }

    protected void unregisterReceiver(BroadcastReceiver p0) {
        this.apprtcContext.unregisterReceiver(p0);
        return;
    }

    public void updateDevice() {
        if (this.bluetoothState != AppRTCBluetoothManager$State.UNINITIALIZED) {
            if (this.bluetoothHeadset != null) {
                int var1 = Log.d("[PV] [AI] AppRTCBluetoothManager", "updateDevice");
                List var2 = this.bluetoothHeadset.getConnectedDevices();
                boolean var3 = var2.isEmpty();
                if (var3) {
                    this.bluetoothDevice = null;
                    this.bluetoothState = AppRTCBluetoothManager$State.HEADSET_UNAVAILABLE;
                    int var4 = Log.d("[PV] [AI] AppRTCBluetoothManager", "No connected bluetooth headset");
                } else {
                    Object var5 = var2.get(0);
                    this.bluetoothDevice = var5;
                    this.bluetoothState = AppRTCBluetoothManager$State.HEADSET_AVAILABLE;
                    StringBuilder var6 = new StringBuilder("Connected bluetooth headset: name=");
                    String var7 = this.bluetoothDevice.getName();
                    var6.append(var7);
                    var6.append(", state=");
                    int var8 = this.bluetoothHeadset.getConnectionState(this.bluetoothDevice);
                    String var9 = this.stateToString(var8);
                    var6.append(var9);
                    var6.append(", SCO audio=");
                    boolean var10 = this.bluetoothHeadset.isAudioConnected(this.bluetoothDevice);
                    var6.append(var10);
                    String var11 = var6.toString();
                    int var12 = Log.d("[PV] [AI] AppRTCBluetoothManager", var11);
                }
                StringBuilder var13 = new StringBuilder("updateDevice done: BT state=");
                var13.append(this.bluetoothState);
                String var14 = var13.toString();
                int var15 = Log.d("[PV] [AI] AppRTCBluetoothManager", var14);
            }
        }
        return;
    }
}
