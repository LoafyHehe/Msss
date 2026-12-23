// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.l4.c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.l4;

final class c {

    public final String a;
    public final int b;
    public final Integer c;
    public final Integer d;
    public final float e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final int j;

    private c(String p0, int p1, Integer p2, Integer p3, float p4, boolean p5, boolean p6, boolean p7, boolean p8, int p9) {
        new Object();
        new Object().a = p0;
        new Object().b = p1;
        new Object().c = p2;
        new Object().d = p3;
        new Object().e = p4;
        new Object().f = p5;
        new Object().g = p6;
        new Object().h = p7;
        new Object().i = p8;
        new Object().j = p9;
        return;
    }

    public static int a(String p0) {
        int var1 = c.e(p0);
        return var1;
    }

    public static c b(String p0, c$a p1) {
        boolean var1 = p0.startsWith("Style:");
        a.a(var1);
        String var3 = p0.substring(6);
        String[] var4 = TextUtils.split(var3, ",");
        if ("," == p1.k) {
            // jump to target [offset 31]
        }
        Integer var8 = Integer.valueOf(p1.k);
        Integer var9 = Integer.valueOf(var4);
        array[idx] = var8;
        array[idx] = var9;
        array[idx] = p0;
        String var13 = l0.G("Skipping malformed 'Style:' line (expected %s values, found %s): '%s'", new Object[3]);
        s.h("SsaStyle", var13);
        return 0;
        String var16 = var9[idx].trim();
        if (var13.b == -1) {
            // jump to target [offset 17]
        }
        String var20 = var9[idx].trim();
        int var21 = c.e(var20);
        if (var13.c == -1) {
            // jump to target [offset 14]
        }
        String var25 = var9[idx].trim();
        Integer var26 = c.h(var25);
        if (var13.d == -1) {
            // jump to target [offset 14]
        }
        String var30 = var9[idx].trim();
        Integer var31 = c.h(var30);
        if (var13.e == -1) {
            // jump to target [offset 14]
        }
        String var35 = var9[idx].trim();
        float var36 = c.i(var35);
        if (var13.f == -1) {
            // jump to target [offset 16]
        }
        String var40 = var9[idx].trim();
        boolean var41 = c.f(var40);
        if (var41 == null || var41 == 0) {
            // jump to target [offset 4]
        }
        if (var13.g == -1) {
            // jump to target [offset 17]
        }
        String var48 = var9[idx].trim();
        boolean var49 = c.f(var48);
        if (var49 == null || var49 == 0) {
            // jump to target [offset 5]
        }
        if (var13.h == -1) {
            // jump to target [offset 17]
        }
        String var56 = var9[idx].trim();
        boolean var57 = c.f(var56);
        if (var57 == null || var57 == 0) {
            // jump to target [offset 5]
        }
        if (var13.i == -1) {
            // jump to target [offset 17]
        }
        String var64 = var9[idx].trim();
        boolean var65 = c.f(var64);
        if (var65 == null || var65 == 0) {
            // jump to target [offset 5]
        }
        if (var13.j == -1) {
            // jump to target [offset 15]
        }
        String var72 = var9[idx].trim();
        int var73 = c.g(var72);
        new c(var16, -1, 0, 0, -8388609, 0, 0, 0, 0, -1);
        return new c(var16, -1, 0, 0, -8388609, 0, 0, 0, 0, -1);
        new StringBuilder("Skipping malformed 'Style:' line: '");
        StringBuilder var77 = new StringBuilder("Skipping malformed 'Style:' line: '").append(p0);
        StringBuilder var78 = new StringBuilder("Skipping malformed 'Style:' line: '").append("'");
        String var79 = new StringBuilder("Skipping malformed 'Style:' line: '").toString();
        s.i("SsaStyle", var79, var72);
        return 0;
    }

    private static boolean c(int p0) {
        return 0;
        return 1;
    }

    private static boolean d(int p0) {
        if (p0 == 1) {
            // jump to target [offset 7]
        }
        if (p0 == 3) {
            // jump to target [offset 4]
        }
        return 0;
        return 1;
    }

    private static int e(String p0) {
        String var1 = p0.trim();
        int var2 = Integer.parseInt(var1);
        boolean var3 = c.c(var2);
        if (var3 == null || var3 == 0) {
            // jump to target [offset 3]
        }
        return var2;
        b.g("Ignoring unknown alignment: ", p0, "SsaStyle");
        return -1;
    }

    private static boolean f(String p0) {
        int var1 = Integer.parseInt(p0);
        if (var1 == 1) {
            // jump to target [offset 7]
        }
        if (var1 != -1) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
        new StringBuilder("Failed to parse boolean value: '");
        StringBuilder var11 = new StringBuilder("Failed to parse boolean value: '").append(var1);
        StringBuilder var12 = new StringBuilder("Failed to parse boolean value: '").append("'");
        String var13 = new StringBuilder("Failed to parse boolean value: '").toString();
        s.i("SsaStyle", var13, 1);
        return 0;
    }

    private static int g(String p0) {
        String var1 = p0.trim();
        int var2 = Integer.parseInt(var1);
        boolean var3 = c.d(var2);
        if (var3 == null || var3 == 0) {
            // jump to target [offset 3]
        }
        return var2;
        b.g("Ignoring unknown BorderStyle: ", p0, "SsaStyle");
        return -1;
    }

    public static Integer h(String p0) {
        boolean var1 = p0.startsWith("&H");
        if (var1 == null || var1 == 0) {
            // jump to target [offset 14]
        }
        String var5 = p0.substring(2);
        long var6 = Long.parseLong(var5, 16);
        long var7 = Long.parseLong(p0);
        if (var5 > 0) {
            // jump to target [offset 4]
        }
        a.a(0);
        int var12 = f.e(4294967295L, r5);
        int var13 = f.e(0, 16);
        int var14 = f.e(4294967295L, r5);
        int var15 = f.e(var7, r3);
        int var16 = Color.argb(var12, var15, var14, var13);
        Integer var17 = Integer.valueOf(var16);
        return var17;
        new StringBuilder("Failed to parse color expression: '");
        StringBuilder var20 = new StringBuilder("Failed to parse color expression: '").append(var17);
        StringBuilder var21 = new StringBuilder("Failed to parse color expression: '").append("'");
        String var22 = new StringBuilder("Failed to parse color expression: '").toString();
        s.i("SsaStyle", var22, var13);
        return 0;
    }

    private static float i(String p0) {
        float var1 = Float.parseFloat(p0);
        return var1;
        new StringBuilder("Failed to parse font size: '");
        StringBuilder var4 = new StringBuilder("Failed to parse font size: '").append(var1);
        StringBuilder var5 = new StringBuilder("Failed to parse font size: '").append("'");
        String var6 = new StringBuilder("Failed to parse font size: '").toString();
        s.i("SsaStyle", var6, r0);
        return -8388609;
    }
}
