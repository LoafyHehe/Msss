// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d1.g$c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d1;

import android.icu.text.DecimalFormatSymbols;
import android.text.PrecomputedText;
import android.widget.TextView;

public final class g$c {

    public static CharSequence a(PrecomputedText p0) {
        return p0;
    }

    public static String[] b(DecimalFormatSymbols p0) {
        String[] var1 = p0.getDigitStrings();
        return var1;
    }

    public static PrecomputedText$Params c(TextView p0) {
        PrecomputedText$Params var1 = p0.getTextMetricsParams();
        return var1;
    }

    public static void d(TextView p0, int p1) {
        p0.setFirstBaselineToTopHeight(p1);
        return;
    }
}
