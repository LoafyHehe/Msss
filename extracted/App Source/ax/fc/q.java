// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.fc.q (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.fc;

import java.util.concurrent.Callable;

public final class q implements Callable {

    public final boolean a;
    public final String b;
    public final w c;

    public q(boolean p0, String p1, w p2) {
        new Object();
        new Object().a = p0;
        new Object().b = p1;
        new Object().c = p2;
        return;
    }

    public final Object call() {
        if (this.a != null && this.a != 0) {
            // jump to target [offset 14]
        }
        h0 var4 = z.b(this.b, this.c, 1, 0);
        if (var4.a == null || var4.a == 0) {
            // jump to target [offset 5]
        }
        if (0 >= 2) {
            // jump to target [offset 11]
        }
        MessageDigest var11 = MessageDigest.getInstance("SHA-256");
        if (var11 != null && var11 != 0) {
            // jump to target [offset 6]
        }
        k.g(0);
        byte[] var16 = 0.digest(this.c.g);
        if (0 >= 0) {
            // jump to target [offset 26]
        }
        array[idx] = d.b[idx];
        array[idx] = d.b[idx];
        new String(new char["SHA-256"]);
        StringBuilder var23 = y5.n("not allowed", ": pkg=", this.b, ", sha256=", new String(new char["SHA-256"]));
        StringBuilder var24 = var23.append(", atk=");
        StringBuilder var25 = var23.append(this.a);
        StringBuilder var26 = var23.append(", ver=12451000.false");
        String var27 = var23.toString();
        return var27;
    }
}
