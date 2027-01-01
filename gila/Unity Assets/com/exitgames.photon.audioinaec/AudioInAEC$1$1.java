// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.exitgames.photon.audioinaec.AudioInAEC$1$1 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.exitgames.photon.audioinaec;

import java.util.Set;

class AudioInAEC$1$1 implements AppRTCAudioManager$AudioManagerEvents {

    final AudioInAEC$1 this$1;

    AudioInAEC$1$1(AudioInAEC$1 p0) {
        this.this$1 = p0;
        super();
        return;
    }

    public void onAudioDeviceChanged(AppRTCAudioManager$AudioDevice p0, Set p1) {
        AudioInAEC.access$500(this.this$1.this$0, p0, p1);
        return;
    }
}
