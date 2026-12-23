// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.i3.y$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.i3;

import android.hardware.display.DisplayManager;
import android.view.Display;

final class y$b implements DisplayManager$DisplayListener {

    private final DisplayManager a;
    final y b;

    public y$b(y p0, DisplayManager p1) {
        this.b = p0;
        new Object();
        new Object().a = p1;
        return;
    }

    private Display a() {
        Display var1 = this.a.getDisplay(0);
        return var1;
    }

    public void b() {
        Handler var1 = l0.A();
        this.a.registerDisplayListener(this, var1);
        Display var3 = this.a();
        y.a(this.b, var3);
        return;
    }

    public void c() {
        this.a.unregisterDisplayListener(this);
        return;
    }

    public void onDisplayAdded(int p0) {
        return;
    }

    public void onDisplayChanged(int p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 11]
        }
        Display var4 = this.a();
        y.a(this.b, var4);
        return;
    }

    public void onDisplayRemoved(int p0) {
        return;
    }
}
