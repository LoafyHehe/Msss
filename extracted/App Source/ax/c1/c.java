// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c1.c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c1;

import android.view.inputmethod.EditorInfo;

public final class c {

    public static final String[] a;

    static {
        c.a = new String[0];
        return;
    }

    public static String[] a(EditorInfo p0) {
        if (Build$VERSION.SDK_INT >= 25) {
            if (p0.contentMimeTypes == null) { break; }
            return p0.contentMimeTypes;
        }
        if (p0.extras == null) {
        } else {
            String[] var1 = p0.extras.getStringArray("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES");
            if (var1 == null) {
                String[] var2 = p0.extras.getStringArray("android.support.v13.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES");
            }
            if (var2 != null) {
                return var2;
            }
        }
        return c.a;
    }

    public static void b(EditorInfo p0, String[] p1) {
        if (Build$VERSION.SDK_INT >= 25) {
            p0.contentMimeTypes = p1;
            return;
        }
        if (p0.extras == null) {
            Bundle var1 = new Bundle();
            p0.extras = var1;
        }
        var1.putStringArray("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES", p1);
        p0.extras.putStringArray("android.support.v13.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES", p1);
        return;
    }

    public static void c(EditorInfo p0, CharSequence p1, int p2, int p3) {
        if (p0.extras == null) {
            Bundle var1 = new Bundle();
            p0.extras = var1;
        }
        if (p1 != null) {
            SpannableStringBuilder var2 = new SpannableStringBuilder(p1);
        } else {
        }
        p0.extras.putCharSequence("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SURROUNDING_TEXT", null);
        p0.extras.putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_HEAD", p2);
        p0.extras.putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_END", p3);
        return;
    }
}
