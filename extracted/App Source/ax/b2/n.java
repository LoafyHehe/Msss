// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.b2.n (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.b2;

import android.os.Bundle;
import androidx.savedstate.a;
import ax.jp.j;

public final class n implements a$b {

    public final a a;
    public boolean b;
    public Bundle c;
    public final j d;

    public n(a p0, s p1) {
        Class var1 = p0.getClass();
        new Object();
        new Object().a = p0;
        new n$a(p1);
        new j(new n$a(p1));
        new Object().d = new j(new n$a(p1));
        return;
    }

    public final Bundle a() {
        new Bundle();
        if (this.c == null || this.c == 0) {
            // jump to target [offset 5]
        }
        new Bundle().putAll(this.c);
        Object var6 = this.d.getValue();
        Set var7 = var6.d.entrySet();
        Iterator var8 = var7.iterator();
        boolean var9 = var8.hasNext();
        if (var9 == null || var9 == 0) {
            // jump to target [offset 38]
        }
        Object var13 = var8.next();
        Object var14 = var13.getKey();
        Object var15 = var13.getValue();
        Bundle var16 = var15.e.a();
        boolean var17 = j.a(var16, Bundle.EMPTY);
        if (var17 != null && var17 != 0) {
            // jump to target [offset -36]
        }
        new Bundle().putBundle(var14, var16);
        this.b = 0;
        return new Bundle();
    }

    public final void b() {
        if (this.b != null && this.b != 0) {
            // jump to target [offset 40]
        }
        Bundle var4 = this.a.a("androidx.lifecycle.internal.SavedStateHandlesProvider");
        new Bundle();
        if (this.c == null || this.c == 0) {
            // jump to target [offset 5]
        }
        new Bundle().putAll(this.c);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 5]
        }
        new Bundle().putAll(var4);
        this.c = new Bundle();
        this.b = 1;
        Object var16 = this.d.getValue();
        return;
    }
}
