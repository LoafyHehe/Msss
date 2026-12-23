// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.la.a$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.la;

import android.graphics.Bitmap;

public abstract class a$b {

    public a$b() {
        new Object();
        return;
    }

    public void a() {
        return;
    }

    public void b(String p0, Exception p1) {
        String var1 = a.a();
        String var2 = e.a("AlbumArtFetchListener: error while downloading ", p0);
        array[idx] = var2;
        b.b(var1, p1, new Object[1]);
        return;
    }

    public abstract void c(String p0, Bitmap p1, Bitmap p2, Bitmap p3);
}
