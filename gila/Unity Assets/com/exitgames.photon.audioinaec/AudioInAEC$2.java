// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.exitgames.photon.audioinaec.AudioInAEC$2 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.exitgames.photon.audioinaec;

class AudioInAEC$2 implements Runnable {

    final AudioInAEC this$0;

    AudioInAEC$2(AudioInAEC p0) {
        this.this$0 = p0;
        super();
        return;
    }

    public void run() {
        AudioRecord var1 = AudioInAEC.access$700(this.this$0);
        if (var1 != null) {
            Thread.sleep(1L);
            continue;
            StringBuilder var3 = new StringBuilder("Stop(): ");
            var3.append(var2);
            String var4 = var3.toString();
            int var5 = Log.e("[PV] [AI]", var4);
        }
        AudioInAEC$AudioChangeReceiver var6 = AudioInAEC.access$200(this.this$0);
        if (var6 != null) {
            Activity var7 = AudioInAEC.access$1100(this.this$0);
            Context var8 = var7.getApplicationContext();
            AudioInAEC$AudioChangeReceiver var9 = AudioInAEC.access$200(this.this$0);
            var8.unregisterReceiver(var9);
        }
        AppRTCAudioManager var10 = AudioInAEC.access$400(this.this$0);
        if (var10 != null) {
            AppRTCAudioManager var11 = AudioInAEC.access$400(this.this$0);
            var11.stop();
        }
        return;
    }
}
