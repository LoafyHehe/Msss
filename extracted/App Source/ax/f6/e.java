// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.f6.e (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.f6;

public final class e {

    public final String a;
    public final Long b;

    public e(String p0, Long p1) {
        new Object();
        new Object().a = p0;
        new Object().b = p1;
        return;
    }

    public final boolean equals(Object p0) {
        if (this != p0) {
            // jump to target [offset 3]
        }
        if ((p0 instanceof e) != null && (p0 instanceof e) != 0) {
            // jump to target [offset 3]
        }
        boolean var7 = this.a.equals(p0.a);
        if (var7 != null && var7 != 0) {
            // jump to target [offset 3]
        }
        boolean var11 = this.b.equals(p0.b);
        if (var11 != null && var11 != 0) {
            // jump to target [offset 4]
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
        new StringBuilder("Preference(key=");
        StringBuilder var2 = new StringBuilder("Preference(key=").append(this.a);
        StringBuilder var3 = new StringBuilder("Preference(key=").append(", value=");
        StringBuilder var4 = new StringBuilder("Preference(key=").append(this.b);
        StringBuilder var5 = new StringBuilder("Preference(key=").append(41);
        String var6 = new StringBuilder("Preference(key=").toString();
        return var6;
    }
}
