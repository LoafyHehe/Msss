// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.h5.b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.h5;

import android.os.Bundle;
import androidx.savedstate.a;

public final class b {

    public final c a;
    public final a b;
    public boolean c;

    public b(c p0) {
        new Object();
        new Object().a = p0;
        new a();
        new Object().b = new a();
        return;
    }

    public final void a() {
        e var1 = this.a.getLifecycle();
        e$b var2 = var1.b();
        if (var2 != e$b.X) {
            // jump to target [offset 36]
        }
        new Recreator(this.a);
        var1.a(new Recreator(this.a));
        if (this.b.b != null && this.b.b != 0) {
            // jump to target [offset 16]
        }
        new a(this.b);
        var1.a(new a(this.b));
        this.b.b = 1;
        this.c = 1;
        return;
        d.u("SavedStateRegistry was already attached.");
        return;
        d.u("Restarter must be created only during owner's initialization stage");
        return;
    }

    public final void b(Bundle p0) {
        if (this.c != null && this.c != 0) {
            // jump to target [offset 5]
        }
        this.a();
        e var5 = this.a.getLifecycle();
        e$b var6 = var5.b();
        int var7 = var6.compareTo(e$b.Z);
        if (var7 >= 0) {
            // jump to target [offset 40]
        }
        if (this.b.b == null || this.b.b == 0) {
            // jump to target [offset 28]
        }
        if (this.b.d != null && this.b.d != 0) {
            // jump to target [offset 18]
        }
        if (p0 == null || p0 == 0) {
            // jump to target [offset 9]
        }
        Bundle var20 = p0.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key");
        this.b.c = 0;
        this.b.d = 1;
        return;
        d.u("SavedStateRegistry was already restored.");
        return;
        d.u("You must call performAttach() before calling performRestore(Bundle).");
        return;
        e$b var28 = this.b.b();
        a.m(var28, "performRestore cannot be called when owner is ");
        return;
    }

    public final void c(Bundle p0) {
        Class var1 = p0.getClass();
        new Bundle();
        if (this.b.c == null || this.b.c == 0) {
            // jump to target [offset 5]
        }
        new Bundle().putAll(this.b.c);
        new b$d(this.b.a);
        Object var8 = this.b.a.Y.put(new b$d(this.b.a), Boolean.FALSE);
        boolean var9 = new b$d(this.b.a).hasNext();
        if (var9 == null || var9 == 0) {
            // jump to target [offset 28]
        }
        Object var13 = new b$d(this.b.a).next();
        Object var14 = var13.getKey();
        Object var15 = var13.getValue();
        Bundle var16 = var15.a();
        new Bundle().putBundle(var14, var16);
        boolean var18 = new Bundle().isEmpty();
        if (var18 != null && var18 != 0) {
            // jump to target [offset 7]
        }
        p0.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", new Bundle());
        return;
    }
}
