// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.exitgames.photon.audioinaec.AppRTCAudioManager (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.exitgames.photon.audioinaec;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.media.AudioManager;
import java.util.Set;

public class AppRTCAudioManager {

    private static final String SPEAKERPHONE_AUTO = "auto";
    private static final String SPEAKERPHONE_FALSE = "false";
    private static final String SPEAKERPHONE_TRUE = "true";
    private static final String TAG = "[PV] [AI] AppRTCAudioManager";
    private AppRTCAudioManager$AudioManagerState amState;
    private final Context apprtcContext;
    private Set audioDevices;
    private AudioManager$OnAudioFocusChangeListener audioFocusChangeListener;
    private AudioManager audioManager;
    private AppRTCAudioManager$AudioManagerEvents audioManagerEvents;
    private final AppRTCBluetoothManager bluetoothManager;
    private AppRTCAudioManager$AudioDevice defaultAudioDevice;
    private boolean hasWiredHeadset;
    private int savedAudioMode;
    private boolean savedIsMicrophoneMute;
    private boolean savedIsSpeakerPhoneOn;
    private AppRTCAudioManager$AudioDevice selectedAudioDevice;
    private final String useSpeakerphone;
    private AppRTCAudioManager$AudioDevice userSelectedAudioDevice;
    private BroadcastReceiver wiredHeadsetReceiver;

    private AppRTCAudioManager(Context p0) {
        super();
        this.savedAudioMode = -2;
        HashSet var1 = new HashSet();
        this.audioDevices = var1;
        int var2 = Log.d("[PV] [AI] AppRTCAudioManager", "ctor");
        ThreadUtils.checkIsOnMainThread();
        this.apprtcContext = p0;
        Object var3 = p0.getSystemService("audio");
        this.audioManager = var3;
        AppRTCBluetoothManager var4 = AppRTCBluetoothManager.create(p0, this);
        this.bluetoothManager = var4;
        AppRTCAudioManager$WiredHeadsetReceiver var5 = new AppRTCAudioManager$WiredHeadsetReceiver(this, null);
        this.wiredHeadsetReceiver = var5;
        this.amState = AppRTCAudioManager$AudioManagerState.UNINITIALIZED;
        SharedPreferences var6 = PreferenceManager.getDefaultSharedPreferences(p0);
        this.useSpeakerphone = "auto";
        StringBuilder var7 = new StringBuilder("useSpeakerphone: ");
        var7.append("auto");
        String var8 = var7.toString();
        int var9 = Log.d("[PV] [AI] AppRTCAudioManager", var8);
        boolean var10 = "auto".equals("false");
        if (var10) {
            this.defaultAudioDevice = AppRTCAudioManager$AudioDevice.EARPIECE;
        } else {
            this.defaultAudioDevice = AppRTCAudioManager$AudioDevice.SPEAKER_PHONE;
        }
        StringBuilder var11 = new StringBuilder("defaultAudioDevice: ");
        var11.append(this.defaultAudioDevice);
        String var12 = var11.toString();
        int var13 = Log.d("[PV] [AI] AppRTCAudioManager", var12);
        AppRTCUtils.logDeviceInfo("[PV] [AI] AppRTCAudioManager");
        return;
    }

    static boolean access$002(AppRTCAudioManager p0, boolean p1) {
        p0.hasWiredHeadset = p1;
        return p1;
    }

    static AppRTCAudioManager create(Context p0) {
        AppRTCAudioManager var1 = new AppRTCAudioManager(p0);
        return var1;
    }

    private boolean hasEarpiece() {
        PackageManager var1 = this.apprtcContext.getPackageManager();
        boolean var2 = var1.hasSystemFeature("android.hardware.telephony");
        return var2;
    }

