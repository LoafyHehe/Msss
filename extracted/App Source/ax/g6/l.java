// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.g6.l (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.g6;

import android.content.Context;

public final class l {

    public static final String a;

    static {
        String var1 = g.g("PackageManagerHelper");
        l.a = var1;
        return;
    }

    public static void a(Context p0, Class p1, boolean p2) {
        PackageManager var1 = p0.getPackageManager();
        String var2 = p1.getName();
        new ComponentName(p0, var2);
        if (p2 == null || p2 == 0) {
            // jump to target [offset 4]
        }
        var1.setComponentEnabledSetting(new ComponentName(p0, var2), 2, 1);
        g var8 = g.e();
        new StringBuilder();
        String var10 = p1.getName();
        StringBuilder var11 = new StringBuilder().append(var10);
        StringBuilder var12 = new StringBuilder().append(" ");
        if (p2 == null || p2 == 0) {
            // jump to target [offset 4]
        }
        StringBuilder var16 = new StringBuilder().append("disabled");
        String var17 = new StringBuilder().toString();
        var8.a(l.a, var17);
        return;
        g var20 = g.e();
        String var21 = p1.getName();
        new StringBuilder(var21);
        StringBuilder var23 = new StringBuilder(var21).append("could not be ");
        if (p2 == null || p2 == 0) {
            // jump to target [offset 3]
        }
        StringBuilder var27 = new StringBuilder(var21).append("enabled");
        String var28 = new StringBuilder(var21).toString();
        var20.b(l.a, var28, var8);
        return;
    }
}
