// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.l4.c$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.l4;

import android.graphics.PointF;
import java.util.regex.Pattern;

final class c$b {

    private static final Pattern c;
    private static final Pattern d;
    private static final Pattern e;
    private static final Pattern f;
    public final int a;
    public final PointF b;

    static {
        Pattern var1 = Pattern.compile("\\{([^}]*)\\}");
        c$b.c = var1;
        array[idx] = "\\s*\\d+(?:\\.\\d+)?\\s*";
        String var4 = l0.G("\\\\pos\\((%1$s),(%1$s)\\)", new Object[1]);
        Pattern var5 = Pattern.compile(var4);
        c$b.d = var5;
        array[idx] = "\\s*\\d+(?:\\.\\d+)?\\s*";
        String var8 = l0.G("\\\\move\\(%1$s,%1$s,(%1$s),(%1$s)(?:,%1$s,%1$s)?\\)", new Object[1]);
        Pattern var9 = Pattern.compile(var8);
        c$b.e = var9;
        Pattern var11 = Pattern.compile("\\\\an(\\d+)");
        c$b.f = var11;
        return;
    }

    private c$b(int p0, PointF p1) {
        new Object();
        new Object().a = p0;
        new Object().b = p1;
        return;
    }

    private static int a(String p0) {
        Matcher var1 = c$b.f.matcher(p0);
        boolean var2 = var1.find();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 18]
        }
        String var6 = var1.group(1);
        Object var7 = a.e(var6);
        int var8 = c.a(var7);
        return var8;
        return -1;
    }

    public static c$b b(String p0) {
        Matcher var1 = c$b.c.matcher(p0);
        boolean var2 = var1.find();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 30]
        }
        String var6 = var1.group(1);
        Object var7 = a.e(var6);
        PointF var8 = c$b.c(var7);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 3]
        }
        int var12 = c$b.a(var7);
        if (var12 == -1) {
            // jump to target [offset -28]
        }
        new c$b(var12, var8);
        return new c$b(var12, var8);
    }

    private static PointF c(String p0) {
        Matcher var1 = c$b.d.matcher(p0);
        Matcher var2 = c$b.e.matcher(p0);
        boolean var3 = var1.find();
        boolean var4 = var2.find();
        if (var3 == null || var3 == 0) {
            // jump to target [offset 37]
        }
        if (var4 == null || var4 == 0) {
            // jump to target [offset 26]
        }
        new StringBuilder("Override has both \\pos(x,y) and \\move(x1,y1,x2,y2); using \\pos values. override='");
        StringBuilder var12 = new StringBuilder("Override has both \\pos(x,y) and \\move(x1,y1,x2,y2); using \\pos values. override='").append(p0);
        StringBuilder var13 = new StringBuilder("Override has both \\pos(x,y) and \\move(x1,y1,x2,y2); using \\pos values. override='").append("'");
        String var14 = new StringBuilder("Override has both \\pos(x,y) and \\move(x1,y1,x2,y2); using \\pos values. override='").toString();
        s.f("SsaStyle.Overrides", var14);
        String var16 = var1.group(1);
        String var17 = var1.group(2);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 44]
        }
        String var21 = "SsaStyle.Overrides".group(1);
        String var22 = "SsaStyle.Overrides".group(2);
        Object var23 = a.e(var21);
        String var24 = var23.trim();
        float var25 = Float.parseFloat(var24);
        Object var26 = a.e(var22);
        String var27 = var26.trim();
        float var28 = Float.parseFloat(var27);
        new PointF(var25, var28);
        return new PointF(var25, var28);
        return 0;
    }

    public static String d(String p0) {
        Matcher var1 = c$b.c.matcher(p0);
        String var2 = var1.replaceAll("");
        return var2;
    }
}
