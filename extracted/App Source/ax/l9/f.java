// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.l9.f (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.l9;

public class f extends j {

    private final s X;

    public f(String p0, s p1, String p2) {
        new j(p0, p2);
        new j(p0, p2).X = p1;
        return;
    }

    public static String a(String p0, s p1, Object p2) {
        StringBuilder var1 = g.e("Exception in ", p0);
        if (p2 == null || p2 == 0) {
            // jump to target [offset 10]
        }
        StringBuilder var5 = var1.append(": ");
        StringBuilder var6 = var1.append(p2);
        if (p1 == null || p1 == 0) {
            // jump to target [offset 15]
        }
        StringBuilder var10 = var1.append(" (user message: ");
        StringBuilder var11 = var1.append(p1);
        StringBuilder var12 = var1.append(")");
        String var13 = var1.toString();
        return var13;
    }

    public s b() {
        return this.X;
    }
}
