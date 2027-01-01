// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.exitgames.photon.audioinaec.AudioInAEC$1 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.exitgames.photon.audioinaec;

import android.app.Activity;

class AudioInAEC$1 implements Runnable {

    final AudioInAEC this$0;
    final Activity val$activity;
    final boolean val$enableAEC;
    final boolean val$enableAGC;
    final boolean val$enableNS;
    final AudioInAEC$DataCallback val$pushCallback;

    AudioInAEC$1(AudioInAEC p0, Activity p1, boolean p2, boolean p3, boolean p4, AudioInAEC$DataCallback p5) {
        this.this$0 = p0;
        this.val$activity = p1;
        this.val$enableAEC = p2;
        this.val$enableAGC = p3;
        this.val$enableNS = p4;
        this.val$pushCallback = p5;
        super();
        return;
    }

    public void run() {
        Object var1 = this.val$activity.getSystemService("audio");
        AudioManager var2 = AudioInAEC.access$102(this.this$0, var1);
        if (Build$VERSION.SDK_INT >= 31) {
            int var3 = Log.d("[PV] [AI]", "Start: SDK >= 31, using BroadcastReceiver");
            AudioInAEC$AudioChangeReceiver var4 = new AudioInAEC$AudioChangeReceiver(this.this$0, null);
            AudioInAEC$AudioChangeReceiver var5 = AudioInAEC.access$202(this.this$0, var4);
            IntentFilter var6 = new IntentFilter();
            var6.addAction("android.intent.action.HEADSET_PLUG");
            var6.addAction("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED");
            var6.addAction("android.bluetooth.headset.profile.action.AUDIO_STATE_CHANGED");
            Context var7 = this.val$activity.getApplicationContext();
            AudioInAEC$AudioChangeReceiver var8 = AudioInAEC.access$200(this.this$0);
            Intent var9 = var7.registerReceiver(var8, var6);
            AudioManager var10 = AudioInAEC.access$100(this.this$0);
            var10.setMode(3);
            AudioInAEC.access$000(this.this$0);
        } else {
            int var11 = Log.d("[PV] [AI]", "Start: SDK < 31, using AudioManager");
            Context var12 = this.val$activity.getApplicationContext();
            AppRTCAudioManager var13 = AppRTCAudioManager.create(var12);
            AppRTCAudioManager var14 = AudioInAEC.access$402(this.this$0, var13);
            int var15 = Log.d("[PV] [AI]", "Starting the audio manager...");
            AppRTCAudioManager var16 = AudioInAEC.access$400(this.this$0);
            AudioInAEC$1$1 var17 = new AudioInAEC$1$1(this);
            var16.start(var17);
        }
        boolean var18 = AcousticEchoCanceler.isAvailable();
        if (var18) {
            if (this.val$enableAEC) {
                AudioRecord var19 = AudioInAEC.access$700(this.this$0);
                int var20 = var19.getAudioSessionId();
                AcousticEchoCanceler var21 = AcousticEchoCanceler.create(var20);
                AcousticEchoCanceler var22 = AudioInAEC.access$602(this.this$0, var21);
                AcousticEchoCanceler var23 = AudioInAEC.access$600(this.this$0);
                if (var23 != null) {
                    AcousticEchoCanceler var24 = AudioInAEC.access$600(this.this$0);
                    boolean var25 = var24.getEnabled();
                    AcousticEchoCanceler var26 = AudioInAEC.access$600(this.this$0);
                    int var27 = var26.setEnabled(this.val$enableAEC);
                    StringBuilder var28 = new StringBuilder("AcousticEchoCanceler created: ");
                    AcousticEchoCanceler var29 = AudioInAEC.access$600(this.this$0);
                    var28.append(var29);
                    var28.append(", setEnabled res: ");
                    var28.append(var27);
                    var28.append(": ");
                    var28.append(var25);
                    var28.append(" -> ");
                    AcousticEchoCanceler var30 = AudioInAEC.access$600(this.this$0);
                    boolean var31 = var30.getEnabled();
                    var28.append(var31);
                    String var32 = var28.toString();
                    int var33 = Log.i("[PV] [AI]", var32);
                } else {
                    int var34 = Log.i("[PV] [AI]", "AcousticEchoCanceler creation failed");
                    int var35 = Log.i("[PV] [AI]", "AcousticEchoCanceler is available but not created");
                    int var36 = Log.i("[PV] [AI]", "AcousticEchoCanceler is not available");
                }
            }
        }
        boolean var37 = AutomaticGainControl.isAvailable();
        if (var37) {
            if (this.val$enableAGC) {
                AudioRecord var38 = AudioInAEC.access$700(this.this$0);
                int var39 = var38.getAudioSessionId();
                AutomaticGainControl var40 = AutomaticGainControl.create(var39);
                AutomaticGainControl var41 = AudioInAEC.access$802(this.this$0, var40);
                AutomaticGainControl var42 = AudioInAEC.access$800(this.this$0);
                if (var42 != null) {
                    AutomaticGainControl var43 = AudioInAEC.access$800(this.this$0);
                    boolean var44 = var43.getEnabled();
                    AutomaticGainControl var45 = AudioInAEC.access$800(this.this$0);
                    int var46 = var45.setEnabled(this.val$enableAGC);
                    StringBuilder var47 = new StringBuilder("AutomaticGainControl created: ");
                    AutomaticGainControl var48 = AudioInAEC.access$800(this.this$0);
                    var47.append(var48);
                    var47.append(", setEnabled res: ");
                    var47.append(var46);
                    var47.append(": ");
                    var47.append(var44);
                    var47.append(" -> ");
                    AutomaticGainControl var49 = AudioInAEC.access$800(this.this$0);
                    boolean var50 = var49.getEnabled();
                    var47.append(var50);
                    String var51 = var47.toString();
                    int var52 = Log.i("[PV] [AI]", var51);
                } else {
                    int var53 = Log.i("[PV] [AI]", "AutomaticGainControl creation failed");
                    int var54 = Log.i("[PV] [AI]", "AutomaticGainControl is available but not created");
                    int var55 = Log.i("[PV] [AI]", "AutomaticGainControl is not available");
                }
            }
        }
        boolean var56 = NoiseSuppressor.isAvailable();
        if (var56) {
            if (this.val$enableNS) {
                AudioRecord var57 = AudioInAEC.access$700(this.this$0);
                int var58 = var57.getAudioSessionId();
                NoiseSuppressor var59 = NoiseSuppressor.create(var58);
                NoiseSuppressor var60 = AudioInAEC.access$902(this.this$0, var59);
                NoiseSuppressor var61 = AudioInAEC.access$900(this.this$0);
                if (var61 != null) {
                    NoiseSuppressor var62 = AudioInAEC.access$900(this.this$0);
                    boolean var63 = var62.getEnabled();
                    NoiseSuppressor var64 = AudioInAEC.access$900(this.this$0);
                    int var65 = var64.setEnabled(this.val$enableNS);
                    StringBuilder var66 = new StringBuilder("NoiseSuppressor created: ");
                    NoiseSuppressor var67 = AudioInAEC.access$900(this.this$0);
                    var66.append(var67);
                    var66.append(", setEnabled res: ");
                    var66.append(var65);
                    var66.append(": ");
                    var66.append(var63);
                    var66.append(" -> ");
                    NoiseSuppressor var68 = AudioInAEC.access$900(this.this$0);
                    boolean var69 = var68.getEnabled();
                    var66.append(var69);
                    String var70 = var66.toString();
                    int var71 = Log.i("[PV] [AI]", var70);
                } else {
                    int var72 = Log.i("[PV] [AI]", "NoiseSuppressor creation failed");
                    int var73 = Log.i("[PV] [AI]", "NoiseSuppressor is available but not created");
                    int var74 = Log.i("[PV] [AI]", "NoiseSuppressor is not available");
                }
            }
        }
        AudioRecord var75 = AudioInAEC.access$700(this.this$0);
        var75.startRecording();
        Process.setThreadPriority(-19);
        int var76 = Log.i("[PV] [AI]", "thread start");
        boolean var77 = AudioInAEC.access$1000(this.this$0);
        if (!var77) {
            if (this.this$0.buf != null) {
                AudioRecord var78 = AudioInAEC.access$700(this.this$0);
                int var79 = var78.read(this.this$0.buf, 0, this.this$0.buf.length);
                this.val$pushCallback.OnData();
            }
            continue;
            throw var80;
        }
        AudioRecord var81 = AudioInAEC.access$700(this.this$0);
        var81.stop();
        AcousticEchoCanceler var82 = AudioInAEC.access$600(this.this$0);
        if (var82 != null) {
            AcousticEchoCanceler var83 = AudioInAEC.access$600(this.this$0);
            var83.release();
            AcousticEchoCanceler var84 = AudioInAEC.access$602(this.this$0, null);
        }
        AutomaticGainControl var85 = AudioInAEC.access$800(this.this$0);
        if (var85 != null) {
            AutomaticGainControl var86 = AudioInAEC.access$800(this.this$0);
            var86.release();
            AutomaticGainControl var87 = AudioInAEC.access$802(this.this$0, null);
        }
        NoiseSuppressor var88 = AudioInAEC.access$900(this.this$0);
        if (var88 != null) {
            NoiseSuppressor var89 = AudioInAEC.access$900(this.this$0);
            var89.release();
            NoiseSuppressor var90 = AudioInAEC.access$902(this.this$0, null);
        }
        AudioRecord var91 = AudioInAEC.access$700(this.this$0);
        var91.release();
        AudioRecord var92 = AudioInAEC.access$702(this.this$0, null);
        this.val$pushCallback.OnStop();
        int var93 = Log.i("[PV] [AI]", "thread stop");
        return;
    }
}
