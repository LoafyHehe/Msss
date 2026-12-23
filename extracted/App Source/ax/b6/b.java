// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.b6.b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.b6;

public final class b {

    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;

    public b(boolean p0, boolean p1, boolean p2, boolean p3) {
        super();
        this.a = p0;
        this.b = p1;
        this.c = p2;
        this.d = p3;
        return;
    }

    public final boolean equals(Object p0) {
        if (this != p0) {
            // jump to target [offset 3]
        }
        return 1;
        if ((p0 instanceof b) != null && (p0 instanceof b) != 0) {
            // jump to target [offset 3]
        }
        return 0;
        if (this.a == p0.a) {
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
        if (this.d == p0.d) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    public final int hashCode() {
        if (this.a == null || this.a == 0) {
            // jump to target [offset 3]
        }
        if (this.b == null || this.b == 0) {
            // jump to target [offset 3]
        }
        if (this.c == null || this.c == 0) {
            // jump to target [offset 3]
        }
        if (this.d == null || this.d == 0) {
            // jump to target [offset 3]
        }
        return 1;
    }

    public final String toString() {
        StringBuilder var1 = new StringBuilder("NetworkState(isConnected=");
        StringBuilder var2 = var1.append(this.a);
        StringBuilder var3 = var1.append(", isValidated=");
        StringBuilder var4 = var1.append(this.b);
        StringBuilder var5 = var1.append(", isMetered=");
        StringBuilder var6 = var1.append(this.c);
        StringBuilder var7 = var1.append(", isNotRoaming=");
        StringBuilder var8 = var1.append(this.d);
        StringBuilder var9 = var1.append(41);
        String var10 = var1.toString();
        return var10;
    }
}
