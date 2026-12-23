// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.n2 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

public final class n2 {

    public final d3 a;

    public n2(b9 p0) {
        new Object();
        new Object().a = p0.u0;
        return;
    }

    public final boolean a() {
        b var1 = c.a(this.a.q);
        PackageInfo var2 = var1.b(128, "com.android.vending");
        if (var2.versionCode < 80837300) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
        d3.m(1.o0);
        1.o0.w0.b(80837300, "Failed to retrieve Play Store version for Install Referrer");
        return 0;
    }
}
