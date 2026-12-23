// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.de.d$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.de;

import android.view.View;
import android.window.OnBackInvokedCallback;

public class d$a {

    public OnBackInvokedCallback a;

    public OnBackInvokedCallback a(b p0) {
        Object var1 = Objects.requireNonNull(p0);
        new c(p0);
        return new c(p0);
    }

    public void b(b p0, View p1, boolean p2) {
        if (this.a == null || this.a == 0) {
            // jump to target [offset 3]
        }
        OnBackInvokedDispatcher var4 = p1.findOnBackInvokedDispatcher();
        if (var4 != null && var4 != 0) {
            // jump to target [offset 3]
        }
        return;
        OnBackInvokedCallback var9 = this.a(p0);
        this.a = var9;
        if (p2 == null || p2 == 0) {
            // jump to target [offset 6]
        }
        var4.registerOnBackInvokedCallback(0, var9);
        return;
    }

    public void c(View p0) {
        if (this.a != null && this.a != 0) {
            // jump to target [offset 3]
        }
        OnBackInvokedDispatcher var4 = p0.findOnBackInvokedDispatcher();
        if (var4 != null && var4 != 0) {
            // jump to target [offset 3]
        }
        return;
        var4.unregisterOnBackInvokedCallback(this.a);
        this.a = 0;
        return;
    }
}
