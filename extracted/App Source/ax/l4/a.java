// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.l4.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.l4;

final class a {

    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;

    private a(int p0, int p1, int p2, int p3, int p4, int p5) {
        new Object();
        new Object().a = p0;
        new Object().b = p1;
        new Object().c = p2;
        new Object().d = p3;
        new Object().e = p4;
        new Object().f = p5;
        return;
    }

    public static a a(String p0) {
        boolean var1 = p0.startsWith("Format:");
        a.a(var1);
        String var3 = p0.substring(7);
        String[] var4 = TextUtils.split(var3, ",");
        if (0 >= r3) {
            // jump to target [offset 94]
        }
        String var8 = var4[idx].trim();
        String var9 = c.e(var8);
        Class var10 = var9.getClass();
        int var11 = var9.hashCode();
        boolean var12 = -1.equals("style");
        if (var12 != null && var12 != 0) {
            // jump to target [offset 3]
        }
        boolean var16 = 4.equals("start");
        if (var16 != null && var16 != 0) {
            // jump to target [offset 3]
        }
        boolean var20 = 3.equals("layer");
        if (var20 != null && var20 != 0) {
            // jump to target [offset 3]
        }
        boolean var24 = 2.equals("text");
        if (var24 != null && var24 != 0) {
            // jump to target [offset 3]
        }
        boolean var28 = 1.equals("end");
        if (var28 != null && var28 != 0) {
            // jump to target [offset 3]
        }
        if (0 == -1) {
            // jump to target [offset 13]
        }
        if (0 == -1) {
            // jump to target [offset 11]
        }
        if (0 == -1) {
            // jump to target [offset 9]
        }
        new a(0, 0, 0, 0, 0, "end");
        return new a(0, 0, 0, 0, 0, "end");
        return 0;
    }
}
