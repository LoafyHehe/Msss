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
        n$a var2 = new n$a(p1);
        j var3 = new j(var2);
        this.d = var3;
        return;
    }

    public final Bundle a() {
        Bundle var1 = new Bundle();
        if (this.c != null) {
            var1.putAll(this.c);
        }
        Object var2 = this.d.getValue();
        Set var3 = var2.d.entrySet();
        Iterator var4 = var3.iterator();
        boolean var5 = var4.hasNext();
        if (var5) {
            Object var6 = var4.next();
            Object var7 = var6.getKey();
            Object var8 = var6.getValue();
            Bundle var9 = var8.e.a();
            boolean var10 = j.a(var9, Bundle.EMPTY);
            if (var10) { continue; }
            var1.putBundle(var7, var9);
            continue;
        }
        this.b = false;
        return var1;
    }

    public final void b() {
        if (!this.b) {
            Bundle var1 = this.a.a("androidx.lifecycle.internal.SavedStateHandlesProvider");
            Bundle var2 = new Bundle();
            if (this.c != null) {
                var2.putAll(this.c);
            }
            if (var1 != null) {
                var2.putAll(var1);
            }
            this.c = var2;
            this.b = true;
            Object var3 = this.d.getValue();
        }
        return;
    }
}
