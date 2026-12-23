// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k9.b$j (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k9;

import java.util.Map;

enum b$j {

    public static b$j A0;
    public static b$j B0;
    public static b$j C0;
    public static b$j D0;
    public static b$j E0;
    public static b$j F0;
    public static b$j G0;
    public static b$j H0;
    private static final Map I0;
    private static final b$j[] J0;
    public static b$j X;
    public static b$j Y;
    public static b$j Z;
    public static b$j n0;
    public static b$j o0;
    public static b$j p0;
    public static b$j q;
    public static b$j q0;
    public static b$j r0;
    public static b$j s0;
    public static b$j t0;
    public static b$j u0;
    public static b$j v0;
    public static b$j w0;
    public static b$j x0;
    public static b$j y0;
    public static b$j z0;

    static {
        new b$j("target", 0);
        b$j.q = new b$j("target", 0);
        new b$j("root", 1);
        b$j.X = new b$j("root", 1);
        new b$j("nth_child", 2);
        b$j.Y = new b$j("nth_child", 2);
        new b$j("nth_last_child", 3);
        b$j.Z = new b$j("nth_last_child", 3);
        new b$j("nth_of_type", 4);
        b$j.n0 = new b$j("nth_of_type", 4);
        new b$j("nth_last_of_type", 5);
        b$j.o0 = new b$j("nth_last_of_type", 5);
        new b$j("first_child", 6);
        b$j.p0 = new b$j("first_child", 6);
        new b$j("last_child", 7);
        b$j.q0 = new b$j("last_child", 7);
        new b$j("first_of_type", 8);
        b$j.r0 = new b$j("first_of_type", 8);
        new b$j("last_of_type", 9);
        b$j.s0 = new b$j("last_of_type", 9);
        new b$j("only_child", 10);
        b$j.t0 = new b$j("only_child", 10);
        new b$j("only_of_type", 11);
        b$j.u0 = new b$j("only_of_type", 11);
        new b$j("empty", 12);
        b$j.v0 = new b$j("empty", 12);
        new b$j("not", 13);
        b$j.w0 = new b$j("not", 13);
        new b$j("lang", 14);
        b$j.x0 = new b$j("lang", 14);
        new b$j("link", 15);
        b$j.y0 = new b$j("link", 15);
        new b$j("visited", 16);
        b$j.z0 = new b$j("visited", 16);
        new b$j("hover", 17);
        b$j.A0 = new b$j("hover", 17);
        new b$j("active", 18);
        b$j.B0 = new b$j("active", 18);
        new b$j("focus", 19);
        b$j.C0 = new b$j("focus", 19);
        new b$j("enabled", 20);
        b$j.D0 = new b$j("enabled", 20);
        new b$j("disabled", 21);
        b$j.E0 = new b$j("disabled", 21);
        new b$j("checked", 22);
        b$j.F0 = new b$j("checked", 22);
        new b$j("indeterminate", 23);
        b$j.G0 = new b$j("indeterminate", 23);
        new b$j("UNSUPPORTED", 24);
        b$j.H0 = new b$j("UNSUPPORTED", 24);
        array[idx] = new b$j("target", 0);
        array[idx] = new b$j("root", 1);
        array[idx] = new b$j("nth_child", 2);
        array[idx] = new b$j("nth_last_child", 3);
        array[idx] = new b$j("nth_of_type", 4);
        array[idx] = new b$j("nth_last_of_type", 5);
        array[idx] = new b$j("first_child", 6);
        array[idx] = new b$j("last_child", 7);
        array[idx] = new b$j("first_of_type", 8);
        array[idx] = new b$j("last_of_type", 9);
        array[idx] = new b$j("only_child", 10);
        array[idx] = new b$j("only_of_type", 11);
        array[idx] = new b$j("empty", 12);
        array[idx] = new b$j("not", 13);
        array[idx] = new b$j("lang", 14);
        array[idx] = new b$j("link", 15);
        array[idx] = new b$j("visited", 16);
        array[idx] = new b$j("hover", 17);
        array[idx] = new b$j("active", 18);
        array[idx] = new b$j("focus", 19);
        array[idx] = new b$j("enabled", 20);
        array[idx] = new b$j("disabled", 21);
        array[idx] = new b$j("checked", 22);
        array[idx] = new b$j("indeterminate", 23);
        array[idx] = new b$j("UNSUPPORTED", 24);
        b$j.J0 = new b$j[25];
        new HashMap();
        b$j.I0 = new HashMap();
        b$j[] var79 = b$j.values();
        if (0 >= new b$j[25]) {
            // jump to target [offset 28]
        }
        if (var79[idx] == b$j.H0) {
            // jump to target [offset 19]
        }
        String var86 = var79[idx].name();
        String var87 = var86.replace(95, 45);
        Object var88 = b$j.I0.put(var87, var79[idx]);
        return;
    }

    private b$j(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static b$j c(String p0) {
        Object var1 = b$j.I0.get(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 3]
        }
        return var1;
        return b$j.H0;
    }

    public static b$j valueOf(String p0) {
        Enum var1 = Enum.valueOf(b$j.class, p0);
        return var1;
    }

    public static b$j[] values() {
        Object var1 = b$j.J0.clone();
        return var1;
    }
}
