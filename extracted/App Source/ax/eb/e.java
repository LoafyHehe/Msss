// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.eb.e (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.eb;

import java.io.Closeable;
import java.nio.ByteBuffer;

public interface e extends Closeable {

    public abstract String B();

    public abstract e C0(String p0);

    public abstract void J0(long p0);

    public abstract String P0();

    public abstract void Z(e p0);

    public abstract void close();

    public abstract e d0(String p0);

    public abstract void delete();

    public abstract long e();

    public abstract boolean e0();

    public abstract void g(long p0, ByteBuffer p1);

    public abstract long getLength();

    public abstract String getName();

    public abstract e getParent();

    public abstract boolean isDirectory();

    public abstract void j(long p0, ByteBuffer p1);

    public abstract e k(String p0);

    public abstract void l0(String p0);

    public abstract String[] list();

    public abstract String q();

    public abstract e[] u0();
}
