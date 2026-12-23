// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d7.r$m (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d7;

import android.view.View;
import android.widget.AdapterView;
import ax.c7.d;

class r$m extends d {

    final r$o Y;
    final r Z;

    public r$m(r p0, r$o p1) {
        this.Y = p1;
        this.Z = p0;
        new d();
        return;
    }

    public void a(AdapterView p0, View p1, int p2, long p3) {
        r$n var1 = r.F(this.Z);
        Object var2 = var1.getItem(p2);
        this.Z.dismiss();
        this.Y.c(var2.a);
        return;
    }
}
