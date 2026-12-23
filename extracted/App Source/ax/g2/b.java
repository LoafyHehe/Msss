// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.g2.b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.g2;

import android.media.AudioFocusRequest;
import android.media.AudioManager;

public final class b {

    public static int a(AudioManager p0, AudioFocusRequest p1) {
        int var1 = p0.abandonAudioFocusRequest(p1);
        return var1;
    }

    public static int b(AudioManager p0, AudioFocusRequest p1) {
        int var1 = p0.requestAudioFocus(p1);
        return var1;
    }
}
