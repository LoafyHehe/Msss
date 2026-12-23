// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.i8.h (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.i8;

import java.nio.charset.Charset;
import java.security.MessageDigest;

public interface h {

    public static final Charset a;

    static {
        Charset var1 = Charset.forName("UTF-8");
        h.a = var1;
        return;
    }

    public abstract void a(MessageDigest p0);

    public abstract boolean equals(Object p0);

    public abstract int hashCode();
}
