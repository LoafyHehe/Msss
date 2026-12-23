// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.widget.GridFilenameTextView$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.widget;

import android.text.Layout;

class GridFilenameTextView$b {

    final GridFilenameTextView a;

    private GridFilenameTextView$b(GridFilenameTextView p0) {
        this.a = p0;
        super();
        return;
    }

    public GridFilenameTextView$b(GridFilenameTextView p0, GridFilenameTextView$a p1) {
        this(p0);
        return;
    }

    public CharSequence a(CharSequence p0, String p1) {
        Layout var1 = this.b(p0);
        int var2 = p1.lastIndexOf(46);
        if (var2 >= 0) {
            // jump to target [offset 3]
        }
        return p0;
        int var7 = this.a.getMaxLines();
        int var8 = var1.getLineEnd(var7);
        int var9 = p0.length();
        SpannableString var10 = GridFilenameTextView.r(this.a);
        int var11 = var10.length();
        if (var8 >= var11) {
            // jump to target [offset 12]
        }
        SpannableString var15 = GridFilenameTextView.r(this.a);
        int var16 = var15.length();
        String var17 = h1.f(p1);
        boolean var18 = TextUtils.isEmpty(var17);
        if (var18 == null || var18 == 0) {
            // jump to target [offset 4]
        }
        int var22 = var17.length();
        if (var16 >= 0) {
            // jump to target [offset 3]
        }
        String var26 = TextUtils.substring(p0, 0, var16);
        String var27 = var26.trim();
        String var28 = TextUtils.substring(p0, var2, var9);
        String var29 = var28.trim();
        SpannableString var30 = GridFilenameTextView.r(this.a);
        new CharSequence[3][0] = var27;
        new CharSequence[3][1] = var30;
        new CharSequence[3][2] = var29;
        CharSequence var34 = TextUtils.concat(new CharSequence[3]);
        boolean var35 = this.c(var34);
        if (var35 == null || var35 == 0) {
            // jump to target [offset 65]
        }
        if ((p0 instanceof Spanned) == null || (p0 instanceof Spanned) == 0) {
            // jump to target [offset 60]
        }
        SpannableStringBuilder var42 = new SpannableStringBuilder(var27);
        SpannableStringBuilder var43 = new SpannableStringBuilder(var29);
        int var44 = var27.length();
        TextUtils.copySpansFrom(p0, 0, var44, 0, var42, 0);
        int var46 = var29.length();
        TextUtils.copySpansFrom(p0, (p0 instanceof Spanned), var9, 0, var43, 0);
        SpannableString var48 = GridFilenameTextView.r(this.a);
        new CharSequence[3][0] = var42;
        new CharSequence[3][1] = var48;
        new CharSequence[3][2] = var43;
        CharSequence var52 = TextUtils.concat(new CharSequence[3]);
        return var52;
        return p0;
        int var55 = new CharSequence[3].length();
        if (var55 != null && var55 != 0) {
            // jump to target [offset 3]
        }
        return var52;
        String var60 = new CharSequence[3].substring(0, var55);
        String var61 = var60.trim();
    }

    public Layout b(CharSequence p0) {
        float var1 = this.a.getLineSpacingMultiplier();
        float var2 = this.a.getLineSpacingExtra();
        TextPaint var3 = this.a.getPaint();
        int var4 = this.a.getWidth();
        int var5 = this.a.getCompoundPaddingLeft();
        int var6 = this.a.getCompoundPaddingRight();
        StaticLayout var7 = new StaticLayout(p0, var3, r4, Layout$Alignment.ALIGN_NORMAL, var1, var2, 0);
        return var7;
    }

    public boolean c(CharSequence p0) {
        Layout var1 = this.b(p0);
        int var2 = var1.getLineCount();
        int var3 = this.a.getMaxLines();
        if (var2 > var3) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public CharSequence d(CharSequence p0, String p1) {
        boolean var1 = this.c(p0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 6]
        }
        CharSequence var5 = this.a(p0, p1);
        return var5;
    }
}
