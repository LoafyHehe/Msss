// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.j2.j (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.j2;

public final class j {

    public static final j e;
    private static final String f;
    private static final String g;
    private static final String h;
    private static final String i;
    public final int a;
    public final int b;
    public final int c;
    public final String d;

    static {
        new j$b(0);
        j var2 = new j$b(0).e();
        j.e = var2;
        String var4 = l0.G0(0);
        j.f = var4;
        String var6 = l0.G0(1);
        j.g = var6;
        String var8 = l0.G0(2);
        j.h = var8;
        String var10 = l0.G0(3);
        j.i = var10;
        return;
    }

    private j(j$b p0) {
        new Object();
        int var2 = j$b.a(p0);
        new Object().a = var2;
        int var4 = j$b.b(p0);
        new Object().b = var4;
        int var6 = j$b.c(p0);
        new Object().c = var6;
        String var8 = j$b.d(p0);
        new Object().d = var8;
        return;
    }

    public j(j$b p0, j$a p1) {
        new j(p0);
        return;
    }

    public boolean equals(Object p0) {
        if (this != p0) {
            // jump to target [offset 3]
        }
        return 1;
        if ((p0 instanceof j) != null && (p0 instanceof j) != 0) {
            // jump to target [offset 3]
        }
        return 0;
        if (this.a != p0.a) {
            // jump to target [offset 25]
        }
        if (this.b != p0.b) {
            // jump to target [offset 19]
        }
        if (this.c != p0.c) {
            // jump to target [offset 13]
        }
        boolean var18 = Objects.equals(this.d, p0.d);
        if (var18 == null || var18 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public int hashCode() {
        if (this.d != null && this.d != 0) {
            // jump to target [offset 4]
        }
        int var4 = 0.hashCode();
        return 527;
    }
}
