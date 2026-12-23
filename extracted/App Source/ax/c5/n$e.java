// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c5.n$e (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c5;

class n$e {

    final n$d a;
    final n$d b;

    public n$e(n$d p0, n$d p1) {
        new Object();
        new Object().a = p0;
        new Object().b = p1;
        return;
    }

    public boolean equals(Object p0) {
        if ((p0 instanceof n$e) != null && (p0 instanceof n$e) != 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var5 = this.a.equals(p0.a);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 14]
        }
        boolean var9 = this.b.equals(p0.b);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public int hashCode() {
        int var1 = this.a.f();
        int var2 = this.b.f();
        return var1;
    }
}
