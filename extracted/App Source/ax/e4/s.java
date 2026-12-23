// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.e4.s (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.e4;

public final class s {

    public final boolean a;
    public final String b;
    public final m0$a c;
    public final int d;
    public final byte[] e;

    public s(boolean p0, String p1, int p2, byte[] p3, int p4, int p5, byte[] p6) {
        new Object();
        if (p2 != null && p2 != 0) {
            // jump to target [offset 4]
        }
        if (p6 != null && p6 != 0) {
            // jump to target [offset 3]
        }
        a.a(1);
        new Object().a = p0;
        new Object().b = p1;
        new Object().d = p2;
        new Object().e = p6;
        int var13 = s.a(p1);
        new m0$a(var13, p3, p4, p5);
        new Object().c = new m0$a(var13, p3, p4, p5);
        return;
    }

    private static int a(String p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        return 1;
        int var5 = p0.hashCode();
        boolean var6 = p0.equals("cens");
        if (var6 != null && var6 != 0) {
            // jump to target [offset 3]
        }
        boolean var10 = p0.equals("cenc");
        if (var10 != null && var10 != 0) {
            // jump to target [offset 3]
        }
        boolean var14 = p0.equals("cbcs");
        if (var14 != null && var14 != 0) {
            // jump to target [offset 3]
        }
        boolean var18 = p0.equals("cbc1");
        if (var18 != null && var18 != 0) {
            // jump to target [offset 3]
        }
        new StringBuilder("Unsupported protection scheme type '");
        StringBuilder var23 = new StringBuilder("Unsupported protection scheme type '").append(p0);
        StringBuilder var24 = new StringBuilder("Unsupported protection scheme type '").append("'. Assuming AES-CTR crypto mode.");
        String var25 = new StringBuilder("Unsupported protection scheme type '").toString();
        s.h("TrackEncryptionBox", var25);
        return 1;
        return "Unsupported protection scheme type '";
    }
}
