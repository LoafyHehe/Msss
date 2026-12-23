// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k8.c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k8;

import android.content.Context;
import android.net.Uri;
import ax.f8.g;
import ax.i8.a;
import ax.j8.b;
import java.io.InputStream;

public class c implements b {

    private final e X;
    private InputStream Y;
    private final Uri q;

    public c(Uri p0, e p1) {
        new Object();
        new Object().q = p0;
        new Object().X = p1;
        return;
    }

    private static c c(Context p0, Uri p1, d p2) {
        c var1 = c.c(p0);
        b var2 = var1.e();
        c var3 = c.c(p0);
        h var4 = var3.j();
        List var5 = var4.d();
        ContentResolver var6 = p0.getContentResolver();
        new e(var5, p2, var2, var6);
        new c(p1, new e(var5, p2, var2, var6));
        return new c(p1, new e(var5, p2, var2, var6));
    }

    public static c f(Context p0, Uri p1) {
        ContentResolver var1 = p0.getContentResolver();
        new c$a(var1);
        c var3 = c.c(p0, p1, new c$a(var1));
        return var3;
    }

    public static c g(Context p0, Uri p1) {
        ContentResolver var1 = p0.getContentResolver();
        new c$b(var1);
        c var3 = c.c(p0, p1, new c$b(var1));
        return var3;
    }

    private InputStream h() {
        InputStream var1 = this.X.b(this.q);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 11]
        }
        int var5 = this.X.a(this.q);
        if (-1 == -1) {
            // jump to target [offset 8]
        }
        new e(var1, -1);
        return new e(var1, -1);
        return var1;
    }

    public Class a() {
        return InputStream.class;
    }

    public void b() {
        if (this.Y == null || this.Y == 0) {
            // jump to target [offset 5]
        }
        this.Y.close();
        return;
    }

    public void cancel() {
        return;
    }

    public a d() {
        return a.q;
    }

    public void e(g p0, b$a p1) {
        InputStream var1 = this.h();
        this.Y = var1;
        p1.i(var1);
        return;
        boolean var5 = Log.isLoggable("MediaStoreThumbFetcher", 3);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 7]
        }
        int var9 = Log.d("MediaStoreThumbFetcher", "Failed to find thumbnail file", var1);
        p1.c(var1);
        return;
    }
}
