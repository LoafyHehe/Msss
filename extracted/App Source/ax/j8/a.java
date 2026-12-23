// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.j8.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.j8;

import android.content.res.AssetManager;
import ax.f8.g;
import ax.i8.a;

public abstract class a implements b {

    private final AssetManager X;
    private Object Y;
    private final String q;

    public a(AssetManager p0, String p1) {
        new Object();
        new Object().X = p0;
        new Object().q = p1;
        return;
    }

    public void b() {
        if (this.Y != null && this.Y != 0) {
            // jump to target [offset 3]
        }
        this.c(this.Y);
        return;
    }

    public abstract void c(Object p0);

    public void cancel() {
        return;
    }

    public a d() {
        return a.q;
    }

    public void e(g p0, b$a p1) {
        Object var1 = this.f(this.X, this.q);
        this.Y = var1;
        p1.i(var1);
        return;
        boolean var5 = Log.isLoggable("AssetPathFetcher", 3);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 7]
        }
        int var9 = Log.d("AssetPathFetcher", "Failed to load data from asset manager", var1);
        p1.c(var1);
        return;
    }

    public abstract Object f(AssetManager p0, String p1);
}
