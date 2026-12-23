// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d7.v1 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d7;

import android.view.MotionEvent;
import android.view.View;
import com.alphainventor.filemanager.musicplayer.PlaybackControlsFragment;

public final class v1 implements View$OnTouchListener {

    public final PlaybackControlsFragment q;

    public v1(PlaybackControlsFragment p0) {
        new Object();
        new Object().q = p0;
        return;
    }

    public final boolean onTouch(View p0, MotionEvent p1) {
        boolean var1 = PlaybackControlsFragment.N2(this.q, p0, p1);
        return var1;
    }
}
