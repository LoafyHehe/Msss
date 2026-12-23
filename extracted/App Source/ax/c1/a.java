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
        new StringBuilder(p1);
        StringBuilder var2 = new StringBuilder(p1).append(p0);
        String var3 = new StringBuilder(p1).toString();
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
        new StringBuilder("Thread ");
        StringBuilder var2 = new StringBuilder("Thread ").append(p0);
        StringBuilder var3 = new StringBuilder("Thread ").append(p1);
        StringBuilder var4 = new StringBuilder("Thread ").append(p2);
        String var5 = new StringBuilder("Thread ").toString();
        new AssertionError(var5);
        throw new AssertionError(var5);
    }

    public static void i(Object p0, String p1) {
        new StringBuilder(p1);
        StringBuilder var2 = new StringBuilder(p1).append(p0);
        String var3 = new StringBuilder(p1).toString();
        String var4 = var3.toString();
        new IllegalStateException(var4);
        throw new IllegalStateException(var4);
    }

    public static void j(String p0) {
        new IndexOutOfBoundsException(p0);
        throw new IndexOutOfBoundsException(p0);
    }

    public static void k(String p0, int p1, String p2) {
        new StringBuilder(p0);
        StringBuilder var2 = new StringBuilder(p0).append(p1);
        String var3 = new StringBuilder(p0).toString();
        s.h(p2, var3);
        return;
    }

    public static void l(StringBuilder p0, Object p1, Throwable p2) {
        StringBuilder var1 = p0.append(p1);
        String var2 = p0.toString();
        new r(var2, p2);
        throw new r(var2, p2);
    }

    public static void m(String p0) {
        new j(p0);
        throw new j(p0);
    }

    public static void n(String p0) {
        new IOException(p0);
        throw new IOException(p0);
    }

    public boolean b(i p0) {
        boolean var1 = Objects.nonNull(p0);
        return var1;
    }
}
