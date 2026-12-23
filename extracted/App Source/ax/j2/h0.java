// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.j2.h0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.j2;

import android.view.Surface;

public final class h0 {

    public final Surface a;
    public final int b;
    public final int c;
    public final int d;
    public final boolean e;

    public h0(Surface p0, int p1, int p2) {
        new h0(p0, p1, p2, 0);
        return;
    }

    public h0(Surface p0, int p1, int p2, int p3) {
        new h0(p0, p1, p2, p3, 0);
        return;
    }

    public h0(Surface p0, int p1, int p2, int p3, boolean p4) {
        new Object();
        if (p3 == null || p3 == 0) {
            // jump to target [offset 17]
        }
        if (p3 == 90) {
            // jump to target [offset 13]
        }
        if (p3 == 180) {
            // jump to target [offset 9]
        }
        if (p3 != 270) {
            // jump to target [offset 3]
        }
        a.b(1, "orientationDegrees must be 0, 90, 180, or 270");
        new Object().a = p0;
        new Object().b = p1;
        new Object().c = p2;
        new Object().d = p3;
        new Object().e = p4;
        return;
    }

    public boolean equals(Object p0) {
        if (this != p0) {
            // jump to target [offset 3]
        }
        return 1;
        if ((p0 instanceof h0) != null && (p0 instanceof h0) != 0) {
            // jump to target [offset 3]
        }
        return 0;
        if (this.b != p0.b) {
            // jump to target [offset 31]
        }
        if (this.c != p0.c) {
            // jump to target [offset 25]
        }
        if (this.d != p0.d) {
            // jump to target [offset 19]
        }
        if (this.e != p0.e) {
            // jump to target [offset 13]
        }
        boolean var21 = this.a.equals(p0.a);
        if (var21 == null || var21 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public int hashCode() {
        int var1 = this.a.hashCode();
        return var1;
    }
}
