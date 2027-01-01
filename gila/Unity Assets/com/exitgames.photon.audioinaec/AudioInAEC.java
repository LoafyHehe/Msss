// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.exitgames.photon.audioinaec.AudioInAEC (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.exitgames.photon.audioinaec;

import android.app.Activity;
import android.media.AudioManager;
import android.media.AudioRecord;
import android.media.audiofx.AcousticEchoCanceler;
import android.media.audiofx.AutomaticGainControl;
import android.media.audiofx.NoiseSuppressor;
import java.util.Set;

public class AudioInAEC {

    public static final int format = 2;
    private final String TAG;
    private Activity activity;
    private AcousticEchoCanceler aec;
    private AutomaticGainControl agc;
    private AppRTCAudioManager appRTCAudioManager;
    private AudioInAEC$AudioChangeReceiver audioChangeReceiver;
    private AudioManager audioManager;
    private AudioRecord audioRecord;
    short[] buf;
    private boolean exit;
    private NoiseSuppressor ns;
    private int samplingRate;

    public AudioInAEC() {
        super();
        this.TAG = "[PV] [AI]";
        return;
    }

    static void access$000(AudioInAEC p0) {
        p0.updateAudioDevice();
        return;
    }

    static AudioManager access$100(AudioInAEC p0) {
        return p0.audioManager;
    }

    static boolean access$1000(AudioInAEC p0) {
        return p0.exit;
    }

    static AudioManager access$102(AudioInAEC p0, AudioManager p1) {
        p0.audioManager = p1;
        return p1;
    }

    static Activity access$1100(AudioInAEC p0) {
        return p0.activity;
    }

    static AudioInAEC$AudioChangeReceiver access$200(AudioInAEC p0) {
        return p0.audioChangeReceiver;
    }

    static AudioInAEC$AudioChangeReceiver access$202(AudioInAEC p0, AudioInAEC$AudioChangeReceiver p1) {
        p0.audioChangeReceiver = p1;
        return p1;
    }

    static AppRTCAudioManager access$400(AudioInAEC p0) {
        return p0.appRTCAudioManager;
    }

    static AppRTCAudioManager access$402(AudioInAEC p0, AppRTCAudioManager p1) {
        p0.appRTCAudioManager = p1;
        return p1;
    }

    static void access$500(AudioInAEC p0, AppRTCAudioManager$AudioDevice p1, Set p2) {
        p0.onAudioManagerDevicesChanged(p1, p2);
        return;
    }

    static AcousticEchoCanceler access$600(AudioInAEC p0) {
        return p0.aec;
    }

    static AcousticEchoCanceler access$602(AudioInAEC p0, AcousticEchoCanceler p1) {
        p0.aec = p1;
        return p1;
    }

    static AudioRecord access$700(AudioInAEC p0) {
        return p0.audioRecord;
    }

    static AudioRecord access$702(AudioInAEC p0, AudioRecord p1) {
        p0.audioRecord = p1;
        return p1;
    }

    static AutomaticGainControl access$800(AudioInAEC p0) {
        return p0.agc;
    }

    static AutomaticGainControl access$802(AudioInAEC p0, AutomaticGainControl p1) {
        p0.agc = p1;
        return p1;
    }

    static NoiseSuppressor access$900(AudioInAEC p0) {
        return p0.ns;
    }

    static NoiseSuppressor access$902(AudioInAEC p0, NoiseSuppressor p1) {
        p0.ns = p1;
        return p1;
    }

    private void onAudioManagerDevicesChanged(AppRTCAudioManager$AudioDevice p0, Set p1) {
        StringBuilder var1 = new StringBuilder("onAudioManagerDevicesChanged: ");
        var1.append(p1);
        var1.append(", selected: ");
        var1.append(p0);
        String var2 = var1.toString();
        int var3 = Log.d("[PV] [AI]", var2);
        return;
    }

