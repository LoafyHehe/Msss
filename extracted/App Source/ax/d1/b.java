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
        if (Build$VERSION.SDK_INT >= 23) {
            Drawable var1 = b$b.a(p0);
            return var1;
        }
        if (!b.b) {
            Field var2 = CompoundButton.class.getDeclaredField("mButtonDrawable");
            b.a = var2;
            var2.setAccessible(true);
            int var4 = Log.i("CompoundButtonCompat", "Failed to retrieve mButtonDrawable field", var3);
            b.b = true;
        }
        if (b.a != null) {
            Object var5 = b.a.get(p0);
            return var5;
            int var7 = Log.i("CompoundButtonCompat", "Failed to get button drawable via reflection", var6);
            b.a = null;
        }
        return null;
    }
}
