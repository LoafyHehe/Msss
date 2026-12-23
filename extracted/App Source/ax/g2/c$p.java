// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.g2.c$p (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.g2;

import android.os.Bundle;
import android.os.Messenger;
import java.util.List;

public final class c$p implements c$o {

    public final Messenger a;

    public c$p(Messenger p0) {
        new Object();
        new Object().a = p0;
        return;
    }

    public final void a(String p0, List p1, Bundle p2, Bundle p3) {
        new Bundle();
        new Bundle().putString("data_media_item_id", p0);
        new Bundle().putBundle("data_options", p2);
        new Bundle().putBundle("data_notify_children_changed_options", p3);
        if (p1 == null || p1 == 0) {
            // jump to target [offset 20]
        }
        if ((p1 instanceof ArrayList) == null || (p1 instanceof ArrayList) == 0) {
            // jump to target [offset 5]
        }
        new ArrayList(p1);
        new Bundle().putParcelableArrayList("data_media_item_list", new ArrayList(p1));
        this.b(3, new Bundle());
        return;
    }

    public final void b(int p0, Bundle p1) {
        Message var1 = Message.obtain();
        var1.what = p0;
        var1.arg1 = 2;
        var1.setData(p1);
        this.a.send(var1);
        return;
    }
}
