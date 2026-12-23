// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.f3.j$h$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.f3;

import android.media.Spatializer;

class j$h$a implements Spatializer$OnSpatializerStateChangedListener {

    final j a;
    final j$h b;

    public j$h$a(j$h p0, j p1) {
        this.b = p0;
        this.a = p1;
        new Object();
        return;
    }

    public void onSpatializerAvailableChanged(Spatializer p0, boolean p1) {
        j.E(this.a);
        return;
    }

    public void onSpatializerEnabledChanged(Spatializer p0, boolean p1) {
        j.E(this.a);
        return;
    }
}
