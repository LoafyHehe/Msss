// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.b9.e$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.b9;

import ax.i8.k;

class e$a {

    private final Class a;
    final Class b;
    final k c;

    public e$a(Class p0, Class p1, k p2) {
        super();
        this.a = p0;
        this.b = p1;
        this.c = p2;
        return;
    }

    public boolean a(Class p0, Class p1) {
        boolean var1 = this.a.isAssignableFrom(p0);
        if (var1) {
            boolean var2 = p1.isAssignableFrom(this.b);
            if (var2) {
                return true;
            }
        }
        return false;
    }
}
