// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d.b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d;

import android.net.Uri;
import android.os.Bundle;
import android.os.IInterface;
import java.util.List;

public interface b extends IInterface {

    public static final String b;

    static {
        String var1 = "android$support$customtabs$ICustomTabsService".replace(36, 46);
        b.b = var1;
        return;
    }

    public abstract boolean j1(a p0, Uri p1, Bundle p2, List p3);

    public abstract boolean t1(a p0);

    public abstract boolean z0(long p0);
}
