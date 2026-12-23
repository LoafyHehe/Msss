// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c1.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c1;

import android.system.StructStat;
import android.system.StructTimespec;
import android.view.accessibility.AccessibilityNodeInfo;
import android.window.OnBackInvokedDispatcher;
import ax.ts.i;
import ax.ts.l;
import java.io.FileInputStream;
import java.nio.channels.FileChannel;

public final class a implements l, k$a {

    public static StructTimespec a(StructStat p0) {
        return p0.st_atim;
    }

    public static AccessibilityNodeInfo$AccessibilityAction c() {
        return AccessibilityNodeInfo$AccessibilityAction.ACTION_SCROLL_UP;
    }

    public static OnBackInvokedDispatcher d(Object p0) {
        return p0;
    }

    public static String e(StringBuilder p0, String p1) {
        StringBuilder var1 = new StringBuilder(p1);
        StringBuilder var2 = var1.append(p0);
        String var3 = var1.toString();
        return var3;
    }

    public static FileChannel f(FileInputStream p0) {
        FileChannel var1 = p0.getChannel();
        FileChannel var2 = DesugarChannels.convertMaybeLegacyFileChannelFromLibrary(var1);
        return var2;
    }

    public static void g(AccessibilityNodeInfo p0, Duration p1) {
        Duration var1 = TimeConversions.convert(p1);
        p0.setMinDurationBetweenContentChanges(var1);
        return;
    }

    public static void h(Object p0, Object p1, Object p2) {
        StringBuilder var1 = new StringBuilder("Thread ");
        StringBuilder var2 = var1.append(p0);
        StringBuilder var3 = var1.append(p1);
        StringBuilder var4 = var1.append(p2);
        String var5 = var1.toString();
        AssertionError var6 = new AssertionError(var5);
        throw var6;
    }

    public static void i(Object p0, String p1) {
        StringBuilder var1 = new StringBuilder(p1);
        StringBuilder var2 = var1.append(p0);
        String var3 = var1.toString();
        String var4 = var3.toString();
        IllegalStateException var5 = new IllegalStateException(var4);
        throw var5;
    }

    public static void j(String p0) {
        IndexOutOfBoundsException var1 = new IndexOutOfBoundsException(p0);
        throw var1;
    }

    public static void k(String p0, int p1, String p2) {
        StringBuilder var1 = new StringBuilder(p0);
        StringBuilder var2 = var1.append(p1);
        String var3 = var1.toString();
        s.h(p2, var3);
        return;
    }

    public static void l(StringBuilder p0, Object p1, Throwable p2) {
        StringBuilder var1 = p0.append(p1);
        String var2 = p0.toString();
        r var3 = new r(var2, p2);
        throw var3;
    }

    public static void m(String p0) {
        j var1 = new j(p0);
        throw var1;
    }

    public static void n(String p0) {
        IOException var1 = new IOException(p0);
        throw var1;
    }

    public boolean b(i p0) {
        boolean var1 = Objects.nonNull(p0);
        return var1;
    }
}
