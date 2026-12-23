// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d7.u1 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d7;

import android.view.View;
import com.alphainventor.filemanager.musicplayer.PlaybackControlsFragment;

public final class u1 implements View$OnLayoutChangeListener {

    public final PlaybackControlsFragment a;

    public u1(PlaybackControlsFragment p0) {
        new Object();
        new Object().a = p0;
        return;
    }

    public final void onLayoutChange(View p0, int p1, int p2, int p3, int p4, int p5, int p6, int p7, int p8) {
        PlaybackControlsFragment.P2(this.a, p0, p1, p2, p3, p4, p5, p6, p7, p8);
        return;
    }
}
