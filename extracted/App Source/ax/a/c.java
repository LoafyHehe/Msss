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
        StringBuilder var3 = var2.append(c.a);
        StringBuilder var4 = var2.append(46);
        StringBuilder var5 = var2.append(p1);
        String var6 = var2.toString();
        String var7 = var1[0].getFileName();
        int var8 = var1[0].getLineNumber();
        StackTraceElement var9 = new StackTraceElement(var6, "_", var7, var8);
        return var9;
    }
}
