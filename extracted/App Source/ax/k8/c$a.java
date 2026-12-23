// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k8.c$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k8;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;

class c$a implements d {

    private static final String[] b;
    private final ContentResolver a;

    static {
        c$a.b = tmp;
        return;
    }

    public c$a(ContentResolver p0) {
        new Object();
        new Object().a = p0;
        return;
    }

    public Cursor a(Uri p0) {
        String var1 = p0.getLastPathSegment();
        Cursor var2 = this.a.query(MediaStore$Images$Thumbnails.EXTERNAL_CONTENT_URI, c$a.b, "kind = 1 AND image_id = ?", var1, 0);
        return var2;
    }
}
