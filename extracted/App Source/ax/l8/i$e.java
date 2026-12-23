// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.l8.i$e (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.l8;

import java.util.Map;

class i$e implements MessageQueue$IdleHandler {

    private final Map a;
    private final ReferenceQueue b;

    public i$e(Map p0, ReferenceQueue p1) {
        new Object();
        new Object().a = p0;
        new Object().b = p1;
        return;
    }

    public boolean queueIdle() {
        Reference var1 = this.b.poll();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 9]
        }
        Object var5 = this.a.remove(var1.a);
        return 1;
    }
}
