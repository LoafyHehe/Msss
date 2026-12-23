// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.f9.b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.f9;

import ax.i8.h;
import java.security.MessageDigest;

public final class b implements h {

    private final Object b;

    public b(Object p0) {
        new Object();
        Object var2 = h.d(p0);
        new Object().b = var2;
        return;
    }

    public void a(MessageDigest p0) {
        String var1 = this.b.toString();
        byte[] var2 = var1.getBytes(h.a);
        p0.update(var2);
        return;
    }

    public boolean equals(Object p0) {
        if ((p0 instanceof b) == null || (p0 instanceof b) == 0) {
            // jump to target [offset 13]
        }
        boolean var4 = this.b.equals(p0.b);
        return var4;
        return 0;
    }

    public int hashCode() {
        int var1 = this.b.hashCode();
        return var1;
    }

    public String toString() {
        new StringBuilder("ObjectKey{object=");
        StringBuilder var2 = new StringBuilder("ObjectKey{object=").append(this.b);
        StringBuilder var3 = new StringBuilder("ObjectKey{object=").append(125);
        String var4 = new StringBuilder("ObjectKey{object=").toString();
        return var4;
    }
}
