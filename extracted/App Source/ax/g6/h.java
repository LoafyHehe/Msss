// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.g6.h (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.g6;

import androidx.work.impl.WorkDatabase;

public final class h {

    public final Object a;

    public h() {
        new Object();
        Looper var2 = Looper.getMainLooper();
        if (Build$VERSION.SDK_INT < 28) {
            // jump to target [offset 7]
        }
        Handler var6 = f.a(var2);
        array[idx] = Looper.class;
        array[idx] = Handler$Callback.class;
        array[idx] = Boolean.TYPE;
        Constructor var10 = Handler.class.getDeclaredConstructor(new Class[3]);
        array[idx] = var6;
        array[idx] = 0;
        array[idx] = Boolean.TRUE;
        Object var14 = var10.newInstance(new Object[3]);
        Throwable var15 = var14.getCause();
        if ((var15 instanceof RuntimeException) != null && (var15 instanceof RuntimeException) != 0) {
            // jump to target [offset 13]
        }
        if ((var15 instanceof Error) == null || (var15 instanceof Error) == 0) {
            // jump to target [offset 5]
        }
        throw var15;
        g.j(var15);
        throw 0;
        throw var15;
        int var26 = Log.w("HandlerCompat", "Unable to invoke Handler(Looper, Callback, boolean) constructor", 0);
        new Handler(var15);
        new Object().a = new Handler(var15);
        return;
    }

    public h(WorkDatabase p0) {
        Class var1 = p0.getClass();
        new Object();
        new Object().a = p0;
        return;
    }
}