    @Deprecated
    private boolean hasWiredHeadset() {
        AudioDeviceInfo[] var1 = this.audioManager.getDevices(3);
        if (0 < var1.length) {
            int var2 = var1[0].getType();
            if (var2 == 3) {
                int var3 = Log.d("[PV] [AI] AppRTCAudioManager", "hasWiredHeadset: found wired headset");
                return true;
            }
            if (var2 == 11) {
                int var4 = Log.d("[PV] [AI] AppRTCAudioManager", "hasWiredHeadset: found USB audio device");
                return true;
            }
            continue;
        }
        return false;
    }

    private void registerReceiver(BroadcastReceiver p0, IntentFilter p1) {
        Intent var1 = this.apprtcContext.registerReceiver(p0, p1);
        return;
    }

    private void setAudioDeviceInternal(AppRTCAudioManager$AudioDevice p0) {
        StringBuilder var1 = new StringBuilder("setAudioDeviceInternal(device=");
        var1.append(p0);
        var1.append(")");
        String var2 = var1.toString();
        int var3 = Log.d("[PV] [AI] AppRTCAudioManager", var2);
        boolean var4 = this.audioDevices.contains(p0);
        AppRTCUtils.assertIsTrue(var4);
        int var5 = p0.ordinal();
        if (AppRTCAudioManager$2.$SwitchMap$com$exitgames$photon$audioinaec$AppRTCAudioManager$AudioDevice[var5] != 1) {
            if (AppRTCAudioManager$2.$SwitchMap$com$exitgames$photon$audioinaec$AppRTCAudioManager$AudioDevice[var5] != 2) {
                if (AppRTCAudioManager$2.$SwitchMap$com$exitgames$photon$audioinaec$AppRTCAudioManager$AudioDevice[var5] != 3) {
                    if (AppRTCAudioManager$2.$SwitchMap$com$exitgames$photon$audioinaec$AppRTCAudioManager$AudioDevice[var5] != 4) {
                        int var6 = Log.e("[PV] [AI] AppRTCAudioManager", "Invalid audio device selection");
                    } else {
                        this.audioManager.setMode(3);
                        this.setSpeakerphoneOn(false);
                        this.audioManager.setMode(0);
                        this.setSpeakerphoneOn(false);
                        this.audioManager.setMode(3);
                        this.setSpeakerphoneOn(false);
                        this.audioManager.setMode(3);
                        this.setSpeakerphoneOn(true);
                    }
                }
            }
        }
        this.selectedAudioDevice = p0;
        return;
    }

    private void setMicrophoneMute(boolean p0) {
        boolean var1 = this.audioManager.isMicrophoneMute();
        if (var1 == p0) {
            return;
        }
        this.audioManager.setMicrophoneMute(p0);
        return;
    }

    private void setSpeakerphoneOn(boolean p0) {
        boolean var1 = this.audioManager.isSpeakerphoneOn();
        if (var1 == p0) {
            return;
        }
        this.audioManager.setSpeakerphoneOn(p0);
        return;
    }

    private void unregisterReceiver(BroadcastReceiver p0) {
        this.apprtcContext.unregisterReceiver(p0);
        return;
    }

    public Set getAudioDevices() {
        ThreadUtils.checkIsOnMainThread();
        HashSet var1 = new HashSet(this.audioDevices);
        Set var2 = Collections.unmodifiableSet(var1);
        return var2;
    }

    public AppRTCAudioManager$AudioDevice getSelectedAudioDevice() {
        ThreadUtils.checkIsOnMainThread();
        return this.selectedAudioDevice;
    }

    public void selectAudioDevice(AppRTCAudioManager$AudioDevice p0) {
        ThreadUtils.checkIsOnMainThread();
        boolean var1 = this.audioDevices.contains(p0);
        if (!var1) {
            StringBuilder var2 = new StringBuilder("Can not select ");
            var2.append(p0);
            var2.append(" from available ");
            var2.append(this.audioDevices);
            String var3 = var2.toString();
            int var4 = Log.e("[PV] [AI] AppRTCAudioManager", var3);
        }
        this.userSelectedAudioDevice = p0;
        this.updateAudioDeviceState();
        return;
    }

