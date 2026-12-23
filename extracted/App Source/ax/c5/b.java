// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c5.b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c5;

import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;

public abstract class b {

    public b() {
        new Object();
        return;
    }

    public static boolean b(RecyclerView p0) {
        RecyclerView$o var1 = p0.getLayoutManager();
        if ((var1 instanceof GridLayoutManager) != null && (var1 instanceof GridLayoutManager) != 0) {
            // jump to target [offset 9]
        }
        if ((var1 instanceof LinearLayoutManager) == null || (var1 instanceof LinearLayoutManager) == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    public abstract boolean a(MotionEvent p0);
}
