// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bo.c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bo;

import android.content.ClipData;

public class c {

    public static String a(ClipData p0) {
        if (p0 == null) {
            return "";
        }
        StringBuilder var1 = new StringBuilder();
        int var2 = p0.getItemCount();
        if (0 < var2) {
            if (0 > 0) {
                var1.append(10);
            }
            ClipData$Item var3 = p0.getItemAt(0);
            CharSequence var4 = var3.getText();
            if (var4 != null) {
                CharSequence var5 = var3.getText();
                var1.append(var5);
            } else {
                Uri var6 = var3.getUri();
                if (var6 != null) {
                    Uri var7 = var3.getUri();
                    String var8 = var7.toString();
                    var1.append(var8);
                } else {
                    Intent var9 = var3.getIntent();
                    if (var9 != null) {
                        Intent var10 = var3.getIntent();
                        String var11 = var10.toUri(1);
                        var1.append(var11);
                    }
                }
            }
            continue;
        }
        String var12 = var1.toString();
        return var12;
    }
}
