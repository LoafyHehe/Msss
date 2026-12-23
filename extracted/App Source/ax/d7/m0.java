// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d7.m0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d7;

import android.content.Context;
import java.util.concurrent.Callable;

public final class m0 implements Callable {

    public final Context a;
    public final w b;
    public final x c;

    public m0(Context p0, w p1, x p2) {
        new Object();
        new Object().a = p0;
        new Object().b = p1;
        new Object().c = p2;
        return;
    }

    public final Object call() {
        Uri var1 = q1.y(this.a, this.b, this.c);
        return var1;
    }
}
