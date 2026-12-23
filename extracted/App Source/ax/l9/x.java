// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.l9.x (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.l9;

import java.util.concurrent.TimeUnit;

public class x extends j {

    private final long X;

    public x(String p0, String p1) {
        new x(p0, p1, 0L, r4, TimeUnit.MILLISECONDS);
        return;
    }

    public x(String p0, String p1, long p2, TimeUnit p3) {
        new j(p0, p1);
        long var2 = p3.toMillis(p2, r4);
        new j(p0, p1).X = var2;
        return;
    }

    public long a() {
        return this.X;
    }
}
