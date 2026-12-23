// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.la.c$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.la;

import android.graphics.Bitmap;
import ax.m0.o;

class c$b extends a$b {

    final o a;
    final c b;

    public c$b(c p0, o p1) {
        this.a = p1;
        this.b = p0;
        new a$b();
        return;
    }

    public void c(String p0, Bitmap p1, Bitmap p2, Bitmap p3) {
        MediaMetadataCompat var1 = c.e(this.b);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 80]
        }
        MediaMetadataCompat var5 = c.e(this.b);
        MediaDescriptionCompat var6 = var5.e();
        Uri var7 = var6.d();
        if (var7 == null || var7 == 0) {
            // jump to target [offset 64]
        }
        MediaMetadataCompat var11 = c.e(this.b);
        MediaDescriptionCompat var12 = var11.e();
        Uri var13 = var12.d();
        String var14 = var13.toString();
        boolean var15 = var14.equals(p0);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 40]
        }
        String var19 = c.b();
        array[idx] = "fetchBitmapFromURLAsync: set bitmap to ";
        array[idx] = p0;
        b.a(var19, new Object[2]);
        this.a.f(p2);
        s var24 = c.d(this.b);
        Notification var25 = this.a.a();
        var24.a(var25);
        return;
    }
}
