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
        new Object();
        new Object().e = p0;
        k.d(p1);
        new Object().a = p1;
        new Object().b = p2;
        return;
    }

    public final boolean a() {
        if (this.c != null && this.c != 0) {
            // jump to target [offset 21]
        }
        this.c = 1;
        SharedPreferences var5 = this.e.m();
        boolean var6 = var5.getBoolean(this.a, this.b);
        this.d = var6;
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
