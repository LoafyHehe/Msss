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
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof b)) {
            return false;
        }
        if (this.a != p0.a) {
            return false;
        }
        if (this.b != p0.b) {
            return false;
        }
        if (this.c != p0.c) {
            return false;
        }
        if (this.d != p0.d) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        if (this.a) {
        }
        if (this.b) {
        }
        if (this.c) {
        }
        if (this.d) {
        } else {
        }
        return ((((((1 * 1) + 1) * ((1 * 1) + 1)) + 1) * ((((1 * 1) + 1) * ((1 * 1) + 1)) + 1)) + this.d);
    }

    public final String toString() {
        StringBuilder var1 = new StringBuilder("NetworkState(isConnected=");
        var1.append(this.a);
        var1.append(", isValidated=");
        var1.append(this.b);
        var1.append(", isMetered=");
        var1.append(this.c);
        var1.append(", isNotRoaming=");
        var1.append(this.d);
        var1.append(41);
        String var2 = var1.toString();
        return var2;
    }
}
