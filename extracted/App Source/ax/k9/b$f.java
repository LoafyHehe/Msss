// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k9.b$f (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k9;

enum b$f {

    public static b$f X;
    public static b$f Y;
    public static b$f Z;
    public static b$f n0;
    public static b$f o0;
    public static b$f p0;
    public static b$f q;
    public static b$f q0;
    public static b$f r0;
    public static b$f s0;
    public static b$f t0;
    private static final b$f[] u0;

    static {
        new b$f("all", 0);
        b$f.q = new b$f("all", 0);
        new b$f("aural", 1);
        b$f.X = new b$f("aural", 1);
        new b$f("braille", 2);
        b$f.Y = new b$f("braille", 2);
        new b$f("embossed", 3);
        b$f.Z = new b$f("embossed", 3);
        new b$f("handheld", 4);
        b$f.n0 = new b$f("handheld", 4);
        new b$f("print", 5);
        b$f.o0 = new b$f("print", 5);
        new b$f("projection", 6);
        b$f.p0 = new b$f("projection", 6);
        new b$f("screen", 7);
        b$f.q0 = new b$f("screen", 7);
        new b$f("speech", 8);
        b$f.r0 = new b$f("speech", 8);
        new b$f("tty", 9);
        b$f.s0 = new b$f("tty", 9);
        new b$f("tv", 10);
        b$f.t0 = new b$f("tv", 10);
        array[idx] = new b$f("all", 0);
        array[idx] = new b$f("aural", 1);
        array[idx] = new b$f("braille", 2);
        array[idx] = new b$f("embossed", 3);
        array[idx] = new b$f("handheld", 4);
        array[idx] = new b$f("print", 5);
        array[idx] = new b$f("projection", 6);
        array[idx] = new b$f("screen", 7);
        array[idx] = new b$f("speech", 8);
        array[idx] = new b$f("tty", 9);
        array[idx] = new b$f("tv", 10);
        b$f.u0 = new b$f[11];
        return;
    }

    private b$f(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static b$f valueOf(String p0) {
        Enum var1 = Enum.valueOf(b$f.class, p0);
        return var1;
    }

    public static b$f[] values() {
        Object var1 = b$f.u0.clone();
        return var1;
    }
}
