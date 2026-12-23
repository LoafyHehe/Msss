// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.widget.SquareImageView (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.widget;

import android.content.Context;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;

public class SquareImageView extends AppCompatImageView {

    public SquareImageView(Context p0, AttributeSet p1) {
        super(p0, p1);
        return;
    }

    public void onMeasure(int p0, int p1) {
        super.onMeasure(p0, p1);
        int var1 = this.getMeasuredWidth();
        int var2 = this.getMeasuredWidth();
        this.setMeasuredDimension(var1, var2);
        return;
    }
}
