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
        HashMap var1 = new HashMap();
        this.a = var1;
        LinkedHashSet var2 = new LinkedHashSet();
        this.b = var2;
        this.c = false;
        return;
    }

    public static void a(Object p0) {
        if ((p0 instanceof Closeable)) {
            p0.close();
            return;
            g.j(var1);
        }
        return;
    }

    public void b() {
        return;
    }
}
