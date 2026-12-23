// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.a.c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.a;

public final class c {

    private static final String a = "_COROUTINE";

    public static final StackTraceElement a(Throwable p0, String p1) {
        StackTraceElement var1 = c.b(p0, p1);
        return var1;
    }

    private static final StackTraceElement b(Throwable p0, String p1) {
        StackTraceElement[] var1 = p0.getStackTrace();
        StringBuilder var2 = new StringBuilder();
        var2.append(c.a);
        var2.append(46);
        var2.append(p1);
        String var3 = var2.toString();
        String var4 = var1[0].getFileName();
        int var5 = var1[0].getLineNumber();
        StackTraceElement var6 = new StackTraceElement(var3, "_", var4, var5);
        return var6;
    }
}
