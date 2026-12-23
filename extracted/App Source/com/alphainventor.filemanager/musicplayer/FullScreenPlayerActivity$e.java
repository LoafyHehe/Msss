// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.musicplayer.FullScreenPlayerActivity$e (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.musicplayer;

import android.view.View;
import android.widget.AdapterView;
import com.alphainventor.filemanager.viewer.d;

class FullScreenPlayerActivity$e implements AdapterView$OnItemSelectedListener {

    final FullScreenPlayerActivity X;
    final d q;

    public FullScreenPlayerActivity$e(FullScreenPlayerActivity p0, d p1) {
        this.q = p1;
        this.X = p0;
        super();
        return;
    }

    public void onItemSelected(AdapterView p0, View p1, int p2, long p3) {
        Object var1 = this.q.getItem(p2);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 10]
        }
        FullScreenPlayerActivity.a0(this.X, var1.b, 1);
        return;
    }

    public void onNothingSelected(AdapterView p0) {
        return;
    }
}
