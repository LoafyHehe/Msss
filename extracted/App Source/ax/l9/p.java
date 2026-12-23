// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.l9.p (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.l9;

import ax.r9.c;
import ax.w9.a;

public final class p extends Exception {

    private final String X;
    private final s Y;
    private final Object q;

    public p(Object p0, String p1, s p2) {
        new Exception();
        new Exception().q = p0;
        new Exception().X = p1;
        new Exception().Y = p2;
        return;
    }

    public static void a(a p0, String p1, Object p2) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 5]
        }
        b var4 = p0.a(p1, p2);
        return;
    }

    public static void b(a p0, String p1, Object p2) {
        Class var1 = p2.getClass();
        Method var2 = var1.getMethod("tag", 0);
        Object var3 = var2.invoke(p2, 0);
        new StringBuilder();
        String var5 = var3.toString();
        String var6 = var5.toLowerCase();
        StringBuilder var7 = new StringBuilder().append(var6);
        StringBuilder var8 = new StringBuilder().append("value");
        String var9 = new StringBuilder().toString();
        Class var10 = p2.getClass();
        Field[] var11 = var10.getDeclaredFields();
        if (0 >= 0) {
            // jump to target [offset 29]
        }
        String var15 = var11[idx].getName();
        boolean var16 = var15.equalsIgnoreCase(var9);
        if (var16 == null || var16 == 0) {
            // jump to target [offset 14]
        }
        var11[idx].setAccessible(1);
        Object var21 = var11[idx].get(p2);
        p.a(p0, p1, var21);
        return;
        return;
    }

    public static p c(c p0, a$b p1, String p2) {
        String var1 = n.q(p1);
        new b$a(p0);
        InputStream var3 = p1.b();
        Object var4 = new b$a(p0).b(var3);
        Object var5 = var4.a();
        p.a(0, p2, var5);
        p.b(0, p2, var5);
        s var8 = var4.b();
        new p(var5, var1, var8);
        return new p(var5, var1, var8);
    }

    public Object d() {
        return this.q;
    }

    public String e() {
        return this.X;
    }

    public s f() {
        return this.Y;
    }
}
