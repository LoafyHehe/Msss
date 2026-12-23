// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.kq.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.kq;

import ax.jq.c;
import java.util.concurrent.CancellationException;

public final class a extends CancellationException {

    public final c q;

    public a(c p0) {
        new CancellationException("Flow was aborted, no more elements needed");
        new CancellationException("Flow was aborted, no more elements needed").q = p0;
        return;
    }

    public final Throwable fillInStackTrace() {
        this.setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
