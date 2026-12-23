// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.go.o (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.go;

public final class o implements Runnable {

    public final Object X;
    public final byte q;

    public o(Object p0, byte p1) {
        this.q = p1;
        this.X = p0;
        new Object();
        return;
    }

    public final void run() {
        p0.i1(this.X);
        return;
        this.X.s(1);
        return;
        if (Build$VERSION.SDK_INT < 33) {
            // jump to target [offset 121]
        }
        new ComponentName(this.X, "androidx.appcompat.app.AppLocalesMetadataHolderService");
        PackageManager var9 = this.X.getPackageManager();
        int var10 = var9.getComponentEnabledSetting(new ComponentName(this.X, "androidx.appcompat.app.AppLocalesMetadataHolderService"));
        if (var10 == 1) {
            // jump to target [offset 104]
        }
        if (Build$VERSION.SDK_INT < 33) {
            // jump to target [offset 61]
        }
        Class var17 = g.p0.getClass();
        new b$a(g.p0);
        boolean var19 = new b$a(g.p0).hasNext();
        if (var19 == null || var19 == 0) {
            // jump to target [offset 27]
        }
        Object var23 = new b$a(g.p0).next();
        Object var24 = var23.get();
        if (var24 == null || var24 == 0) {
            // jump to target [offset -18]
        }
        Context var28 = var24.g();
        if (var28 == null || var28 == 0) {
            // jump to target [offset -24]
        }
        Object var32 = var28.getSystemService("locale");
        if (0 == null || 0 == 0) {
            // jump to target [offset 22]
        }
        LocaleList var36 = g$b.a(0);
        new j(var36);
        new g(new j(var36));
        if (g.Y == null || g.Y == 0) {
            // jump to target [offset 3]
        }
        boolean var42 = g.b.a.isEmpty();
        if (var42 == null || var42 == 0) {
            // jump to target [offset 19]
        }
        String var46 = f.b(this.X);
        Object var47 = this.X.getSystemService("locale");
        if (var47 == null || var47 == 0) {
            // jump to target [offset 9]
        }
        LocaleList var51 = g$a.a(var46);
        g$b.b(var47, var51);
        PackageManager var53 = this.X.getPackageManager();
        var53.setComponentEnabledSetting(new ComponentName(this.X, "androidx.appcompat.app.AppLocalesMetadataHolderService"), 1, 1);
        g.o0 = 1;
        return;
        y.x(this.X);
        return;
    }
}
