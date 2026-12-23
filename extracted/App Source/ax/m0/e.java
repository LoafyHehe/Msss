// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.m0.e (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.m0;

import android.os.Handler;

public final class e {

    public static final Class a;
    public static final Field b;
    public static final Field c;
    public static final Method d;
    public static final Method e;
    public static final Method f;
    public static final Handler g;

    static {
        Looper var1 = Looper.getMainLooper();
        new Handler(var1);
        e.g = new Handler(var1);
        Class var4 = Class.forName("android.app.ActivityThread");
        e.a = 0;
        Field var6 = Activity.class.getDeclaredField("mMainThread");
        var6.setAccessible(1);
        e.b = 0;
        Field var9 = Activity.class.getDeclaredField("mToken");
        var9.setAccessible(1);
        e.c = 0;
        if (e.a != null && e.a != 0) {
            // jump to target [offset 4]
        }
        array[idx] = IBinder.class;
        array[idx] = Boolean.TYPE;
        array[idx] = String.class;
        Method var18 = 0.getDeclaredMethod("performStopActivity", new Class[3]);
        var18.setAccessible(1);
        e.d = var18;
        if (e.a != null && e.a != 0) {
            // jump to target [offset 4]
        }
        array[idx] = IBinder.class;
        array[idx] = Boolean.TYPE;
        Method var26 = 0.getDeclaredMethod("performStopActivity", new Class[2]);
        var26.setAccessible(1);
        e.e = var26;
        if (Build$VERSION.SDK_INT == 26) {
            // jump to target [offset 6]
        }
        if (Build$VERSION.SDK_INT != 27) {
            // jump to target [offset 49]
        }
        if (e.a != null && e.a != 0) {
            // jump to target [offset 3]
        }
        array[idx] = IBinder.class;
        array[idx] = List.class;
        array[idx] = List.class;
        array[idx] = Integer.TYPE;
        array[idx] = Boolean.TYPE;
        array[idx] = Configuration.class;
        array[idx] = Configuration.class;
        array[idx] = Boolean.TYPE;
        array[idx] = Boolean.TYPE;
        Method var47 = e.a.getDeclaredMethod("requestRelaunchActivity", new Class[9]);
        var47.setAccessible(1);
        e.f = var47;
        return;
    }
}
