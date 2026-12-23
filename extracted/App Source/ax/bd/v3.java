// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.v3 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.os.Bundle;
import java.util.concurrent.Callable;

public final class v3 implements Callable {

    public final l9 a;
    public final Bundle b;
    public final e4 c;

    public v3(e4 p0, l9 p1, Bundle p2) {
        new Object();
        new Object().a = p1;
        new Object().b = p2;
        new Object().c = p0;
        return;
    }

    public final Object call() {
        this.c.e.A();
        List var2 = this.c.e.c0(this.b, this.a);
        return var2;
    }
}
