// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.jp.j (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.jp;

import ax.wp.a;
import java.io.Serializable;

public final class j implements e, Serializable {

    public Object X;
    public final Object Y;
    public a q;

    public j(a p0) {
        Class var1 = p0.getClass();
        new Object();
        new Object().q = p0;
        new Object().X = k.a;
        new Object().Y = new Object();
        return;
    }

    public final Object getValue() {
        if (this.X == k.a) {
            // jump to target [offset 3]
        }
        return this.X;
        if (this.X == k.a) {
            // jump to target [offset 3]
        }
        Class var8 = this.q.getClass();
        Object var9 = this.q.invoke();
        this.X = var9;
        this.q = 0;
        return var9;
        throw 0;
    }

    public final String toString() {
        if (this.X == k.a) {
            // jump to target [offset 11]
        }
        Object var4 = this.getValue();
        String var5 = String.valueOf(var4);
        return var5;
        return "Lazy value not initialized yet.";
    }
}
