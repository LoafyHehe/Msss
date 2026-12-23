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
        if (Build$VERSION.SDK_INT < 25) {
            // jump to target [offset 7]
        }
        if (p0.contentMimeTypes == null || p0.contentMimeTypes == 0) {
            // jump to target [offset 27]
        }
        return p0.contentMimeTypes;
        if (p0.contentMimeTypes.extras != null && p0.contentMimeTypes.extras != 0) {
            // jump to target [offset 3]
        }
        String[] var11 = p0.contentMimeTypes.extras.getStringArray("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES");
        if (var11 != null && var11 != 0) {
            // jump to target [offset 10]
        }
        String[] var15 = p0.contentMimeTypes.extras.getStringArray("android.support.v13.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES");
        if (var15 == null || var15 == 0) {
            // jump to target [offset 3]
        }
        return var15;
        return c.a;
    }

    public static void b(EditorInfo p0, String[] p1) {
        if (Build$VERSION.SDK_INT < 25) {
            // jump to target [offset 5]
        }
        p0.contentMimeTypes = p1;
        return;
        if (p0.extras != null && p0.extras != 0) {
            // jump to target [offset 9]
        }
        Bundle var9 = new Bundle();
        p0.extras = var9;
        var9.putStringArray("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES", p1);
        p0.extras.putStringArray("android.support.v13.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES", p1);
        return;
    }

    public static void c(EditorInfo p0, CharSequence p1, int p2, int p3) {
        if (p0.extras != null && p0.extras != 0) {
            // jump to target [offset 9]
        }
        Bundle var4 = new Bundle();
        p0.extras = var4;
        if (p1 == null || p1 == 0) {
            // jump to target [offset 8]
        }
        SpannableStringBuilder var9 = new SpannableStringBuilder(p1);
        p0.extras.putCharSequence("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SURROUNDING_TEXT", 0);
        p0.extras.putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_HEAD", p2);
        p0.extras.putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_END", p3);
        return;
    }
}
