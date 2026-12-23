// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c3.d0$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c3;

public final class d0$b {

    public final Object a;
    public final int b;
    public final int c;
    public final long d;
    public final int e;

    public d0$b(Object p0) {
        new d0$b(p0, -1L, r1);
        return;
    }

    public d0$b(Object p0, int p1, int p2, long p3) {
        new d0$b(p0, p1, p2, p3, r5, -1);
        return;
    }

    private d0$b(Object p0, int p1, int p2, long p3, int p4) {
        new Object();
        new Object().a = p0;
        new Object().b = p1;
        new Object().c = p2;
        new Object().d = p3;
        new Object().e = p4;
        return;
    }

    public d0$b(Object p0, long p1) {
        new d0$b(p0, -1, -1, p1, r5, -1);
        return;
    }

    public d0$b(Object p0, long p1, int p2) {
        new d0$b(p0, -1, -1, p1, r5, p2);
        return;
    }

    public d0$b a(Object p0) {
        boolean var1 = this.a.equals(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 3]
        }
        return this;
        new d0$b(p0, this.b, this.c, this.d, r6, this.e);
        return new d0$b(p0, this.b, this.c, this.d, r6, this.e);
    }

    public boolean b() {
        if (this.b == -1) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public boolean equals(Object p0) {
        if (this != p0) {
            // jump to target [offset 3]
        }
        return 1;
        if ((p0 instanceof d0$b) != null && (p0 instanceof d0$b) != 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var9 = this.a.equals(p0.a);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 29]
        }
        if (this.b != p0.b) {
            // jump to target [offset 23]
        }
        if (this.c != p0.c) {
            // jump to target [offset 17]
        }
        if (this.c != null && this.c != 0) {
            // jump to target [offset 9]
        }
        if (this.e != p0.e) {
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
