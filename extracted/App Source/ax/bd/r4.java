// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.r4 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.content.Context;
import ax.xc.r1;

public final class r4 {

    public final Context a;
    public final Boolean b;
    public final long c;
    public final r1 d;
    public final boolean e;
    public final Long f;
    public final String g;

    public r4(Context p0, r1 p1, Long p2) {
        new Object();
        new Object().e = 1;
        k.g(p0);
        Context var4 = p0.getApplicationContext();
        k.g(var4);
        new Object().a = var4;
        new Object().f = p2;
        if (p1 == null || p1 == 0) {
            // jump to target [offset 32]
        }
        new Object().d = p1;
        new Object().e = p1.Y;
        new Object().c = p1.X;
        new Object().g = p1.n0;
        if (p1.Z == null || p1.Z == 0) {
            // jump to target [offset 14]
        }
        boolean var18 = p1.Z.getBoolean("dataCollectionDefaultEnabled", 1);
        Boolean var19 = Boolean.valueOf(var18);
        new Object().b = var19;
        return;
    }
}
