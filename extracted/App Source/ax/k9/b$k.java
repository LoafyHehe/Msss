// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k9.b$k (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k9;

import java.util.List;

class b$k implements b$g {

    private List a;

    public b$k(List p0) {
        new Object();
        new Object().a = p0;
        return;
    }

    public boolean a(b$q p0, g$l0 p1) {
        Iterator var1 = this.a.iterator();
        boolean var2 = var1.hasNext();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 16]
        }
        Object var6 = var1.next();
        boolean var7 = b.l(p0, var6, p1);
        if (var7 == null || var7 == 0) {
            // jump to target [offset -16]
        }
        return 0;
        return 1;
    }

    public int b() {
        Iterator var1 = this.a.iterator();
        boolean var2 = var1.hasNext();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 14]
        }
        Object var6 = var1.next();
        if (var6.b <= -2147483648) {
            // jump to target [offset -14]
        }
        return var6.b;
    }

    public String toString() {
        new StringBuilder("not(");
        StringBuilder var2 = new StringBuilder("not(").append(this.a);
        StringBuilder var3 = new StringBuilder("not(").append(")");
        String var4 = new StringBuilder("not(").toString();
        return var4;
    }
}
