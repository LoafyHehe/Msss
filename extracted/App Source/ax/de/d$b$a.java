// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.de.d$b$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.de;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;

public final class d$b$a implements OnBackAnimationCallback {

    public final b a;
    public final d$b b;

    public d$b$a(d$b p0, b p1) {
        new Object();
        new Object().b = p0;
        new Object().a = p1;
        return;
    }

    public final void onBackCancelled() {
        if (this.b.a == null || this.b.a == 0) {
            // jump to target [offset 7]
        }
        this.a.d();
        return;
    }

    public final void onBackInvoked() {
        this.a.c();
        return;
    }

    public final void onBackProgressed(BackEvent p0) {
        if (this.b.a == null || this.b.a == 0) {
            // jump to target [offset 12]
        }
        new b(p0);
        this.a.b(new b(p0));
        return;
    }

    public final void onBackStarted(BackEvent p0) {
        if (this.b.a == null || this.b.a == 0) {
            // jump to target [offset 12]
        }
        new b(p0);
        this.a.a(new b(p0));
        return;
    }
}
