// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d1.b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d1;

import android.graphics.drawable.Drawable;
import android.widget.CompoundButton;

public final class b {

    public static Field a;
    public static boolean b;

    public static Drawable a(CompoundButton p0) {
        if (Build$VERSION.SDK_INT < 23) {
            // jump to target [offset 7]
        }
        Drawable var4 = b$b.a(p0);
        return var4;
        if (b.b != null && b.b != 0) {
            // jump to target [offset 25]
        }
        Field var9 = CompoundButton.class.getDeclaredField("mButtonDrawable");
        b.a = var9;
        var9.setAccessible(1);
        int var12 = Log.i("CompoundButtonCompat", "Failed to retrieve mButtonDrawable field", var9);
        b.b = 1;
        if (b.a == null || b.a == 0) {
            // jump to target [offset 17]
        }
        Object var17 = b.a.get(var4);
        return var17;
        int var19 = Log.i("CompoundButtonCompat", "Failed to get button drawable via reflection", var17);
        b.a = 0;
        return 0;
    }
}