    public void setDefaultAudioDevice(AppRTCAudioManager$AudioDevice p0) {
        ThreadUtils.checkIsOnMainThread();
        int var1 = p0.ordinal();
        if (AppRTCAudioManager$2.$SwitchMap$com$exitgames$photon$audioinaec$AppRTCAudioManager$AudioDevice[var1] != 1) {
            if (AppRTCAudioManager$2.$SwitchMap$com$exitgames$photon$audioinaec$AppRTCAudioManager$AudioDevice[var1] != 2) {
                int var2 = Log.e("[PV] [AI] AppRTCAudioManager", "Invalid default audio device selection");
            } else {
                boolean var3 = this.hasEarpiece();
                if (var3) {
                    this.defaultAudioDevice = p0;
                } else {
                    this.defaultAudioDevice = AppRTCAudioManager$AudioDevice.SPEAKER_PHONE;
                    this.defaultAudioDevice = p0;
                }
            }
        }
        StringBuilder var4 = new StringBuilder("setDefaultAudioDevice(device=");
        var4.append(this.defaultAudioDevice);
        var4.append(")");
        String var5 = var4.toString();
        int var6 = Log.d("[PV] [AI] AppRTCAudioManager", var5);
        this.updateAudioDeviceState();
        return;
    }

    public void start(AppRTCAudioManager$AudioManagerEvents p0) {
        int var1 = Log.d("[PV] [AI] AppRTCAudioManager", "start");
        ThreadUtils.checkIsOnMainThread();
        if (this.amState == AppRTCAudioManager$AudioManagerState.RUNNING) {
            int var2 = Log.e("[PV] [AI] AppRTCAudioManager", "AudioManager is already active");
            return;
        }
        int var3 = Log.d("[PV] [AI] AppRTCAudioManager", "AudioManager starts...");
        this.audioManagerEvents = p0;
        this.amState = AppRTCAudioManager$AudioManagerState.RUNNING;
        int var4 = this.audioManager.getMode();
        this.savedAudioMode = var4;
        boolean var5 = this.audioManager.isSpeakerphoneOn();
        this.savedIsSpeakerPhoneOn = var5;
        boolean var6 = this.audioManager.isMicrophoneMute();
        this.savedIsMicrophoneMute = var6;
        boolean var7 = this.hasWiredHeadset();
        this.hasWiredHeadset = var7;
        AppRTCAudioManager$1 var8 = new AppRTCAudioManager$1(this);
        this.audioFocusChangeListener = var8;
        int var9 = this.audioManager.requestAudioFocus(var8, 0, 2);
        if (var9 == 1) {
            int var10 = Log.d("[PV] [AI] AppRTCAudioManager", "Audio focus request granted for VOICE_CALL streams");
        } else {
            int var11 = Log.e("[PV] [AI] AppRTCAudioManager", "Audio focus request failed");
        }
        this.setMicrophoneMute(false);
        this.userSelectedAudioDevice = AppRTCAudioManager$AudioDevice.NONE;
        this.selectedAudioDevice = AppRTCAudioManager$AudioDevice.NONE;
        this.audioDevices.clear();
        this.bluetoothManager.start();
        this.updateAudioDeviceState();
        IntentFilter var12 = new IntentFilter("android.intent.action.HEADSET_PLUG");
        this.registerReceiver(this.wiredHeadsetReceiver, var12);
        int var13 = Log.d("[PV] [AI] AppRTCAudioManager", "AudioManager started");
        return;
    }

