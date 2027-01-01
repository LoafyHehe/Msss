// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: org.fmod.FmodAndroidAudioManager$1 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package org.fmod;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

class FmodAndroidAudioManager$1 extends BroadcastReceiver {

    final FmodAndroidAudioManager a;

    FmodAndroidAudioManager$1(FmodAndroidAudioManager p0) {
        this.a = p0;
        super();
        return;
    }

    public final void onReceive(Context p0, Intent p1) {
        int var1 = p1.getIntExtra("android.media.extra.SCO_AUDIO_STATE", -1);
        if (var1 != 0) {
            if (var1 != 1) {
                return;
            }
            boolean var2 = FmodAndroidAudioManager.access$002(this.a, true);
            return;
        }
        boolean var3 = FmodAndroidAudioManager.access$002(this.a, false);
        return;
    }
}
