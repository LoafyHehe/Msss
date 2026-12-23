// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d1.g$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d1;

import android.content.res.ColorStateList;
import android.widget.TextView;

public final class g$a {

    public static int a(TextView p0) {
        int var1 = p0.getBreakStrategy();
        return var1;
    }

    public static ColorStateList b(TextView p0) {
        ColorStateList var1 = p0.getCompoundDrawableTintList();
        return var1;
    }

    public static PorterDuff$Mode c(TextView p0) {
        PorterDuff$Mode var1 = p0.getCompoundDrawableTintMode();
        return var1;
    }

    public static int d(TextView p0) {
        int var1 = p0.getHyphenationFrequency();
        return var1;
    }

    public static void e(TextView p0, int p1) {
        p0.setBreakStrategy(p1);
        return;
    }

    public static void f(TextView p0, ColorStateList p1) {
        p0.setCompoundDrawableTintList(p1);
        return;
    }

    public static void g(TextView p0, PorterDuff$Mode p1) {
        p0.setCompoundDrawableTintMode(p1);
        return;
    }

    public static void h(TextView p0, int p1) {
        p0.setHyphenationFrequency(p1);
        return;
    }
}
