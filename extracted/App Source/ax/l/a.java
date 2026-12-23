// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.l.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.l;

import android.content.Context;
import android.content.Intent;

public abstract class a {

    public Intent a(Context p0, Object p1) {
        Class var1 = p1.getClass();
        new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS");
        Intent var3 = new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", p1);
        Class var4 = var3.getClass();
        return var3;
    }

    public a$a b(Context p0, Object p1) {
        return 0;
    }

    public Object c(int p0, Intent p1) {
        new a(p0, p1);
        return new a(p0, p1);
    }
}
