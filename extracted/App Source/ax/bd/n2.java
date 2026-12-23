// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.n2 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

public final class n2 {

    public final d3 a;

    public n2(b9 p0) {
        super();
        this.a = p0.u0;
        return;
    }

    public final boolean a() {
        b var1 = c.a(this.a.q);
        PackageInfo var2 = var1.b(128, "com.android.vending");
        if (var2.versionCode >= 80837300) {
            return true;
        }
        return false;
        d3.m(var2.versionCode.o0);
        var2.versionCode.o0.w0.b(var3, "Failed to retrieve Play Store version for Install Referrer");
        return false;
    }
}
