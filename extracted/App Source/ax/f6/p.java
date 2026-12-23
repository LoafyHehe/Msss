// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.f6.p (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.f6;

public final class p {

    public final String a;
    public final int b;

    public p(String p0, int p1) {
        Class var1 = p0.getClass();
        new Object();
        new Object().a = p0;
        new Object().b = p1;
        return;
    }

    public final boolean equals(Object p0) {
        if (this != p0) {
            // jump to target [offset 3]
        }
        return 1;
        if ((p0 instanceof p) != null && (p0 instanceof p) != 0) {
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
        return var1;
    }

    public final String toString() {
        new StringBuilder("WorkGenerationalId(workSpecId=");
        StringBuilder var2 = new StringBuilder("WorkGenerationalId(workSpecId=").append(this.a);
        StringBuilder var3 = new StringBuilder("WorkGenerationalId(workSpecId=").append(", generation=");
        StringBuilder var4 = new StringBuilder("WorkGenerationalId(workSpecId=").append(this.b);
        StringBuilder var5 = new StringBuilder("WorkGenerationalId(workSpecId=").append(41);
        String var6 = new StringBuilder("WorkGenerationalId(workSpecId=").toString();
        return var6;
    }
}
