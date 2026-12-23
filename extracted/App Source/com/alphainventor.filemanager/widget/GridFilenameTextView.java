// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        SpannableString var1 = new SpannableString("...");
        this.t0 = var1;
        this.w0 = true;
        GridFilenameTextView$b var2 = new GridFilenameTextView$b(this, null);
        this.u0 = var2;
        return;
    }

    public static SpannableString r(GridFilenameTextView p0) {
        return p0.t0;
    }

    private boolean s(String p0) {
        if (p0 == null) {
            return false;
        }
        int var1 = p0.length();
        if (var1 == 0) {
            return false;
        }
        int var2 = p0.indexOf(46);
        if (var2 != 0) {
            if (var2 < 0) {
            } else {
                return true;
            }
        }
        return false;
    }

    private void t() {
        boolean var1 = this.s(this.z0);
        if (!var1) {
            this.w0 = false;
            this.v0 = false;
            return;
        }
        int var2 = this.getMaxLines();
        if (var2 != -1) {
            CharSequence var3 = this.u0.d(this.y0, this.z0);
        }
        boolean var4 = var3.equals(this.y0);
        if (!var4) {
            this.x0 = true;
            this.setText(var3);
            this.x0 = false;
            this.x0 = false;
            throw var5;
        }
        this.w0 = false;
        this.v0 = false;
        return;
    }

    public void onDraw(Canvas p0) {
        if (this.A0) {
            if (this.w0) {
                this.t();
            }
        }
        super.onDraw(p0);
        return;
    }

    public void setText(CharSequence p0, TextView$BufferType p1) {
        if (!this.x0) {
            this.y0 = p0;
            if (p0 != null) {
                String var1 = p0.toString();
            } else {
            }
            this.z0 = null;
            this.w0 = true;
        }
        super.setText(p0, p1);
        return;
    }

    public void setUseFilenameEllipsize(boolean p0) {
        this.A0 = p0;
        return;
    }
}
