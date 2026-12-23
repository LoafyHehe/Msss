// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.g2.a$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.g2;

import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.os.Handler;

public final class a$a {

    public static AudioFocusRequest a(int p0, AudioAttributes p1, boolean p2, AudioManager$OnAudioFocusChangeListener p3, Handler p4) {
        new AudioFocusRequest$Builder(p0);
        AudioFocusRequest$Builder var2 = new AudioFocusRequest$Builder(p0).setAudioAttributes(p1);
        AudioFocusRequest$Builder var3 = var2.setWillPauseWhenDucked(p2);
        AudioFocusRequest$Builder var4 = var3.setOnAudioFocusChangeListener(p3, p4);
        AudioFocusRequest var5 = var4.build();
        return var5;
    }
}
