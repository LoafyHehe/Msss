// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.g2.q (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.g2;

public final class q {

    public t a;

    public q(String p0, int p1, int p2) {
        new Object();
        if (p0 == null || p0 == 0) {
            // jump to target [offset 39]
        }
        boolean var5 = TextUtils.isEmpty(p0);
        if (var5 != null && var5 != 0) {
            // jump to target [offset 27]
        }
        if (Build$VERSION.SDK_INT < 28) {
            // jump to target [offset 13]
        }
        new t(p0, p1, p2);
        r.a(p1, p2, p0);
        new Object().a = new t(p0, p1, p2);
        return;
        new t(p0, p1, p2);
        new Object().a = new t(p0, p1, p2);
        return;
        g.l("packageName should be nonempty");
        throw new t(p0, p1, p2);
        g.i("package shouldn't be null");
        throw new t(p0, p1, p2);
    }

    public final boolean equals(Object p0) {
        if (this != p0) {
            // jump to target [offset 4]
        }
        return 1;
        if ((1 instanceof q) != null && (1 instanceof q) != 0) {
            // jump to target [offset 4]
        }
        return 0;
        boolean var9 = this.a.equals(0.a);
        return var9;
    }

    public final int hashCode() {
        int var1 = this.a.hashCode();
        return var1;
    }
}
