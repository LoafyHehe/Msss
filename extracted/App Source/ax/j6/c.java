// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.j6.c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.j6;

import ax.f6.k;
import ax.f6.o0;
import ax.f6.r;
import java.util.List;

public final class c {

    public static final String a;

    static {
        String var1 = g.g("DiagnosticsWrkr");
        c.a = var1;
        return;
    }

    public static final String a(r p0, o0 p1, k p2, List p3) {
        if (Build$VERSION.SDK_INT < 23) {
            // jump to target [offset 5]
        }
        String var4 = e.b("\n Id 	 Class Name	 ", "Alarm Id", "	 State	 Unique Name	 Tags	");
        new StringBuilder(var4);
        Iterator var6 = p3.iterator();
        boolean var7 = var6.hasNext();
        if (var7 == null || var7 == 0) {
            // jump to target [offset 112]
        }
        Object var11 = var6.next();
        p var12 = b.c(var11);
        j var13 = p2.b(var12);
        if (var13 == null || var13 == 0) {
            // jump to target [offset 9]
        }
        Integer var17 = Integer.valueOf(var13.c);
        ArrayList var18 = p0.c(var11.a);
        String var19 = p.A(var18, ",", 0, 0, 0, 62);
        ArrayList var20 = p1.b(var11.a);
        String var21 = p.A(var20, ",", 0, 0, 0, 62);
        StringBuilder var22 = l.m("\n", var11.a, "	 ");
        StringBuilder var23 = var22.append(var11.c);
        StringBuilder var24 = var22.append("	 ");
        StringBuilder var25 = var22.append(0);
        StringBuilder var26 = var22.append("	 ");
        String var27 = var11.b.name();
        StringBuilder var28 = var22.append(var27);
        StringBuilder var29 = var22.append("	 ");
        StringBuilder var30 = var22.append(var19);
        StringBuilder var31 = var22.append("	 ");
        StringBuilder var32 = var22.append(var21);
        StringBuilder var33 = var22.append(9);
        String var34 = var22.toString();
        StringBuilder var35 = new StringBuilder(var4).append(var34);
        String var36 = new StringBuilder(var4).toString();
        return var36;
    }
}
