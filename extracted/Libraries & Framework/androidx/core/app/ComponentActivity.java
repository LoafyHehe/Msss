// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: androidx.core.app.ComponentActivity (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package androidx.core.app;

import android.app.Activity;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.collection.SimpleArrayMap;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;

public class ComponentActivity extends Activity implements LifecycleOwner, KeyEventDispatcher$Component {

    private SimpleArrayMap mExtraDataMap;
    private LifecycleRegistry mLifecycleRegistry;

    public ComponentActivity() {
        super();
        SimpleArrayMap var1 = new SimpleArrayMap();
        this.mExtraDataMap = var1;
        LifecycleRegistry var2 = new LifecycleRegistry(this);
        this.mLifecycleRegistry = var2;
        return;
    }

    private static boolean shouldSkipDump(String[] p0) {
        if (p0 != null) {
            if (p0.length > 0) {
                int var1 = p0[0].hashCode();
                int var2 = p0[0].hashCode();
                switch (var2) { /* cases omitted */ }
                boolean var3 = p0[0].equals("--autofill");
                if (var3) {
                    boolean var4 = var3.equals("--contentcapture");
                    if (var4) {
                        boolean var5 = var4.equals("--translation");
                        if (var5) {
                        }
                    }
                }
                switch (0) { /* cases omitted */ }
                if (Build$VERSION.SDK_INT >= 26) {
                }
                return false;
                if (Build$VERSION.SDK_INT >= 29) {
                }
                return false;
                if (Build$VERSION.SDK_INT >= 31) {
                }
            }
        }
        return false;
    }

    public boolean dispatchKeyEvent(KeyEvent p0) {
        Window var1 = this.getWindow();
        View var2 = var1.getDecorView();
        if (var2 != null) {
            boolean var3 = KeyEventDispatcher.dispatchBeforeHierarchy(var2, p0);
            if (var3) {
                return true;
            }
        }
        boolean var4 = KeyEventDispatcher.dispatchKeyEvent(this, var2, this, p0);
        return var4;
    }

    public boolean dispatchKeyShortcutEvent(KeyEvent p0) {
        Window var1 = this.getWindow();
        View var2 = var1.getDecorView();
        if (var2 != null) {
            boolean var3 = KeyEventDispatcher.dispatchBeforeHierarchy(var2, p0);
            if (var3) {
                return true;
            }
        }
        boolean var4 = super.dispatchKeyShortcutEvent(p0);
        return var4;
    }

    @Deprecated
    public ComponentActivity$ExtraData getExtraData(Class p0) {
        Object var1 = this.mExtraDataMap.get(p0);
        return var1;
    }

    public Lifecycle getLifecycle() {
        return this.mLifecycleRegistry;
    }

    protected void onCreate(Bundle p0) {
        super.onCreate(p0);
        ReportFragment.injectIfNeededIn(this);
        return;
    }

    protected void onSaveInstanceState(Bundle p0) {
        this.mLifecycleRegistry.markState(Lifecycle$State.CREATED);
        super.onSaveInstanceState(p0);
        return;
    }

    @Deprecated
    public void putExtraData(ComponentActivity$ExtraData p0) {
        Class var1 = p0.getClass();
        Object var2 = this.mExtraDataMap.put(var1, p0);
        return;
    }

    protected final boolean shouldDumpInternalState(String[] p0) {
        boolean var1 = ComponentActivity.shouldSkipDump(p0);
        return (!var1);
    }

    public boolean superDispatchKeyEvent(KeyEvent p0) {
        boolean var1 = super.dispatchKeyEvent(p0);
        return var1;
    }
}
