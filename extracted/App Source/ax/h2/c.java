// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.h2.c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.h2;

import android.widget.RemoteViews;
import ax.m0.l;
import ax.m0.q;

public final class c extends q {

    public int[] e;
    public MediaSessionCompat$Token f;

    public final void b(l p0) {
        if (Build$VERSION.SDK_INT < 34) {
            // jump to target [offset 30]
        }
        Notification$MediaStyle var4 = a.a();
        Notification$MediaStyle var5 = b.a(var4, 0, 0, 0, Boolean.FALSE);
        Notification$MediaStyle var6 = a.b(var5, this.e, this.f);
        a.d(p0.a, var6);
        return;
        Notification$MediaStyle var9 = a.a();
        Notification$MediaStyle var10 = a.b(var9, this.e, this.f);
        a.d(p0.a.a, var10);
        return;
    }

    public final RemoteViews d(l p0) {
        return 0;
    }

    public final RemoteViews e(l p0) {
        return 0;
    }
}
