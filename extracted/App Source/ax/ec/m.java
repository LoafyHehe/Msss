// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ec.m (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ec;

import android.content.Context;
import ax.lc.a;

public final class m {

    public static final a a;

    static {
        new a("GoogleSignInCommon", new String[0]);
        m.a = new a("GoogleSignInCommon", new String[0]);
        return;
    }

    public static void a(Context p0) {
        n var1 = n.a(p0);
        var1.b();
        Set var3 = d.a();
        Iterator var4 = var3.iterator();
        boolean var5 = var4.hasNext();
        if (var5 != null && var5 != 0) {
            // jump to target [offset 32]
        }
        if (d.A0 == null || d.A0 == 0) {
            // jump to target [offset 21]
        }
        int var12 = d.A0.r0.incrementAndGet();
        Message var13 = d.A0.v0.obtainMessage(10);
        boolean var14 = d.A0.v0.sendMessageAtFrontOfQueue(var13);
        return;
        throw d.A0.v0;
        Object var17 = d.A0.v0.next();
        Class var18 = var17.getClass();
        d.k();
        return;
    }
}