    public void stop() {
        int var1 = Log.d("[PV] [AI] AppRTCAudioManager", "stop");
        ThreadUtils.checkIsOnMainThread();
        if (this.amState != AppRTCAudioManager$AudioManagerState.RUNNING) {
            StringBuilder var2 = new StringBuilder("Trying to stop AudioManager in incorrect state: ");
            var2.append(this.amState);
            String var3 = var2.toString();
            int var4 = Log.e("[PV] [AI] AppRTCAudioManager", var3);
            return;
        }
        this.amState = AppRTCAudioManager$AudioManagerState.UNINITIALIZED;
        this.unregisterReceiver(this.wiredHeadsetReceiver);
        this.bluetoothManager.stop();
        this.setSpeakerphoneOn(this.savedIsSpeakerPhoneOn);
        this.setMicrophoneMute(this.savedIsMicrophoneMute);
        this.audioManager.setMode(this.savedAudioMode);
        int var5 = this.audioManager.abandonAudioFocus(this.audioFocusChangeListener);
        this.audioFocusChangeListener = null;
        int var6 = Log.d("[PV] [AI] AppRTCAudioManager", "Abandoned audio focus for VOICE_CALL streams");
        this.audioManagerEvents = null;
        int var7 = Log.d("[PV] [AI] AppRTCAudioManager", "AudioManager stopped");
        return;
    }

