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
        if (var1) {
            StringBuilder var2 = new StringBuilder("onReceive: ");
            var2.append(p1);
            String var3 = var2.toString();
            int var4 = Log.d("ReceiveContent", var3);
        }
        int var5 = p1.a.c();
        if (var5 == 2) {
            return p1;
        }
        ClipData var6 = p1.a.a();
        int var7 = p1.a.z();
        CharSequence var8 = p0.getText();
        Context var9 = p0.getContext();
        int var10 = var6.getItemCount();
        if (0 < var10) {
            ClipData$Item var11 = var6.getItemAt(0);
            if ((r7 & var7) != 0) {
                CharSequence var12 = var11.coerceToText(var9);
                if (!(var12 instanceof Spanned)) { break; }
                String var13 = var12.toString();
            } else {
                CharSequence var14 = var11.coerceToStyledText(var9);
            }
            if (var14 != null) {
                if (0 == 0) {
                    int var15 = Selection.getSelectionStart(var8);
                    int var16 = Selection.getSelectionEnd(var8);
                    int var17 = Math.min(var15, var16);
                    int var18 = Math.max(0, var17);
                    int var19 = Math.max(var15, var16);
                    int var20 = Math.max(0, var19);
                    Selection.setSelection(var8, var20);
                    Editable var21 = var8.replace(var18, var20, var14);
                } else {
                    int var22 = Selection.getSelectionEnd(var8);
                    Editable var23 = var8.insert(var22, "\n");
                    int var24 = Selection.getSelectionEnd(var8);
                    Editable var25 = var8.insert(var24, var14);
                }
            }
            continue;
        }
        return null;
    }
}
