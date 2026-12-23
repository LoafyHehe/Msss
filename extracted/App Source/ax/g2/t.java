// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.g2.t (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.g2;

public class t {

    public final String a;
    public final int b;
    public final int c;

    public t(String p0, int p1, int p2) {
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
        if ((p0 instanceof t) != null && (p0 instanceof t) != 0) {
            // jump to target [offset 3]
        }
        return 0;
        if (this.b < 0) {
            // jump to target [offset 17]
        }
        if (p0.b >= 0) {
            // jump to target [offset 3]
        }
        boolean var15 = TextUtils.equals(this.a, p0.a);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 7]
        }
        if (this.b != p0.b) {
            // jump to target [offset 5]
        }
        if (this.c != p0.c) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
        boolean var27 = TextUtils.equals(this.a, var15);
        if (var27 == null || var27 == 0) {
            // jump to target [offset 5]
        }
        if (this.c != p0.c) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public final int hashCode() {
        Integer var1 = Integer.valueOf(this.c);
        array[idx] = this.a;
        array[idx] = var1;
        int var4 = Objects.hash(new Object[2]);
        return var4;
    }
}
