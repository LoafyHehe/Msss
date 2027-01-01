// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: org.fmod.FmodAndroidAudioManager (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package org.fmod;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.media.AudioManager;

public class FmodAndroidAudioManager {

    private static FmodAndroidAudioManager f;
    private Activity a;
    private AudioManager b;
    private BroadcastReceiver c;
    private boolean d;
    private boolean e;

    private FmodAndroidAudioManager() {
        super();
        this.a = null;
        this.b = null;
        this.c = null;
        this.d = false;
        this.e = false;
        return;
    }

    static boolean access$002(FmodAndroidAudioManager p0, boolean p1) {
        p0.e = p1;
        return p1;
    }

    public static FmodAndroidAudioManager getInstance() {
        if (FmodAndroidAudioManager.f == null) {
            FmodAndroidAudioManager var1 = new FmodAndroidAudioManager();
            FmodAndroidAudioManager.f = var1;
        }
        return FmodAndroidAudioManager.f;
    }

    public int getBluetoothInputDeviceId() {
        AudioDeviceInfo[] var1 = this.b.getDevices(1);
        if (0 < var1.length) {
            int var2 = var1[0].getType();
            if (var2 == 7) {
                int var3 = var1[0].getId();
                return var3;
            }
            continue;
        }
        return -1;
    }

    public boolean isBluetoothInputDeviceAvailable() {
        AudioDeviceInfo[] var1 = this.b.getDevices(1);
        if (0 < var1.length) {
            int var2 = var1[0].getType();
            if (var2 == 7) {
                return true;
            }
            continue;
        }
        return false;
    }

    public boolean isBluetoothScoConnected() {
        return this.e;
    }

    public boolean isBuiltinInputDeviceAvailable() {
        AudioDeviceInfo[] var1 = this.b.getDevices(1);
        if (0 < var1.length) {
            int var2 = var1[0].getType();
            if (var2 == 15) {
                return true;
            }
            continue;
        }
        return false;
    }

    public boolean isBuiltinSpeakerDevice(int p0) {
        AudioDeviceInfo[] var1 = this.b.getDevices(2);
        if (0 < var1.length) {
            int var2 = var1[0].getId();
            if (var2 == p0) {
                int var3 = var1[0].getType();
                if (var3 == 2) {
                    return true;
                }
            }
            continue;
        }
        return false;
    }

    public boolean isInputSampleRateAvailable(int p0) {
        AudioDeviceInfo[] var1 = this.b.getDevices(1);
        if (0 < var1.length) {
            if (this.d) {
                int var2 = var1[0].getType();
                if (var2 != 7) {
                    if (this.d) { break; }
                    int var3 = var1[0].getType();
                    if (var3 != 15) { break; }
                }
            }
            int[] var4 = var1[0].getSampleRates();
            if (0 < var4.length) {
                if (var4[0] == p0) {
                    return true;
                }
                continue;
            }
            continue;
        }
        return false;
    }

    public void setActivity(Activity p0) {
        if (this.a != p0) {
            if (this.c != null) {
                this.a.unregisterReceiver(this.c);
                this.c = null;
                this.e = false;
            }
            this.a = p0;
            if (this.a != null) {
                Object var1 = this.a.getSystemService("audio");
            }
            this.b = var1;
        }
        return;
    }

    public void setUseBluetooth(boolean p0) {
        this.d = p0;
        return;
    }

    public void startBluetoothSco() {
        if (this.c == null) {
            FmodAndroidAudioManager$1 var1 = new FmodAndroidAudioManager$1(this);
            this.c = var1;
            IntentFilter var2 = new IntentFilter("android.media.ACTION_SCO_AUDIO_STATE_UPDATED");
            Intent var3 = this.a.registerReceiver(this.c, var2);
        }
        this.b.startBluetoothSco();
        return;
    }

    public void stopBluetoothSco() {
        this.b.stopBluetoothSco();
        return;
    }
}
