// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.i8.i (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.i8;

import java.security.MessageDigest;

public final class i {

    private static final i$b e;
    private final Object a;
    private final i$b b;
    private final String c;
    private byte[] d;

    static {
        new i$a();
        i.e = new i$a();
        return;
    }

    public i(String p0, Object p1, i$b p2) {
        new Object();
        String var2 = h.b(p0);
        new Object().c = var2;
        new Object().a = p1;
        Object var5 = h.d(p2);
        new Object().b = var5;
        return;
    }

    public static i a(String p0, Object p1, i$b p2) {
        new i(p0, p1, p2);
        return new i(p0, p1, p2);
    }

    private static i$b b() {
        return i.e;
    }

    private byte[] d() {
        if (this.d != null && this.d != 0) {
            // jump to target [offset 12]
        }
        byte[] var4 = this.c.getBytes(h.a);
        this.d = var4;
        return this.d;
    }

    public static i e(String p0) {
        i$b var1 = i.b();
        new i(p0, 0, var1);
        return new i(p0, 0, var1);
    }

    public static i f(String p0, Object p1) {
        i$b var1 = i.b();
        new i(p0, p1, var1);
        return new i(p0, p1, var1);
    }

    public Object c() {
        return this.a;
    }

    public boolean equals(Object p0) {
        if ((p0 instanceof i) == null || (p0 instanceof i) == 0) {
            // jump to target [offset 13]
        }
        boolean var4 = this.c.equals(p0.c);
        return var4;
        return 0;
    }

    public void g(Object p0, MessageDigest p1) {
        byte[] var1 = this.d();
        this.b.a(var1, p0, p1);
        return;
    }

    public int hashCode() {
        int var1 = this.c.hashCode();
        return var1;
    }

    public String toString() {
        new StringBuilder("Option{key='");
        String var2 = d.e(new StringBuilder("Option{key='"), this.c, "'}");
        return var2;
    }
}
