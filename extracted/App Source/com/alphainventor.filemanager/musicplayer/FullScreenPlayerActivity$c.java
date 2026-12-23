// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.musicplayer.FullScreenPlayerActivity$c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.musicplayer;

import android.widget.SeekBar;

class FullScreenPlayerActivity$c implements SeekBar$OnSeekBarChangeListener {

    boolean a;
    final FullScreenPlayerActivity b;

    public FullScreenPlayerActivity$c(FullScreenPlayerActivity p0) {
        this.b = p0;
        super();
        this.a = 0;
        return;
    }

    public void onProgressChanged(SeekBar p0, int p1, boolean p2) {
        TextView var1 = FullScreenPlayerActivity.V(this.b);
        String var2 = DateUtils.formatElapsedTime(r1, r2);
        var1.setText(var2);
        if (p2 == null || p2 == 0) {
            // jump to target [offset 17]
        }
        if (this.a != null && this.a != 0) {
            // jump to target [offset 13]
        }
        int var10 = p0.getProgress();
        FullScreenPlayerActivity.W(this.b, var1, r1, 0);
        return;
    }

    public void onStartTrackingTouch(SeekBar p0) {
        this.a = 1;
        FullScreenPlayerActivity.X(this.b);
        return;
    }

    public void onStopTrackingTouch(SeekBar p0) {
        this.a = 0;
        int var2 = p0.getProgress();
        FullScreenPlayerActivity.W(this.b, r2, r3, 0);
        return;
    }
}
