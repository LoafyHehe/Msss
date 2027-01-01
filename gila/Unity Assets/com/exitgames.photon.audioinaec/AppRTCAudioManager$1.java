// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.exitgames.photon.audioinaec.AppRTCAudioManager$1 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.exitgames.photon.audioinaec;

class AppRTCAudioManager$1 implements AudioManager$OnAudioFocusChangeListener {

    final AppRTCAudioManager this$0;

    AppRTCAudioManager$1(AppRTCAudioManager p0) {
        this.this$0 = p0;
        super();
        return;
    }

    public void onAudioFocusChange(int p0) {
        if (p0 != -3) {
            if (p0 != -2) {
                if (p0 != -1) {
                    if (p0 != 1) {
                        if (p0 != 2) {
                            if (p0 != 3) {
                                if (p0 == 4) { break; }
                            }
                        }
                    }
                }
            }
        }
        String var1 = "onAudioFocusChange: ".concat("AUDIOFOCUS_LOSS_TRANSIENT_CAN_DUCK");
        int var2 = Log.d("[PV] [AI] AppRTCAudioManager", var1);
        return;
    }
}
