// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.g8.a$e (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.g8;

import java.io.File;

public final class a$e {

    private final String a;
    private final long b;
    private final long[] c;
    private final File[] d;
    final a e;

    private a$e(a p0, String p1, long p2, File[] p3, long[] p4) {
        this.e = p0;
        new Object();
        new Object().a = p1;
        new Object().b = p2;
        new Object().d = p3;
        new Object().c = p4;
        return;
    }

    public a$e(a p0, String p1, long p2, File[] p3, long[] p4, a$a p5) {
        new a$e(p0, p1, p2, r4, p3, p4);
        return;
    }

    public File a(int p0) {
        return this.d[idx];
    }
}
