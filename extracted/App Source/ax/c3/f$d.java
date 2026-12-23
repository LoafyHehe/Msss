// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c3.f$d (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c3;

import java.io.IOException;

public final class f$d extends IOException {

    public final int q;

    public f$d(int p0) {
        this(p0, -9223372036854775807L, -9223372036854775807L);
        return;
    }

    public f$d(int p0, long p1, long p2) {
        StringBuilder var1 = new StringBuilder("Illegal clipping: ");
        String var2 = f$d.a(p0, p1, p2);
        var1.append(var2);
        String var3 = var1.toString();
        super(var3);
        this.q = p0;
        return;
    }

    private static String a(int p0, long p1, long p2) {
        if (p0 != 0) {
            if (p0 != 1) {
                if (p0 != 2) {
                    return "unknown";
                }
                if (Long.compare(p1, -9223372036854775807L) != 0) {
                    if (Long.compare(p2, -9223372036854775807L) == 0) {
                    }
                }
                a.g(false);
                StringBuilder var1 = new StringBuilder("start exceeds end. Start time: ");
                var1.append(p1);
                var1.append(", End time: ");
                var1.append(p2);
                String var2 = var1.toString();
                return var2;
            }
            return "not seekable to start";
        }
        return "invalid period count";
    }
}