    public void updateAudioDeviceState() {
        ThreadUtils.checkIsOnMainThread();
        StringBuilder var1 = new StringBuilder("--- updateAudioDeviceState: wired headset=");
        var1.append(this.hasWiredHeadset);
        var1.append(", BT state=");
        AppRTCBluetoothManager$State var2 = this.bluetoothManager.getState();
        var1.append(var2);
        String var3 = var1.toString();
        int var4 = Log.d("[PV] [AI] AppRTCAudioManager", var3);
        StringBuilder var5 = new StringBuilder("Device status: available=");
        var5.append(this.audioDevices);
        var5.append(", selected=");
        var5.append(this.selectedAudioDevice);
        var5.append(", user selected=");
        var5.append(this.userSelectedAudioDevice);
        String var6 = var5.toString();
        int var7 = Log.d("[PV] [AI] AppRTCAudioManager", var6);
        AppRTCBluetoothManager$State var8 = this.bluetoothManager.getState();
        if (var8 != AppRTCBluetoothManager$State.HEADSET_AVAILABLE) {
            AppRTCBluetoothManager$State var9 = this.bluetoothManager.getState();
            if (var9 != AppRTCBluetoothManager$State.HEADSET_UNAVAILABLE) {
                AppRTCBluetoothManager$State var10 = this.bluetoothManager.getState();
                if (var10 != AppRTCBluetoothManager$State.SCO_DISCONNECTING) { break; }
            }
        }
        this.bluetoothManager.updateDevice();
        HashSet var11 = new HashSet();
        AppRTCBluetoothManager$State var12 = this.bluetoothManager.getState();
        if (var12 != AppRTCBluetoothManager$State.SCO_CONNECTED) {
            AppRTCBluetoothManager$State var13 = this.bluetoothManager.getState();
            if (var13 != AppRTCBluetoothManager$State.SCO_CONNECTING) {
                AppRTCBluetoothManager$State var14 = this.bluetoothManager.getState();
                if (var14 != AppRTCBluetoothManager$State.HEADSET_AVAILABLE) { break; }
            }
        }
        boolean var15 = var11.add(AppRTCAudioManager$AudioDevice.BLUETOOTH);
        if (this.hasWiredHeadset) {
            boolean var16 = var11.add(AppRTCAudioManager$AudioDevice.WIRED_HEADSET);
        } else {
            boolean var17 = var11.add(AppRTCAudioManager$AudioDevice.SPEAKER_PHONE);
            boolean var18 = this.hasEarpiece();
            if (var18) {
                boolean var19 = var11.add(AppRTCAudioManager$AudioDevice.EARPIECE);
            }
        }
        boolean var20 = this.audioDevices.equals(var11);
        this.audioDevices = var11;
        AppRTCBluetoothManager$State var21 = this.bluetoothManager.getState();
        if (var21 == AppRTCBluetoothManager$State.HEADSET_UNAVAILABLE) {
            if (this.userSelectedAudioDevice == AppRTCAudioManager$AudioDevice.BLUETOOTH) {
                this.userSelectedAudioDevice = AppRTCAudioManager$AudioDevice.NONE;
            }
        }
        if (this.hasWiredHeadset) {
            if (this.userSelectedAudioDevice == AppRTCAudioManager$AudioDevice.SPEAKER_PHONE) {
                this.userSelectedAudioDevice = AppRTCAudioManager$AudioDevice.WIRED_HEADSET;
            }
        }
        if (!this.hasWiredHeadset) {
            if (this.userSelectedAudioDevice == AppRTCAudioManager$AudioDevice.WIRED_HEADSET) {
                this.userSelectedAudioDevice = AppRTCAudioManager$AudioDevice.SPEAKER_PHONE;
            }
        }
        AppRTCBluetoothManager$State var22 = this.bluetoothManager.getState();
        if (var22 == AppRTCBluetoothManager$State.HEADSET_AVAILABLE) {
            if (this.userSelectedAudioDevice != AppRTCAudioManager$AudioDevice.NONE) {
                if (this.userSelectedAudioDevice != AppRTCAudioManager$AudioDevice.BLUETOOTH) { break; }
            }
        }
        AppRTCBluetoothManager$State var23 = this.bluetoothManager.getState();
        if (var23 != AppRTCBluetoothManager$State.SCO_CONNECTED) {
            AppRTCBluetoothManager$State var24 = this.bluetoothManager.getState();
            if (var24 != AppRTCBluetoothManager$State.SCO_CONNECTING) { break; }
        }
        if (this.userSelectedAudioDevice != AppRTCAudioManager$AudioDevice.NONE) {
            if (this.userSelectedAudioDevice != AppRTCAudioManager$AudioDevice.BLUETOOTH) {
            }
        }
        AppRTCBluetoothManager$State var25 = this.bluetoothManager.getState();
        if (var25 != AppRTCBluetoothManager$State.HEADSET_AVAILABLE) {
            AppRTCBluetoothManager$State var26 = this.bluetoothManager.getState();
            if (var26 != AppRTCBluetoothManager$State.SCO_CONNECTING) {
                AppRTCBluetoothManager$State var27 = this.bluetoothManager.getState();
                if (var27 != AppRTCBluetoothManager$State.SCO_CONNECTED) { break; }
            }
        }
        StringBuilder var28 = new StringBuilder("Need BT audio: start=");
        var28.append(false);
        var28.append(", stop=");
        var28.append(true);
        var28.append(", BT state=");
        AppRTCBluetoothManager$State var29 = this.bluetoothManager.getState();
        var28.append(var29);
        String var30 = var28.toString();
        int var31 = Log.d("[PV] [AI] AppRTCAudioManager", var30);
        if (true) {
            this.bluetoothManager.stopScoAudio();
            this.bluetoothManager.updateDevice();
        }
        if (false) {
            if (false) {
                boolean var32 = this.bluetoothManager.startScoAudio();
                if (!var32) {
                    boolean var33 = this.audioDevices.remove(AppRTCAudioManager$AudioDevice.BLUETOOTH);
                }
            }
        }
        AppRTCBluetoothManager$State var34 = this.bluetoothManager.getState();
        if (var34 != AppRTCBluetoothManager$State.SCO_CONNECTED) {
            if (!(this.hasWiredHeadset)) {
            }
        }
        if (this.defaultAudioDevice == this.selectedAudioDevice) {
            if ((var20 ^ 1) == 0) { break; }
        }
        this.setAudioDeviceInternal(this.defaultAudioDevice);
        StringBuilder var35 = new StringBuilder("New device status: available=");
        var35.append(this.audioDevices);
        var35.append(", selected=");
        var35.append(this.defaultAudioDevice);
        String var36 = var35.toString();
        int var37 = Log.d("[PV] [AI] AppRTCAudioManager", var36);
        if (this.audioManagerEvents != null) {
            this.audioManagerEvents.onAudioDeviceChanged(this.selectedAudioDevice, this.audioDevices);
        }
        int var38 = Log.d("[PV] [AI] AppRTCAudioManager", "--- updateAudioDeviceState done");
        return;
    }
}
