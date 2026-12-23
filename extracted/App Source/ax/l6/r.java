// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.l6.r (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.l6;

import android.content.Context;

public class r {

    private static Boolean a;

    public static boolean a(Context p0) {
        boolean var1 = m.A(p0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        if (r.a != null && r.a != 0) {
            // jump to target [offset 23]
        }
        Object var9 = p0.getSystemService("accessibility");
        if (var9 != null && var9 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var14 = var9.isEnabled();
        Boolean var15 = Boolean.valueOf(var14);
        r.a = var15;
        boolean var17 = var15.booleanValue();
        return var17;
    }
}
