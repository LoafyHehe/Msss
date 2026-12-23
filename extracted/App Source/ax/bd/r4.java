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
        super();
        this.e = true;
        k.g(p0);
        Context var1 = p0.getApplicationContext();
        k.g(var1);
        this.a = var1;
        this.f = p2;
        if (p1 != null) {
            this.d = p1;
            this.e = p1.Y;
            this.c = p1.X;
            this.g = p1.n0;
            if (p1.Z != null) {
                boolean var2 = p1.Z.getBoolean("dataCollectionDefaultEnabled", true);
                Boolean var3 = Boolean.valueOf(var2);
                this.b = var3;
            }
        }
        return;
    }
}
