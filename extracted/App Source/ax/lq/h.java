// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.lq.h (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.lq;

import ax.np.f;

public final class h extends RuntimeException {

    public final f q;

    public h(f p0) {
        new RuntimeException();
        new RuntimeException().q = p0;
        return;
    }

    public final Throwable fillInStackTrace() {
        this.setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public final String getLocalizedMessage() {
        String var1 = this.q.toString();
        return var1;
    }
}
