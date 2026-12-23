// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d7.w1 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d7;

import com.alphainventor.filemanager.musicplayer.PlaybackControlsFragment;
import java.util.function.Consumer;

public final class w1 implements Consumer {

    public final PlaybackControlsFragment a;
    public final String b;

    public w1(PlaybackControlsFragment p0, String p1) {
        new Object();
        new Object().a = p0;
        new Object().b = p1;
        return;
    }

    public final void accept(Object p0) {
        PlaybackControlsFragment.O2(this.a, this.b, p0);
        return;
    }

    public Consumer andThen(Consumer p0) {
        Consumer var1 = Consumer$-CC.$default$andThen(this, p0);
        return var1;
    }
}
