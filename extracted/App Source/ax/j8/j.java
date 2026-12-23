// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.j8.j (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.j8;

import android.content.ContentResolver;
import android.net.Uri;
import ax.f8.g;
import ax.i8.a;

public abstract class j implements b {

    private final ContentResolver X;
    private Object Y;
    private final Uri q;

    public j(ContentResolver p0, Uri p1) {
        new Object();
        new Object().X = p0;
        new Object().q = p1;
        return;
    }

    public void b() {
        if (this.Y == null || this.Y == 0) {
            // jump to target [offset 5]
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

    public final void e(g p0, b$a p1) {
        Object var1 = this.f(this.q, this.X);
        this.Y = var1;
        p1.i(var1);
        return;
        boolean var5 = Log.isLoggable("LocalUriFetcher", 3);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 7]
        }
        int var9 = Log.d("LocalUriFetcher", "Failed to open Uri", var1);
        p1.c(var1);
        return;
    }

    public abstract Object f(Uri p0, ContentResolver p1);
}
