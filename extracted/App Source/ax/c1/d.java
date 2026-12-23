// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c1.d (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c1;

import android.os.Bundle;
import android.view.View;
import ax.y0.d1;
import ax.y0.x;

public final class d implements x {

    public final Object a;

    public d(Object p0) {
        this.a = p0;
        super();
        return;
    }

    public d1 a(View p0, d1 p1) {
        d1 var1 = w1.a(this.a, p0, p1);
        return var1;
    }

    public boolean b(g p0, int p1, Bundle p2) {
        if (Build$VERSION.SDK_INT >= 25) {
            if ((p1 & 1) != 0) {
                p0.a.b();
                Object var1 = p0.a.e();
                if (p2 == null) {
                    Bundle var2 = new Bundle();
                } else {
                    Bundle var3 = new Bundle(p2);
                }
                var3.putParcelable("androidx.core.view.extra.INPUT_CONTENT_INFO", var1);
                int var5 = Log.w("InputConnectionCompat", "Can't insert content from IME; requestPermission() failed", var4);
                return false;
            }
        }
        ClipDescription var6 = p0.a.c();
        Uri var7 = p0.a.a();
        ClipData$Item var8 = new ClipData$Item(var7);
        ClipData var9 = new ClipData(var6, var8);
        if (Build$VERSION.SDK_INT >= 31) {
            d$a var10 = new d$a(var9, 2);
        } else {
            Object var11 = new Object();
            var11.a = var9;
            var11.b = 2;
        }
        Uri var12 = p0.a.d();
        var11.a(var12);
        var11.setExtras(p2);
        d var13 = var11.build();
        d var14 = l0.o(this.a, var13);
        if (var14 == null) {
            return true;
        }
        return false;
    }
}
