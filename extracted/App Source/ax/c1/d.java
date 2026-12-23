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
        new Object();
        return;
    }

    public d1 a(View p0, d1 p1) {
        d1 var1 = w1.a(this.a, p0, p1);
        return var1;
    }

    public boolean b(g p0, int p1, Bundle p2) {
        if (Build$VERSION.SDK_INT < 25) {
            // jump to target [offset 47]
        }
        if (p1 == null || p1 == 0) {
            // jump to target [offset 44]
        }
        p0.a.b();
        Object var8 = p0.a.e();
        if (p2 != null && p2 != 0) {
            // jump to target [offset 8]
        }
        new Bundle();
        new Bundle(new Bundle());
        new Bundle(new Bundle()).putParcelable("androidx.core.view.extra.INPUT_CONTENT_INFO", var8);
        int var15 = Log.w("InputConnectionCompat", "Can't insert content from IME; requestPermission() failed", p0);
        return 0;
        ClipDescription var17 = p0.a.c();
        Uri var18 = p0.a.a();
        new ClipData$Item(var18);
        new ClipData(var17, new ClipData$Item(var18));
        if (Build$VERSION.SDK_INT < 31) {
            // jump to target [offset 8]
        }
        new d$a(new ClipData(var17, new ClipData$Item(var18)), 2);
        new Object();
        new Object().a = new ClipData(var17, new ClipData$Item(var18));
        new Object().b = 2;
        Uri var28 = p0.a.d();
        new Object().a(var28);
        new Object().setExtras("Can't insert content from IME; requestPermission() failed");
        d var31 = new Object().build();
        d var32 = l0.o(this.a, var31);
        if (var32 != null && var32 != 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }
}
