// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.f6.z$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.f6;

import ax.w5.l;

public final class z$a {

    public String a;
    public l b;

    public final boolean equals(Object p0) {
        if (this != p0) {
            // jump to target [offset 3]
        }
        return 1;
        if ((p0 instanceof z$a) != null && (p0 instanceof z$a) != 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var9 = j.a(this.a, p0.a);
        if (var9 != null && var9 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        if (this.b == p0.b) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    public final int hashCode() {
        int var1 = this.a.hashCode();
        int var2 = this.b.hashCode();
        return var2;
    }

    public final String toString() {
        new StringBuilder("IdAndState(id=");
        StringBuilder var2 = new StringBuilder("IdAndState(id=").append(this.a);
        StringBuilder var3 = new StringBuilder("IdAndState(id=").append(", state=");
        StringBuilder var4 = new StringBuilder("IdAndState(id=").append(this.b);
        StringBuilder var5 = new StringBuilder("IdAndState(id=").append(41);
        String var6 = new StringBuilder("IdAndState(id=").toString();
        return var6;
    }
}
