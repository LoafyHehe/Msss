// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.m0.i (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.m0;

import android.app.Activity;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.lifecycle.e;
import androidx.lifecycle.h;
import ax.a0.s;
import ax.b2.f;

public class i extends Activity implements f, j$a {

    private final s extraDataMap;
    private final h lifecycleRegistry;

    public i() {
        new Activity();
        new s();
        new Activity().extraDataMap = new s();
        new h(new Activity());
        new Activity().lifecycleRegistry = new h(new Activity());
        return;
    }

    private static void getExtraDataMap$annotations() {
        return;
    }

    private static void getLifecycleRegistry$annotations() {
        return;
    }

    private final boolean shouldSkipDump(String[] p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 93]
        }
        if (r1 != null && r1 != 0) {
            // jump to target [offset 3]
        }
        int var7 = p0[idx].hashCode();
        boolean var8 = p0[idx].equals("--autofill");
        if (var8 != null && var8 != 0) {
            // jump to target [offset 3]
        }
        if (Build$VERSION.SDK_INT < 26) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
        boolean var17 = Build$VERSION.SDK_INT.equals("--contentcapture");
        if (var17 != null && var17 != 0) {
            // jump to target [offset 3]
        }
        if (Build$VERSION.SDK_INT < 29) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
        boolean var26 = Build$VERSION.SDK_INT.equals("--list-dumpables");
        if (var26 != null && var26 != 0) {
            // jump to target [offset 12]
        }
        boolean var30 = var26.equals("--dump-dumpable");
        if (var30 != null && var30 != 0) {
            // jump to target [offset 3]
        }
        if (Build$VERSION.SDK_INT < 33) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
        boolean var39 = Build$VERSION.SDK_INT.equals("--translation");
        if (var39 != null && var39 != 0) {
            // jump to target [offset 3]
        }
        if (Build$VERSION.SDK_INT < 31) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public boolean dispatchKeyEvent(KeyEvent p0) {
        Class var1 = p0.getClass();
        Window var2 = this.getWindow();
        View var3 = var2.getDecorView();
        Class var4 = var3.getClass();
        boolean var5 = l0.d(var3, p0);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        boolean var10 = j.a(this, var3, this, 1);
        return var10;
    }

    public boolean dispatchKeyShortcutEvent(KeyEvent p0) {
        Class var1 = p0.getClass();
        Window var2 = this.getWindow();
        View var3 = var2.getDecorView();
        Class var4 = var3.getClass();
        boolean var5 = l0.d(var3, p0);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        boolean var10 = super.dispatchKeyShortcutEvent(1);
        return var10;
    }

    public i$a getExtraData(Class p0) {
        Class var1 = p0.getClass();
        Object var2 = this.extraDataMap.get(p0);
        return var2;
    }

    public e getLifecycle() {
        return this.lifecycleRegistry;
    }

    public void onCreate(Bundle p0) {
        super.onCreate(p0);
        l$a.b(this);
        return;
    }

    public void onSaveInstanceState(Bundle p0) {
        Class var1 = p0.getClass();
        Class var2 = this.lifecycleRegistry.getClass();
        this.lifecycleRegistry.e("setCurrentState");
        this.lifecycleRegistry.g(e$b.Y);
        super.onSaveInstanceState(p0);
        return;
    }

    public void putExtraData(i$a p0) {
        Class var1 = p0.getClass();
        Object var2 = this.extraDataMap.put(i$a.class, p0);
        return;
    }

    public final boolean shouldDumpInternalState(String[] p0) {
        boolean var1 = this.shouldSkipDump(p0);
        return var1;
    }

    public boolean superDispatchKeyEvent(KeyEvent p0) {
        Class var1 = p0.getClass();
        boolean var2 = super.dispatchKeyEvent(p0);
        return var2;
    }
}
