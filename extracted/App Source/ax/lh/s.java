// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.lh.s (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.lh;

import android.content.Context;
import ax.wp.a;
import ax.xp.k;

public final class s extends k implements a {

    public final Context q;

    public s(Context p0) {
        this.q = p0;
        new k(0);
        return;
    }

    public final Object invoke() {
        Class var1 = d0.a.getClass();
        String var2 = d0.a.concat(".preferences_pb");
        Context var3 = this.q.getApplicationContext();
        File var4 = var3.getFilesDir();
        String var5 = "datastore/".concat(var2);
        new File(var4, var5);
        return new File(var4, var5);
    }
}
