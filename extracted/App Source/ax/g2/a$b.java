// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.g2.a$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.g2;

import android.os.Handler;
import android.os.Message;
import ax.na.b;

public final class a$b implements Handler$Callback, AudioManager$OnAudioFocusChangeListener {

    public final b X;
    public final Handler q;

    public a$b(b p0, Handler p1) {
        new Object();
        new Object().X = p0;
        Looper var3 = p1.getLooper();
        new Handler(var3, new Object());
        new Object().q = new Handler(var3, new Object());
        return;
    }

    public final boolean handleMessage(Message p0) {
        if (p0.what != 2782386) {
            // jump to target [offset 11]
        }
        this.X.onAudioFocusChange(p0.arg1);
        return 1;
        return 0;
    }

    public final void onAudioFocusChange(int p0) {
        Message var1 = Message.obtain(this.q, 2782386, p0, 0);
        boolean var2 = this.q.sendMessage(var1);
        return;
    }
}
