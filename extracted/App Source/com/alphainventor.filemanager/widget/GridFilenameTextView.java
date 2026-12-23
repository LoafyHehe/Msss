// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.widget.GridFilenameTextView (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.text.SpannableString;
import android.util.AttributeSet;
import ax.u.z;

public class GridFilenameTextView extends z {

    private boolean A0;
    private SpannableString t0;
    private GridFilenameTextView$b u0;
    private boolean v0;
    private boolean w0;
    private boolean x0;
    private CharSequence y0;
    private String z0;

    public GridFilenameTextView(Context p0, AttributeSet p1) {
        this(p0, p1, 16842884);
        return;
    }

    public GridFilenameTextView(Context p0, AttributeSet p1, int p2) {
        super(p0, p1, p2);
        SpannableString var2 = new SpannableString("...");
        this.t0 = var2;
        this.w0 = 1;
        GridFilenameTextView$b var5 = new GridFilenameTextView$b(this, 0);
        this.u0 = var5;
        return;
    }

    public static SpannableString r(GridFilenameTextView p0) {
        return p0.t0;
    }

    private boolean s(String p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        int var5 = p0.length();
        if (var5 != null && var5 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        int var10 = p0.indexOf(46);
        if (var10 == null || var10 == 0) {
            // jump to target [offset 7]
        }
        if (var10 >= 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    private void t() {
        boolean var1 = this.s(this.z0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 7]
        }
        this.w0 = 0;
        this.v0 = 0;
        return;
        int var8 = this.getMaxLines();
        if (var8 == -1) {
            // jump to target [offset 10]
        }
        CharSequence var12 = this.u0.d(this.y0, this.z0);
        boolean var13 = var12.equals(this.y0);
        if (var13 != null && var13 != 0) {
            // jump to target [offset 15]
        }
        this.x0 = 1;
        this.setText(var12);
        this.x0 = 0;
        this.x0 = 0;
        throw 1;
        this.w0 = 0;
        this.v0 = 0;
        return;
    }

    public void onDraw(Canvas p0) {
        if (this.A0 == null || this.A0 == 0) {
            // jump to target [offset 9]
        }
        if (this.w0 == null || this.w0 == 0) {
            // jump to target [offset 5]
        }
        this.t();
        super.onDraw(p0);
        return;
    }

    public void setText(CharSequence p0, TextView$BufferType p1) {
        if (this.x0 != null && this.x0 != 0) {
            // jump to target [offset 17]
        }
        this.y0 = p0;
        if (p0 == null || p0 == 0) {
            // jump to target [offset 7]
        }
        String var8 = p0.toString();
        this.z0 = 0;
        this.w0 = 1;
        super.setText(p0, p1);
        return;
    }

    public void setUseFilenameEllipsize(boolean p0) {
        this.A0 = p0;
        return;
    }
}
