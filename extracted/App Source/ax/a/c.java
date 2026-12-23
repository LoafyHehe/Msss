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
        new StringBuilder();
        StringBuilder var3 = new StringBuilder().append(c.a);
        StringBuilder var4 = new StringBuilder().append(46);
        StringBuilder var5 = new StringBuilder().append(p1);
        String var6 = new StringBuilder().toString();
        String var7 = var1[idx].getFileName();
        int var8 = var1[idx].getLineNumber();
        new StackTraceElement(var6, "_", var7, var8);
        return new StackTraceElement(var6, "_", var7, var8);
    }
}
