// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.b2.q (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.b2;

import java.util.HashMap;
import java.util.LinkedHashSet;

public abstract class q {

    public final HashMap a;
    public final LinkedHashSet b;
    public boolean c;

    public q() {
        super();
        HashMap var2 = new HashMap();
        this.a = var2;
        LinkedHashSet var4 = new LinkedHashSet();
        this.b = var4;
        this.c = 0;
        return;
    }

    public static void a(Object p0) {
        if ((p0 instanceof Closeable) == null || (p0 instanceof Closeable) == 0) {
            // jump to target [offset 12]
        }
        p0.close();
        return;
        g.j(p0);
        return;
    }

    public void b() {
        return;
    }
}
