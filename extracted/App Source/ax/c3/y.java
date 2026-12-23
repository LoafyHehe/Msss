// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c3.y (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c3;

import android.net.Uri;
import ax.o2.j;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

public final class y {

    private static final AtomicLong h;
    public final long a;
    public final j b;
    public final Uri c;
    public final Map d;
    public final long e;
    public final long f;
    public final long g;

    static {
        new AtomicLong();
        y.h = new AtomicLong();
        return;
    }

    public y(long p0, j p1, long p2) {
        new y(p0, r2, p1, p1.a, Collections.EMPTY_MAP, p2, r7, 0L, r9, 0L, r11);
        return;
    }

    public y(long p0, j p1, Uri p2, Map p3, long p4, long p5, long p6) {
        new Object();
        new Object().a = p0;
        new Object().b = p1;
        new Object().c = p2;
        new Object().d = p3;
        new Object().e = p4;
        new Object().f = p5;
        new Object().g = p6;
        return;
    }

    public static long a() {
        long var1 = y.h.getAndIncrement();
        return var1;
    }
}
