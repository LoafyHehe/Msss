// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c5.b$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c5;

import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;

public final class b$a extends b {

    private final RecyclerView a;
    private final o b;

    public b$a(RecyclerView p0, o p1) {
        super();
        if (p0 != null) {
        } else {
        }
        t0.b(false);
        if (p1 != null) {
        }
        t0.b(true);
        this.a = p0;
        this.b = p1;
        return;
    }

    public boolean a(MotionEvent p0) {
        boolean var1 = b.b(this.a);
        if (var1) {
            boolean var2 = this.a.R();
            if (var2) {
            } else {
                o$a var3 = this.b.a(p0);
                if (var3 != null) {
                    boolean var4 = var3.d(p0);
                    if (!var4) {
                    } else {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }
}
