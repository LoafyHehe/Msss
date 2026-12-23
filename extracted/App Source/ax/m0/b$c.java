// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.m0.b$c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.m0;

import android.app.Activity;

public final class b$c {

    public static boolean a(Activity p0) {
        boolean var1 = p0.isLaunchedFromBubble();
        return var1;
    }

    public static boolean b(Activity p0, String p1) {
        Application var1 = p0.getApplication();
        PackageManager var2 = var1.getPackageManager();
        array[idx] = String.class;
        Method var4 = PackageManager.class.getMethod("shouldShowRequestPermissionRationale", new Class[1]);
        array[idx] = p1;
        Object var6 = var4.invoke(var2, new Object[1]);
        boolean var7 = var6.booleanValue();
        return var7;
        boolean var9 = var7.shouldShowRequestPermissionRationale(p1);
        return var9;
    }
}
