// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.widget.MyViewPager (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;
import androidx.viewpager.widget.ViewPager;

public class MyViewPager extends ViewPager {

    private boolean u1;

    public MyViewPager(Context p0, AttributeSet p1) {
        super(p0, p1);
        this.u1 = true;
        return;
    }

    public void U(boolean p0) {
        this.u1 = p0;
        return;
    }

    public boolean p(KeyEvent p0) {
        if (this.u1) {
            boolean var1 = super.p(p0);
            return var1;
        }
        return false;
    }
}
