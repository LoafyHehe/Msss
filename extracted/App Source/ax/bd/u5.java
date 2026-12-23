// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.u5 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import java.util.Comparator;

public final class u5 implements Comparator {

    public static final u5 q;

    static {
        Object var1 = new Object();
        u5.q = var1;
        return;
    }

    public final int compare(Object p0, Object p1) {
        long var1 = p0.longValue();
        long var2 = p1.longValue();
        int var3 = Long.compare(var1, r1, var2, p1);
        return var3;
    }
}
