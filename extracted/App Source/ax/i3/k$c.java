// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.i3.k$c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.i3;

import android.content.Context;

final class k$c {

    public static boolean a(Context p0) {
        Object var1 = p0.getSystemService("display");
        if (var1 == null || var1 == 0) {
            // jump to target [offset 7]
        }
        Display var5 = var1.getDisplay(0);
        if (0 == null || 0 == 0) {
            // jump to target [offset 29]
        }
        boolean var9 = 0.isHdr();
        if (var9 == null || var9 == 0) {
            // jump to target [offset 23]
        }
        Display$HdrCapabilities var13 = 0.getHdrCapabilities();
        int[] var14 = var13.getSupportedHdrTypes();
        if (0 >= var9) {
            // jump to target [offset 11]
        }
        if (var14[idx] != 1) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }
}
