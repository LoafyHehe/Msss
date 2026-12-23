// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c3.f$d (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c3;

import java.io.IOException;

public final class f$d extends IOException {

    public final int q;

    public f$d(int p0) {
        this(p0, -9223372036854775807L, r3, -9223372036854775807L, r5);
        return;
    }

    public f$d(int p0, long p1, long p2) {
        StringBuilder var1 = new StringBuilder("Illegal clipping: ");
        String var2 = f$d.a(p0, p1, r5, p2, r7);
        StringBuilder var3 = var1.append(var2);
        String var4 = var1.toString();
        super(var4);
        this.q = p0;
        return;
    }

    private static String a(int p0, long p1, long p2) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 55]
        }
        if (p0 == 1) {
            // jump to target [offset 49]
        }
        if (p0 == 2) {
            // jump to target [offset 5]
        }
        return "unknown";
        if ("unknown" == null || "unknown" == 0) {
            // jump to target [offset 7]
        }
        if ("unknown" == null || "unknown" == 0) {
            // jump to target [offset 3]
        }
        a.g(0);
        StringBuilder var18 = new StringBuilder("start exceeds end. Start time: ");
        StringBuilder var19 = var18.append(p1, r5);
        StringBuilder var20 = var18.append(", End time: ");
        StringBuilder var21 = var18.append(p2, r7);
        String var22 = var18.toString();
        return var22;
        return "not seekable to start";
        return "invalid period count";
    }
}
