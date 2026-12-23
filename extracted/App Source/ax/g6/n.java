// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.g6.n (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.g6;

import android.content.Context;
import androidx.work.a;

public final class n {

    public static final String a;

    static {
        String var1 = g.g("ProcessUtils");
        n.a = var1;
        return;
    }

    public static final boolean a(Context p0, a p1) {
        Class var1 = p0.getClass();
        Class var2 = p1.getClass();
        if (Build$VERSION.SDK_INT < 28) {
            // jump to target [offset 9]
        }
        String var6 = a.a.a();
        ClassLoader var7 = m.class.getClassLoader();
        Class var8 = Class.forName("android.app.ActivityThread", 0, var7);
        Method var9 = var8.getDeclaredMethod("currentProcessName", 0);
        var9.setAccessible(1);
        Object var11 = var9.invoke(0, 0);
        Class var12 = var11.getClass();
        if ((var11 instanceof String) == null || (var11 instanceof String) == 0) {
            // jump to target [offset 18]
        }
        g var16 = g.e();
        var16.b(n.a, "Unable to check ActivityThread for processName", var11);
        int var18 = Process.myPid();
        Object var19 = p0.getSystemService("activity");
        Class var20 = var19.getClass();
        List var21 = var19.getRunningAppProcesses();
        if (var21 == null || var21 == 0) {
            // jump to target [offset 31]
        }
        Iterator var25 = var21.iterator();
        boolean var26 = var25.hasNext();
        if (var26 == null || var26 == 0) {
            // jump to target [offset 14]
        }
        Object var30 = var25.next();
        if (var30.pid != var18) {
            // jump to target [offset -15]
        }
        if (var11 == null || var11 == 0) {
            // jump to target [offset 4]
        }
        ApplicationInfo var37 = p0.getApplicationInfo();
        boolean var38 = j.a(var11.processName, var37.processName);
        return var38;
    }
}
