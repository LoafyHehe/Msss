// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.a9 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

public final class a9 {

    public final b9 a;
    public int b;
    public long c;

    public a9(b9 p0) {
        super();
        this.a = p0;
        this.b = 1;
        long var1 = this.a();
        this.c = var1;
        return;
    }

    public final long a() {
        k.g(this.a);
        Object var1 = a1.v.a(null);
        long var2 = var1.longValue();
        Object var3 = a1.w.a(null);
        long var4 = var3.longValue();
        if (1 < this.b) {
            if (this.b >= 0) {
            } else {
                continue;
            }
        }
        c var5 = this.a.g();
        Class var6 = var5.getClass();
        long var7 = System.currentTimeMillis();
        long var8 = Math.min(var2, r4, var4, 0);
        return (var8 + var7);
    }
}
