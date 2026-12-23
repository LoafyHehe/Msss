// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.f2 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

public final class f2 {

    public final String a;
    public final boolean b;
    public boolean c;
    public boolean d;
    public final k2 e;

    public f2(k2 p0, String p1, boolean p2) {
        super();
        this.e = p0;
        k.d(p1);
        this.a = p1;
        this.b = p2;
        return;
    }

    public final boolean a() {
        if (!this.c) {
            this.c = true;
            SharedPreferences var1 = this.e.m();
            boolean var2 = var1.getBoolean(this.a, this.b);
            this.d = var2;
        }
        return this.d;
    }

    public final void b(boolean p0) {
        SharedPreferences var1 = this.e.m();
        SharedPreferences$Editor var2 = var1.edit();
        SharedPreferences$Editor var3 = var2.putBoolean(this.a, p0);
        var2.apply();
        this.d = p0;
        return;
    }
}
