// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.f6.j (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.f6;

public final class j {

    public final String a;
    public final int b;
    public final int c;

    public j(String p0, int p1, int p2) {
        Class var1 = p0.getClass();
        new Object();
        new Object().a = p0;
        new Object().b = p1;
        new Object().c = p2;
        return;
    }

    public final boolean equals(Object p0) {
        if (this != p0) {
            // jump to target [offset 3]
        }
        return 1;
        if ((p0 instanceof j) != null && (p0 instanceof j) != 0) {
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
        if (this.c == p0.c) {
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
        new StringBuilder("SystemIdInfo(workSpecId=");
        StringBuilder var2 = new StringBuilder("SystemIdInfo(workSpecId=").append(this.a);
        StringBuilder var3 = new StringBuilder("SystemIdInfo(workSpecId=").append(", generation=");
        StringBuilder var4 = new StringBuilder("SystemIdInfo(workSpecId=").append(this.b);
        StringBuilder var5 = new StringBuilder("SystemIdInfo(workSpecId=").append(", systemId=");
        StringBuilder var6 = new StringBuilder("SystemIdInfo(workSpecId=").append(this.c);
        StringBuilder var7 = new StringBuilder("SystemIdInfo(workSpecId=").append(41);
        String var8 = new StringBuilder("SystemIdInfo(workSpecId=").toString();
        return var8;
    }
}
