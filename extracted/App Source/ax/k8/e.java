// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k8.e (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k8;

import android.content.ContentResolver;
import android.net.Uri;
import ax.m8.b;
import java.io.InputStream;
import java.util.List;

class e {

    private static final a f;
    private final a a;
    private final d b;
    private final b c;
    private final ContentResolver d;
    private final List e;

    static {
        new a();
        e.f = new a();
        return;
    }

    public e(List p0, a p1, d p2, b p3, ContentResolver p4) {
        new Object();
        new Object().a = p1;
        new Object().b = p2;
        new Object().c = p3;
        new Object().d = p4;
        new Object().e = p0;
        return;
    }

    public e(List p0, d p1, b p2, ContentResolver p3) {
        new e(p0, e.f, p1, p2, p3);
        return;
    }

    public int a(Uri p0) {
        InputStream var1 = this.d.openInputStream(p0);
        int var2 = g.a(this.e, var1, this.c);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 5]
        }
        var1.close();
        return var2;
        boolean var8 = Log.isLoggable("ThumbStreamOpener", 3);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 17]
        }
        new StringBuilder("Failed to open uri: ");
        StringBuilder var13 = new StringBuilder("Failed to open uri: ").append(var2);
        String var14 = new StringBuilder("Failed to open uri: ").toString();
        int var15 = Log.d("ThumbStreamOpener", var14, this.e);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 5]
        }
        var1.close();
        return -1;
        if (var1 == null || var1 == 0) {
            // jump to target [offset 5]
        }
        var1.close();
        throw -1;
    }

    public InputStream b(Uri p0) {
        Cursor var1 = this.b.a(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 102]
        }
        boolean var5 = var1.moveToFirst();
        if (var5 != null && var5 != 0) {
            // jump to target [offset 3]
        }
        String var9 = var1.getString(0);
        boolean var10 = TextUtils.isEmpty(var9);
        if (var10 == null || var10 == 0) {
            // jump to target [offset 6]
        }
        var1.close();
        return 0;
        File var16 = this.a.b(var9);
        boolean var17 = this.a.a(var16);
        if (var17 == null || var17 == 0) {
            // jump to target [offset 21]
        }
        long var21 = this.a.c(var16);
        if (r6 <= 0) {
            // jump to target [offset 9]
        }
        Uri var25 = Uri.fromFile(var16);
        var1.close();
        if (0 == null || 0 == 0) {
            // jump to target [offset 36]
        }
        InputStream var30 = this.d.openInputStream(0);
        return var30;
        new StringBuilder("NPE opening uri: ");
        StringBuilder var33 = new StringBuilder("NPE opening uri: ").append(0);
        String var34 = new StringBuilder("NPE opening uri: ").toString();
        new FileNotFoundException(var34);
        Throwable var36 = new FileNotFoundException(var34).initCause(var30);
        throw var36;
        return new FileNotFoundException(var34);
        var36.close();
        throw new FileNotFoundException(var34);
        if (var36 == null || var36 == 0) {
            // jump to target [offset 5]
        }
        var36.close();
        return new FileNotFoundException(var34);
    }
}
