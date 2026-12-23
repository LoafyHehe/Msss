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
        super();
        this.a = p0;
        n$a var4 = new n$a(p1);
        j var5 = new j(var4);
        this.d = var5;
        return;
    }

    public final Bundle a() {
        Bundle var1 = new Bundle();
        if (this.c == null || this.c == 0) {
            // jump to target [offset 5]
        }
        var1.putAll(this.c);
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
        var1.putBundle(var14, var16);
        this.b = 0;
        return var1;
    }

    public final void b() {
        if (this.b != null && this.b != 0) {
            // jump to target [offset 40]
        }
        Bundle var4 = this.a.a("androidx.lifecycle.internal.SavedStateHandlesProvider");
        Bundle var5 = new Bundle();
        if (this.c == null || this.c == 0) {
            // jump to target [offset 5]
        }
        var5.putAll(this.c);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 5]
        }
        var5.putAll(var4);
        this.c = var5;
        this.b = 1;
        Object var16 = this.d.getValue();
        return;
    }
}
