// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d7.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d7;

import com.alphainventor.filemanager.musicplayer.FullScreenPlayerActivity;
import java.util.function.Consumer;

public final class a implements Consumer {

    public final FullScreenPlayerActivity a;
    public final String b;

    public a(FullScreenPlayerActivity p0, String p1) {
        new Object();
        new Object().a = p0;
        new Object().b = p1;
        return;
    }

    public final void accept(Object p0) {
        FullScreenPlayerActivity.I(this.a, this.b, p0);
        return;
    }

    public Consumer andThen(Consumer p0) {
        Consumer var1 = Consumer$-CC.$default$andThen(this, p0);
        return var1;
    }
}
