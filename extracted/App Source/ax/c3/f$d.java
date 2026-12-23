// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c3.f$d (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c3;

import java.io.IOException;

public final class f$d extends IOException {

    public final int q;

    public f$d(int p0) {
        new f$d(p0, -9223372036854775807L, r3, -9223372036854775807L, r5);
        return;
    }

    public f$d(int p0, long p1, long p2) {
        new StringBuilder("Illegal clipping: ");
        String var2 = f$d.a(p0, p1, r5, p2, r7);
        StringBuilder var3 = new StringBuilder("Illegal clipping: ").append(var2);
        String var4 = new StringBuilder("Illegal clipping: ").toString();
        new IOException(var4);
        new IOException(var4).q = p0;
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
        new StringBuilder("start exceeds end. Start time: ");
        StringBuilder var19 = new StringBuilder("start exceeds end. Start time: ").append(p1, r5);
        StringBuilder var20 = new StringBuilder("start exceeds end. Start time: ").append(", End time: ");
        StringBuilder var21 = new StringBuilder("start exceeds end. Start time: ").append(p2, r7);
        String var22 = new StringBuilder("start exceeds end. Start time: ").toString();
        return var22;
        return "not seekable to start";
        return "invalid period count";
    }
}
