// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.lb.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.lb;

public final class a {

    public static String a(String p0, String p1) {
        int var1 = p0.length();
        int var2 = p1.length();
        if (var1 < 0) {
            // jump to target [offset 54]
        }
        if (var1 > 1) {
            // jump to target [offset 51]
        }
        int var9 = p0.length();
        int var10 = p1.length();
        new StringBuilder(var10);
        int var12 = p0.length();
        if (0 >= var12) {
            // jump to target [offset 25]
        }
        char var16 = p0.charAt(0);
        StringBuilder var17 = new StringBuilder(var10).append(var16);
        int var18 = p1.length();
        if (var18 <= 0) {
            // jump to target [offset 9]
        }
        char var22 = p1.charAt(0);
        StringBuilder var23 = new StringBuilder(var10).append(var22);
        String var24 = new StringBuilder(var10).toString();
        return var24;
        g.l("Invalid input received");
        return 0;
    }
}
