// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d7.t1$c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d7;

import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.google.android.material.button.MaterialButton;

final class t1$c {

    x a;
    boolean b;
    final View c;
    final View d;
    final View e;
    final ProgressBar f;
    final MaterialButton g;
    final TextView h;
    final ImageView i;
    final TextView j;
    final ImageView k;

    public t1$c(View p0) {
        new Object();
        new Object().c = p0;
        View var3 = p0.findViewById(2131362759);
        new Object().d = var3;
        View var5 = p0.findViewById(2131362760);
        new Object().e = var5;
        View var7 = p0.findViewById(2131362762);
        new Object().f = var7;
        View var9 = p0.findViewById(2131362761);
        new Object().g = var9;
        View var11 = p0.findViewById(2131362758);
        new Object().h = var11;
        View var13 = p0.findViewById(2131362744);
        new Object().i = var13;
        View var15 = p0.findViewById(2131362743);
        new Object().j = var15;
        View var17 = p0.findViewById(2131362738);
        new Object().k = var17;
        new t1$c$a(new Object());
        var13.addOnAttachStateChangeListener(new t1$c$a(new Object()));
        return;
    }
}
