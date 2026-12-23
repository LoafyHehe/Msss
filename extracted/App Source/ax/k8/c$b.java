// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k8.c$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k8;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;

class c$b implements d {

    private static final String[] b;
    private final ContentResolver a;

    static {
        c$b.b = tmp;
        return;
    }

    public c$b(ContentResolver p0) {
        new Object();
        new Object().a = p0;
        return;
    }

    public Cursor a(Uri p0) {
        String var1 = p0.getLastPathSegment();
        Cursor var2 = this.a.query(MediaStore$Video$Thumbnails.EXTERNAL_CONTENT_URI, c$b.b, "kind = 1 AND video_id = ?", var1, 0);
        return var2;
    }
}
