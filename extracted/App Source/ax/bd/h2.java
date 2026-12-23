// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.h2 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

public final class h2 {

    public final String a;
    public final int b;
    public boolean c;
    public long d;
    public final k2 e;

    public h2(k2 p0, String p1, long p2) {
        new Object();
        Object var2 = Objects.requireNonNull(p0);
        new Object().e = p0;
        k.d(p1);
        new Object().a = p1;
        new Object().b = p0;
        return;
    }

    public final long a() {
        if (this.c != null && this.c != 0) {
            // jump to target [offset 22]
        }
        this.c = 1;
        SharedPreferences var5 = this.e.m();
        long var6 = var5.getLong(this.a, this.b, r1);
        this.d = var6;
        return this.d;
    }

    public final void b(long p0) {
        SharedPreferences var1 = this.e.m();
        SharedPreferences$Editor var2 = var1.edit();
        SharedPreferences$Editor var3 = var2.putLong(this.a, p0, r4);
        var2.apply();
        this.d = p0;
        return;
    }
}
