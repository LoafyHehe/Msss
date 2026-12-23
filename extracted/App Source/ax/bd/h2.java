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
        super();
        Object var1 = Objects.requireNonNull(p0);
        this.e = p0;
        k.d(p1);
        this.a = p1;
        this.b = ((int) p2);
        return;
    }

    public final long a() {
        if (!this.c) {
            this.c = true;
            SharedPreferences var1 = this.e.m();
            long var2 = var1.getLong(this.a, ((long) this.b));
            this.d = var2;
        }
        return this.d;
    }

    public final void b(long p0) {
        SharedPreferences var1 = this.e.m();
        SharedPreferences$Editor var2 = var1.edit();
        SharedPreferences$Editor var3 = var2.putLong(this.a, p0);
        var2.apply();
        this.d = p0;
        return;
    }
}
