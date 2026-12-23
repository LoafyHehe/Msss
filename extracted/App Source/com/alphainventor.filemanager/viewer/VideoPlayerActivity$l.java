// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.viewer.VideoPlayerActivity$l (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.viewer;

import android.view.View;
import android.widget.AdapterView;

class VideoPlayerActivity$l implements AdapterView$OnItemSelectedListener {

    final VideoPlayerActivity X;
    final d q;

    public VideoPlayerActivity$l(VideoPlayerActivity p0, d p1) {
        this.q = p1;
        this.X = p0;
        super();
        return;
    }

    public void onItemSelected(AdapterView p0, View p1, int p2, long p3) {
        Object var1 = this.q.getItem(p2);
        if (var1 != null) {
            VideoPlayerActivity.G0(this.X, var1.b, true);
        }
        return;
    }

    public void onNothingSelected(AdapterView p0) {
        return;
    }
}
