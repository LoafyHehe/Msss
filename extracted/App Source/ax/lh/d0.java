// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.lh.d0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.lh;

public final class d0 {

    public static final String a;
    public static final String b;

    static {
        String var1 = c0.b();
        byte[] var2 = var1.getBytes(a.b);
        Class var3 = var2.getClass();
        String var4 = Base64.encodeToString(var2, 10);
        String var5 = e.b("firebase_session_", var4, "_data");
        d0.a = var5;
        String var7 = e.b("firebase_session_", var4, "_settings");
        d0.b = var7;
        return;
    }
}
