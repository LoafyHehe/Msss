// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c5.n$e (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c5;

class n$e {

    final n$d a;
    final n$d b;

    public n$e(n$d p0, n$d p1) {
        super();
        this.a = p0;
        this.b = p1;
        return;
    }

    public boolean equals(Object p0) {
        if (!(p0 instanceof n$e)) {
            return false;
        }
        boolean var1 = this.a.equals(p0.a);
        if (var1) {
            boolean var2 = this.b.equals(p0.b);
            if (var2) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int var1 = this.a.f();
        int var2 = this.b.f();
        return (var1 ^ var2);
    }
}
