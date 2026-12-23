// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k2.f (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k2;

import java.nio.ByteBuffer;

public interface f {

    public static final ByteBuffer a;

    static {
        ByteBuffer var1 = ByteBuffer.allocateDirect(0);
        ByteOrder var2 = ByteOrder.nativeOrder();
        ByteBuffer var3 = var1.order(var2);
        f.a = var3;
        return;
    }

    public abstract ByteBuffer a();

    public abstract boolean b();

    public abstract void c(ByteBuffer p0);

    public abstract boolean d();

    public abstract f$a e(f$a p0);

    public abstract void f();

    public abstract void flush();

    public abstract void reset();
}
