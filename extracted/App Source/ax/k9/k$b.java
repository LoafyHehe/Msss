// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k9.k$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k9;

import java.util.Map;

class k$b {

    private static final Map a;

    static {
        new HashMap(10);
        k$b.a = new HashMap(10);
        Object var3 = new HashMap(10).put("none", e$a.q);
        Object var4 = new HashMap(10).put("xMinYMin", e$a.X);
        Object var5 = new HashMap(10).put("xMidYMin", e$a.Y);
        Object var6 = new HashMap(10).put("xMaxYMin", e$a.Z);
        Object var7 = new HashMap(10).put("xMinYMid", e$a.n0);
        Object var8 = new HashMap(10).put("xMidYMid", e$a.o0);
        Object var9 = new HashMap(10).put("xMaxYMid", e$a.p0);
        Object var10 = new HashMap(10).put("xMinYMax", e$a.q0);
        Object var11 = new HashMap(10).put("xMidYMax", e$a.r0);
        Object var12 = new HashMap(10).put("xMaxYMax", e$a.s0);
        return;
    }

    public static e$a a(String p0) {
        Object var1 = k$b.a.get(p0);
        return var1;
    }
}
