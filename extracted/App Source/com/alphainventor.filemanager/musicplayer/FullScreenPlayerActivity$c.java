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
        this.a = false;
        return;
    }

    public void onProgressChanged(SeekBar p0, int p1, boolean p2) {
        TextView var1 = FullScreenPlayerActivity.V(this.b);
        String var2 = DateUtils.formatElapsedTime(((long) (p1 / 1000)));
        var1.setText(var2);
        if (p2) {
            if (!this.a) {
                int var3 = p0.getProgress();
                FullScreenPlayerActivity.W(this.b, ((long) var3), false);
            }
        }
        return;
    }

    public void onStartTrackingTouch(SeekBar p0) {
        this.a = true;
        FullScreenPlayerActivity.X(this.b);
        return;
    }

    public void onStopTrackingTouch(SeekBar p0) {
        this.a = false;
        int var1 = p0.getProgress();
        FullScreenPlayerActivity.W(this.b, ((long) var1), false);
        return;
    }
}