    private void updateAudioDevice() {
        if (Build$VERSION.SDK_INT >= 31) {
            List var1 = this.audioManager.getAvailableCommunicationDevices();
            int var2 = Log.i("[PV] [AI]", "updateAudioDevice: devices:");
            Iterator var3 = var1.iterator();
            boolean var4 = var3.hasNext();
            if (var4) {
                Object var5 = var3.next();
                StringBuilder var6 = new StringBuilder("updateAudioDevice:     ");
                CharSequence var7 = var5.getProductName();
                var6.append(var7);
                var6.append(", addr: ");
                String var8 = var5.getAddress();
                var6.append(var8);
                var6.append(", type: ");
                int var9 = var5.getType();
                var6.append(var9);
                String var10 = var6.toString();
                int var11 = Log.i("[PV] [AI]", var10);
                if (0 >= 28) { continue; }
                int var12 = var5.getType();
                if (var12 == new int[28][0]) {
                    if (-1 < 0) {
                        continue;
                    }
                }
                continue;
            }
            if (false) {
                StringBuilder var13 = new StringBuilder("updateAudioDevice: setting audio device to ");
                CharSequence var14 = 0.getProductName();
                var13.append(var14);
                var13.append(", addr: ");
                String var15 = 0.getAddress();
                var13.append(var15);
                var13.append(", type: ");
                int var16 = 0.getType();
                var13.append(var16);
                String var17 = var13.toString();
                int var18 = Log.i("[PV] [AI]", var17);
                boolean var19 = this.audioManager.setCommunicationDevice(null);
                return;
                StringBuilder var21 = new StringBuilder("updateAudioDevice: invalid device: ");
                var21.append(var20);
                String var22 = var21.toString();
                int var23 = Log.e("[PV] [AI]", var22);
            }
        }
        return;
    }

    public boolean AECIsAvailable() {
        boolean var1 = AcousticEchoCanceler.isAvailable();
        return var1;
    }

    public boolean AGCIsAvailable() {
        boolean var1 = AutomaticGainControl.isAvailable();
        return var1;
    }

    public int GetMinBufferSize(int p0, int p1) {
        if (p1 != 1) {
        }
        int var1 = AudioRecord.getMinBufferSize(p0, 12, 2);
        return var1;
    }

    public int GetSampleRate() {
        return this.samplingRate;
    }

    public boolean NSIsAvailable() {
        boolean var1 = NoiseSuppressor.isAvailable();
        return var1;
    }

    public void Reset() {
        return;
    }

    public boolean SetBuffer(short[] p0) {
        StringBuilder var1 = new StringBuilder("AudioRecord buffer set, size: ");
        var1.append(p0.length);
        String var2 = var1.toString();
        int var3 = Log.i("[PV] [AI]", var2);
        this.buf = p0;
        return true;
        throw var4;
    }

    public boolean Start(Activity p0, AudioInAEC$DataCallback p1, int p2, int p3, int p4, boolean p5, boolean p6, boolean p7) {
        this.activity = p0;
        if (p3 != 1) {
        }
        AudioFormat$Builder var1 = new AudioFormat$Builder();
        AudioFormat$Builder var2 = var1.setEncoding(2);
        AudioFormat$Builder var3 = var2.setChannelMask(12);
        if (p2 != 0) {
            AudioFormat$Builder var4 = var3.setSampleRate(p2);
        }
        AudioRecord$Builder var5 = new AudioRecord$Builder();
        AudioRecord$Builder var6 = var5.setAudioSource(7);
        AudioFormat var7 = var3.build();
        AudioRecord$Builder var8 = var6.setAudioFormat(var7);
        AudioRecord$Builder var9 = var8.setBufferSizeInBytes(p4);
        AudioRecord var10 = var9.build();
        this.audioRecord = var10;
        StringBuilder var11 = new StringBuilder("AudioRecord created: ");
        var11.append(this.audioRecord);
        var11.append(": samplingRate: ");
        int var12 = this.audioRecord.getSampleRate();
        var11.append(var12);
        var11.append("/");
        var11.append(p2);
        var11.append(", channels: ");
        var11.append(p3);
        var11.append(", recordBufSizeBytes: ");
        var11.append(p4);
        var11.append(", enableAEC: ");
        var11.append(p5);
        var11.append("/");
        boolean var13 = AcousticEchoCanceler.isAvailable();
        var11.append(var13);
        var11.append(", enableAGC: ");
        var11.append(p6);
        var11.append("/");
        boolean var14 = AutomaticGainControl.isAvailable();
        var11.append(var14);
        var11.append(", enableNS: ");
        var11.append(p7);
        var11.append("/");
        boolean var15 = NoiseSuppressor.isAvailable();
        var11.append(var15);
        String var16 = var11.toString();
        int var17 = Log.i("[PV] [AI]", var16);
        int var18 = this.audioRecord.getSampleRate();
        this.samplingRate = var18;
        AudioInAEC$1 var19 = new AudioInAEC$1(this, p0, p5, p6, p7, p1);
        Thread var20 = new Thread(var19);
        var20.start();
        return true;
    }

    public boolean Stop() {
        this.exit = true;
        AudioInAEC$2 var1 = new AudioInAEC$2(this);
        Thread var2 = new Thread(var1);
        var2.start();
        return true;
    }
}
