// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: androidx.activity.ImmLeaksCleaner (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package androidx.activity;

import android.app.Activity;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;

final class ImmLeaksCleaner implements LifecycleEventObserver {

    private static final int INIT_FAILED = 2;
    private static final int INIT_SUCCESS = 1;
    private static final int NOT_INITIALIAZED;
    private static Field sHField;
    private static Field sNextServedViewField;
    private static int sReflectedFieldsInitialized;
    private static Field sServedViewField;
    private Activity mActivity;

    static {
        return;
    }

    ImmLeaksCleaner(Activity p0) {
        super();
        this.mActivity = p0;
        return;
    }

    private static void initializeReflectiveFields() {
        ImmLeaksCleaner.sReflectedFieldsInitialized = 2;
        Field var1 = InputMethodManager.class.getDeclaredField("mServedView");
        ImmLeaksCleaner.sServedViewField = var1;
        var1.setAccessible(true);
        Field var2 = InputMethodManager.class.getDeclaredField("mNextServedView");
        ImmLeaksCleaner.sNextServedViewField = var2;
        var2.setAccessible(true);
        Field var3 = InputMethodManager.class.getDeclaredField("mH");
        ImmLeaksCleaner.sHField = var3;
        var3.setAccessible(true);
        ImmLeaksCleaner.sReflectedFieldsInitialized = 1;
        return;
    }

    public void onStateChanged(LifecycleOwner p0, Lifecycle$Event p1) {
        if (p1 != Lifecycle$Event.ON_DESTROY) {
            return;
        }
        if (ImmLeaksCleaner.sReflectedFieldsInitialized == 0) {
            ImmLeaksCleaner.initializeReflectiveFields();
        }
        if (ImmLeaksCleaner.sReflectedFieldsInitialized == 1) {
            Object var1 = this.mActivity.getSystemService("input_method");
            Object var2 = ImmLeaksCleaner.sHField.get(var1);
            if (var2 == null) {
                return;
            }
            Object var3 = ImmLeaksCleaner.sServedViewField.get(var1);
            if (var3 == null) {
                return;
            }
            boolean var4 = var3.isAttachedToWindow();
            if (var4) {
                return;
            }
            ImmLeaksCleaner.sNextServedViewField.set(var1, null);
            boolean var5 = var1.isActive();
            return;
            return;
            return;
            throw var6;
        }
        return;
    }
}
