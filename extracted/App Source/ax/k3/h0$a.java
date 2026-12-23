// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k3.h0$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k3;

public final class h0$a {

    public final i0 a;
    public final i0 b;

    public h0$a(i0 p0) {
        new h0$a(p0, p0);
        return;
    }

    public h0$a(i0 p0, i0 p1) {
        new Object();
        Object var2 = a.e(p0);
        new Object().a = var2;
        Object var4 = a.e(p1);
        new Object().b = var4;
        return;
    }

    public boolean equals(Object p0) {
        if (this != p0) {
            // jump to target [offset 3]
        }
        return 1;
        if (p0 == null || p0 == 0) {
            // jump to target [offset 34]
        }
        Class var8 = p0.getClass();
        if (h0$a.class == var8) {
            // jump to target [offset 3]
        }
        boolean var12 = this.a.equals(p0.a);
        if (var12 == null || var12 == 0) {
            // jump to target [offset 13]
        }
        boolean var16 = this.b.equals(p0.b);
        if (var16 == null || var16 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public int hashCode() {
        int var1 = this.a.hashCode();
        int var2 = this.b.hashCode();
        return var2;
    }

    public String toString() {
        new StringBuilder("[");
        StringBuilder var2 = new StringBuilder("[").append(this.a);
        boolean var3 = this.a.equals(this.b);
        if (var3 == null || var3 == 0) {
            // jump to target [offset 5]
        }
        new StringBuilder(", ");
        StringBuilder var8 = new StringBuilder(", ").append(this.b);
        String var9 = new StringBuilder(", ").toString();
        String var10 = d.e(new StringBuilder("["), var9, "]");
        return var10;
    }
}
