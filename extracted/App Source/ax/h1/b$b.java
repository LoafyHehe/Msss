// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.h1.b$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.h1;

import android.graphics.Rect;
import java.util.Comparator;

public final class b$b implements Comparator {

    public final Rect X;
    public final boolean Y;
    public final b$a Z;
    public final Rect q;

    public b$b(boolean p0, b$a p1) {
        new Object();
        new Rect();
        new Object().q = new Rect();
        new Rect();
        new Object().X = new Rect();
        new Object().Y = p0;
        new Object().Z = p1;
        return;
    }

    public final int compare(Object p0, Object p1) {
        Class var1 = this.Z.getClass();
        p0.f(this.q);
        Class var3 = this.Z.getClass();
        p1.f(this.X);
        if (this.q.top >= this.X.top) {
            // jump to target [offset 3]
        }
        if (this.q.top <= this.X.top) {
            // jump to target [offset 3]
        }
        if (this.q.left >= this.X.left) {
            // jump to target [offset 5]
        }
        if (this.Y == null || this.Y == 0) {
            // jump to target [offset 31]
        }
        if (this.q.left <= this.X.left) {
            // jump to target [offset 5]
        }
        if (this.Y == null || this.Y == 0) {
            // jump to target [offset 28]
        }
        if (this.q.bottom >= this.X.bottom) {
            // jump to target [offset 3]
        }
        if (this.q.bottom <= this.X.bottom) {
            // jump to target [offset 3]
        }
        if (this.q.right >= this.X.right) {
            // jump to target [offset 5]
        }
        if (this.Y == null || this.Y == 0) {
            // jump to target [offset 7]
        }
        if (this.q.right <= this.X.right) {
            // jump to target [offset 8]
        }
        if (this.Y == null || this.Y == 0) {
            // jump to target [offset 4]
        }
        return -1;
        return 1;
        return 0;
    }
}
