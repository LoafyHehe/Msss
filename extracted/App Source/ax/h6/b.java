// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.h6.b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.h6;

import java.util.concurrent.Executor;

public enum b implements Executor {

    public static final b[] X;
    public static b q;

    static {
        new Enum("INSTANCE", 0);
        b.q = new Enum("INSTANCE", 0);
        array[idx] = new Enum("INSTANCE", 0);
        b.X = new b[1];
        return;
    }

    public b() {
        throw 0;
    }

    public static b valueOf(String p0) {
        Enum var1 = Enum.valueOf(b.class, p0);
        return var1;
    }

    public static b[] values() {
        Object var1 = b.X.clone();
        return var1;
    }

    public final void execute(Runnable p0) {
        p0.run();
        return;
    }

    public final String toString() {
        return "DirectExecutor";
    }
}
