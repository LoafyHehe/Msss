// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d1.c$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d1;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.EdgeEffect;

public final class c$b {

    public static EdgeEffect a(Context p0, AttributeSet p1) {
        EdgeEffect var1 = new EdgeEffect(p0, p1);
        return var1;
        EdgeEffect var3 = new EdgeEffect(p0);
        return var3;
    }

    public static float b(EdgeEffect p0) {
        float var1 = p0.getDistance();
        return var1;
        return 0;
    }

    public static float c(EdgeEffect p0, float p1, float p2) {
        float var1 = p0.onPullDistance(p1, p2);
        return var1;
        var1.onPull(p1, p2);
        return 0;
    }
}
