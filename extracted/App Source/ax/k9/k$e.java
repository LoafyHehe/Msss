// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k9.k$e (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k9;

import java.util.Map;

class k$e {

    private static final Map a;

    static {
        new HashMap(13);
        k$e.a = new HashMap(13);
        Integer var3 = Integer.valueOf(400);
        Object var4 = new HashMap(13).put("normal", var3);
        Integer var5 = Integer.valueOf(700);
        Object var6 = new HashMap(13).put("bold", var5);
        g.h(1, new HashMap(13), "bolder", -1, "lighter");
        g.h(100, new HashMap(13), "100", 200, "200");
        Integer var9 = Integer.valueOf(300);
        Object var10 = new HashMap(13).put("300", var9);
        Object var11 = new HashMap(13).put("400", var3);
        g.h(500, new HashMap(13), "500", 600, "600");
        a0.n(new HashMap(13), "700", var5, 800, "800");
        Integer var14 = Integer.valueOf(900);
        Object var15 = new HashMap(13).put("900", var14);
        return;
    }

    public static Integer a(String p0) {
        Object var1 = k$e.a.get(p0);
        return var1;
    }
}
