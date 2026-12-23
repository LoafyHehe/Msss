// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.j2 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

public final class j2 {

    public final String a;
    public boolean b;
    public String c;
    public final k2 d;

    public j2(k2 p0, String p1) {
        new Object();
        new Object().d = p0;
        k.d(p1);
        new Object().a = p1;
        return;
    }

    public final String a() {
        if (this.b != null && this.b != 0) {
            // jump to target [offset 20]
        }
        this.b = 1;
        SharedPreferences var5 = this.d.m();
        String var6 = var5.getString(this.a, 0);
        this.c = var6;
        return this.c;
    }

    public final void b(String p0) {
        SharedPreferences var1 = this.d.m();
        SharedPreferences$Editor var2 = var1.edit();
        SharedPreferences$Editor var3 = var2.putString(this.a, p0);
        var2.apply();
        this.c = p0;
        return;
    }
}
