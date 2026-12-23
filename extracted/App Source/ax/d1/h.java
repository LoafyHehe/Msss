// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d1.h (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d1;

import android.view.View;
import ax.y0.d;
import ax.y0.y;

public final class h implements y {

    public final d a(View p0, d p1) {
        boolean var1 = Log.isLoggable("ReceiveContent", 3);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 19]
        }
        new StringBuilder("onReceive: ");
        StringBuilder var6 = new StringBuilder("onReceive: ").append(p1);
        String var7 = new StringBuilder("onReceive: ").toString();
        int var8 = Log.d("ReceiveContent", var7);
        int var9 = p1.a.c();
        if (var9 != 2) {
            // jump to target [offset 3]
        }
        return p1;
        ClipData var14 = p1.a.a();
        int var15 = p1.a.z();
        CharSequence var16 = p0.getText();
        Context var17 = p0.getContext();
        int var18 = var14.getItemCount();
        if (0 >= var18) {
            // jump to target [offset 83]
        }
        ClipData$Item var22 = var14.getItemAt(0);
        if (r7 == null || r7 == 0) {
            // jump to target [offset 15]
        }
        CharSequence var26 = var22.coerceToText(var17);
        if ((var26 instanceof Spanned) == null || (var26 instanceof Spanned) == 0) {
            // jump to target [offset 11]
        }
        String var30 = var26.toString();
        CharSequence var31 = var30.coerceToStyledText(var17);
        if (var31 == null || var31 == 0) {
            // jump to target [offset 52]
        }
        if (0 != null && 0 != 0) {
            // jump to target [offset 34]
        }
        int var38 = Selection.getSelectionStart(var16);
        int var39 = Selection.getSelectionEnd(var16);
        int var40 = Math.min(var38, var39);
        int var41 = Math.max(0, var40);
        int var42 = Math.max(var38, var39);
        int var43 = Math.max(0, var42);
        Selection.setSelection(var16, var43);
        Editable var45 = var16.replace(var41, var43, var31);
        int var46 = Selection.getSelectionEnd(var16);
        Editable var47 = var16.insert(var46, "\n");
        int var48 = Selection.getSelectionEnd(var16);
        Editable var49 = var16.insert(var48, var31);
        return 0;
    }
}
