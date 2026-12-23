// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d7.r$n (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d7;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import java.util.List;

final class r$n extends ArrayAdapter {

    final r X;
    private final r$o q;

    public r$n(r p0, List p1, r$o p2) {
        this.X = p0;
        Context var2 = p0.getContext();
        new ArrayAdapter(var2, 2131558579, 2131362740, p1);
        new ArrayAdapter(var2, 2131558579, 2131362740, p1).q = p2;
        return;
    }

    public static r$o b(r$n p0) {
        return p0.q;
    }

    public int c(String p0) {
        int var1 = this.getCount();
        if (0 >= var1) {
            // jump to target [offset 20]
        }
        Object var5 = this.getItem(0);
        boolean var6 = var5.a.equals(p0);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return -1;
    }

    public View getView(int p0, View p1, ViewGroup p2) {
        View var1 = super.getView(p0, p1, p2);
        Object var2 = this.getItem(p0);
        View var3 = var1.findViewById(2131362740);
        var3.setText(var2.b);
        r.G(var3, var2.a);
        View var6 = var1.findViewById(2131362739);
        boolean var7 = var2.e();
        if (var7 == null || var7 == 0) {
            // jump to target [offset 5]
        }
        var6.setVisibility(0);
        new r$n$a(this, var2);
        var6.setOnClickListener(new r$n$a(this, var2));
        return var1;
    }
}
