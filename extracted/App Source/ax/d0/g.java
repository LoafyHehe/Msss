// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d0.g (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d0;

import ax.ag.b0;
import ax.ag.f;
import ax.j2.o;
import java.util.HashMap;
import java.util.UUID;

public final class g implements f, r$b {

    public static AccessibilityNodeInfo$AccessibilityAction b() {
        return AccessibilityNodeInfo$AccessibilityAction.ACTION_SCROLL_DOWN;
    }

    public static StringBuilder c(String p0) {
        StringBuilder var1 = new StringBuilder();
        StringBuilder var2 = var1.append(p0);
        return var1;
    }

    public static StringBuilder e(String p0, String p1) {
        StringBuilder var1 = new StringBuilder(p0);
        StringBuilder var2 = var1.append(p1);
        return var1;
    }

    public static UUID f() {
        return StorageManager.UUID_DEFAULT;
    }

    public static void g(int p0, String p1) {
        StringBuilder var1 = new StringBuilder(p1);
        StringBuilder var2 = var1.append(p0);
        String var3 = var1.toString();
        IOException var4 = new IOException(var3);
        throw var4;
    }

    public static void h(int p0, HashMap p1, String p2, int p3, String p4) {
        Integer var1 = Integer.valueOf(p0);
        Object var2 = p1.put(p2, var1);
        Integer var3 = Integer.valueOf(p3);
        Object var4 = p1.put(p4, var3);
        return;
    }

    public static void i(String p0) {
        NullPointerException var1 = new NullPointerException(p0);
        throw var1;
    }

    public static void j(Throwable p0) {
        RuntimeException var1 = new RuntimeException(p0);
        throw var1;
    }

    public static StringBuilder k(String p0, String p1) {
        StringBuilder var1 = new StringBuilder();
        StringBuilder var2 = var1.append(p0);
        StringBuilder var3 = var1.append(p1);
        return var1;
    }

    public static void l(String p0) {
        IllegalArgumentException var1 = new IllegalArgumentException(p0);
        throw var1;
    }

    public static void m(Throwable p0) {
        j var1 = new j(p0);
        throw var1;
    }

    public void a(Object p0, o p1) {
        p0.F1(p0, p1);
        return;
    }

    public Object d(b0 p0) {
        i var1 = TransportRegistrar.b(p0);
        return var1;
    }
}
