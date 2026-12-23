// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        if (var2 < 0) {
            return p0;
        }
        int var3 = this.a.getMaxLines();
        int var4 = var1.getLineEnd((var3 - 1));
        int var5 = p0.length();
        SpannableString var6 = GridFilenameTextView.r(this.a);
        int var7 = var6.length();
        if (((var5 - var4) + 1) < var7) {
            SpannableString var8 = GridFilenameTextView.r(this.a);
            int var9 = var8.length();
        }
        String var10 = h1.f(p1);
        boolean var11 = TextUtils.isEmpty(var10);
        if (var11) {
        } else {
            int var12 = var10.length();
            if ((var5 - (var12 + var9)) < 0) {
            } else {
                String var13 = TextUtils.substring(p0, 0, (var5 - (var12 + var9)));
                String var14 = var13.trim();
                String var15 = TextUtils.substring(p0, (var2 + 1), var5);
                String var16 = var15.trim();
                SpannableString var17 = GridFilenameTextView.r(this.a);
                new CharSequence[3][0] = var14;
                new CharSequence[3][1] = var17;
                new CharSequence[3][2] = var16;
                CharSequence var18 = TextUtils.concat(new CharSequence[3]);
                boolean var19 = this.c(var18);
                if (var19) {
                    if ((p0 instanceof Spanned)) {
                        SpannableStringBuilder var20 = new SpannableStringBuilder(var14);
                        SpannableStringBuilder var21 = new SpannableStringBuilder(var16);
                        int var22 = var14.length();
                        TextUtils.copySpansFrom(p0, 0, var22, null, var20, 0);
                        int var23 = var16.length();
                        TextUtils.copySpansFrom(p0, (var5 - var23), var5, null, var21, 0);
                        SpannableString var24 = GridFilenameTextView.r(this.a);
                        new CharSequence[3][0] = var20;
                        new CharSequence[3][1] = var24;
                        new CharSequence[3][2] = var21;
                        CharSequence var25 = TextUtils.concat(new CharSequence[3]);
                        return var25;
                    }
                    return var18;
                }
                int var26 = var14.length();
                if (var26 != 0) { break; }
            }
        }
        return p0;
        String var27 = var14.substring(0, (var26 + var26));
        String var28 = var27.trim();
        continue;
    }

    public Layout b(CharSequence p0) {
        float var1 = this.a.getLineSpacingMultiplier();
        float var2 = this.a.getLineSpacingExtra();
        TextPaint var3 = this.a.getPaint();
        int var4 = this.a.getWidth();
        int var5 = this.a.getCompoundPaddingLeft();
        int var6 = this.a.getCompoundPaddingRight();
        StaticLayout var7 = new StaticLayout(p0, var3, ((var4 - var5) - var6), Layout$Alignment.ALIGN_NORMAL, var1, var2, false);
        return var7;
    }

    public boolean c(CharSequence p0) {
        Layout var1 = this.b(p0);
        int var2 = var1.getLineCount();
        int var3 = this.a.getMaxLines();
        if (var2 <= var3) {
            return true;
        }
        return false;
    }

    public CharSequence d(CharSequence p0, String p1) {
        boolean var1 = this.c(p0);
        if (!var1) {
            CharSequence var2 = this.a(p0, p1);
        }
        return var2;
    }
}
