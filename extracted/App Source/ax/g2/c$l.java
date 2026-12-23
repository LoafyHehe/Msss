// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.g2.c$l (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.g2;

import java.util.List;

public class c$l {

    public final Object a;
    public boolean b;
    public boolean c;
    public byte d;

    public c$l(Object p0) {
        new Object();
        new Object().a = p0;
        return;
    }

    public final boolean a() {
        if (this.b != null && this.b != 0) {
            // jump to target [offset 9]
        }
        if (this.c == null || this.c == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    public void b() {
        new StringBuilder("It is not supported to send an error for ");
        StringBuilder var2 = new StringBuilder("It is not supported to send an error for ").append(this.a);
        String var3 = new StringBuilder("It is not supported to send an error for ").toString();
        new UnsupportedOperationException(var3);
        throw new UnsupportedOperationException(var3);
    }

    public void c(Object p0) {
        throw 0;
    }

    public final void d(List p0) {
        if (this.b != null && this.b != 0) {
            // jump to target [offset 13]
        }
        if (this.c != null && this.c != 0) {
            // jump to target [offset 9]
        }
        this.b = 1;
        this.c(p0);
        return;
        d.t(this.a, "sendResult() called when either sendResult() or sendError() had already been called for: ");
        return;
    }
}
