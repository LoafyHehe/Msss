// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d3.d (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d3;

import ax.j2.s;
import ax.o2.f;
import ax.o2.j;

public abstract class d extends b {

    public final long j;

    public d(f p0, j p1, s p2, int p3, Object p4, long p5, long p6, long p7) {
        super(p0, p1, 1, p2, p3, p4, p5, p6);
        Object var1 = a.e(p2);
        this.j = p7;
        return;
    }

    public long g() {
        if (Long.compare(this.j, -1L) != 0) {
            return (this.j + 1L);
        }
        return -1L;
    }
}
