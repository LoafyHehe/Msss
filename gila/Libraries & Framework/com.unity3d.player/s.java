// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.s (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

import android.window.OnBackInvokedDispatcher;
import com.unity3d.player.a.e;
import com.unity3d.player.a.x;

public final class s extends x {

    public e d;
    public final OnBackInvokedDispatcher e;
    public final int f;

    public s(OnBackInvokedDispatcher p0, int p1, Runnable p2) {
        super(p2);
        this.d = null;
        this.f = p1;
        this.e = p0;
        return;
    }

    public static x a(Object p0, int p1, Runnable p2) {
        if (PlatformSupport.TIRAMISU_SUPPORT) {
            if (!(p0 instanceof Activity)) {
                if (!(p0 instanceof Dialog)) { break; }
            }
            OnBackInvokedDispatcher var1 = f.a(p0);
            s var2 = new s(var1, p1, p2);
        } else {
            x var3 = new x(p2);
        }
        var3.registerOnBackPressedCallback();
        return var3;
    }

    public void registerOnBackPressedCallback() {
        if (this.a == null) {
            super.registerOnBackPressedCallback();
            if (PlatformSupport.TIRAMISU_SUPPORT) {
                e var1 = new e(this.a);
                this.d = var1;
                f.a(this.e, this.f, var1);
            }
        }
        return;
    }

    public void unregisterOnBackPressedCallback() {
        if (this.a != null) {
            if (PlatformSupport.TIRAMISU_SUPPORT) {
                f.a(this.e, this.d);
                this.d = null;
            }
            super.unregisterOnBackPressedCallback();
        }
        return;
    }
}
