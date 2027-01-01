// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.k (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;

public final class k extends AudioDeviceCallback {

    public final AudioDeviceObserver a;

    public k(AudioDeviceObserver p0) {
        this.a = p0;
        super();
        return;
    }

    public final void onAudioDevicesAdded(AudioDeviceInfo[] p0) {
        boolean var1 = AudioDeviceObserver.-$$Nest$fgetb(this.a);
        this.a.AndroidAudioDeviceListChanged();
        return;
    }

    public final void onAudioDevicesRemoved(AudioDeviceInfo[] p0) {
        boolean var1 = AudioDeviceObserver.-$$Nest$fgetb(this.a);
        this.a.AndroidAudioDeviceListChanged();
        return;
    }
}
