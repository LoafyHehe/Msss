// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.z0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

public final class z0 {

    public static final Object f;
    public final String a;
    public final l0 b;
    public final Object c;
    public final Object d;
    public Object e;

    static {
        Object var1 = new Object();
        z0.f = var1;
        return;
    }

    public z0(String p0, Object p1, l0 p2) {
        super();
        Object var1 = new Object();
        this.d = var1;
        this.e = null;
        this.a = p0;
        this.c = p1;
        this.b = p2;
        return;
    }

    public final Object a(Object p0) {
        if (p0 != null) {
            return p0;
        }
        if (r0.q0 == null) {
            return this.c;
        }
        boolean var1 = c.o();
        if (var1) {
            if (this.e == null) {
            } else {
                return this.e;
                Iterator var3 = a1.a.iterator();
                boolean var4 = var3.hasNext();
                if (var4) {
                    Object var5 = var3.next();
                    boolean var6 = c.o();
                    if (!var6) {
                        if (var5.b != null) {
                            Object var7 = var5.b.a();
                        } else {
                            var5.e = null;
                            continue;
                            throw var8;
                            IllegalStateException var9 = new IllegalStateException("Refreshing flag cache must be done on a worker thread.");
                            throw var9;
                        }
                    }
                }
                if (this.b == null) {
                } else {
                    Object var10 = this.b.a();
                }
                return var10;
            }
        }
        throw var2;
        throw var11;
    }
}
