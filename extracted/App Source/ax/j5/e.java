// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.j5.e (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.j5;

import android.database.sqlite.SQLiteProgram;
import ax.i5.d;

public class e implements d {

    public final SQLiteProgram q;

    public e(SQLiteProgram p0) {
        new Object();
        new Object().q = p0;
        return;
    }

    public final void D(int p0, double p1) {
        this.q.bindDouble(p0, p1, r4);
        return;
    }

    public final void L(int p0, long p1) {
        this.q.bindLong(p0, p1, r4);
        return;
    }

    public final void P(int p0, byte[] p1) {
        this.q.bindBlob(p0, p1);
        return;
    }

    public final void close() {
        this.q.close();
        return;
    }

    public final void j0(int p0) {
        this.q.bindNull(p0);
        return;
    }

    public final void u(int p0, String p1) {
        Class var1 = p1.getClass();
        this.q.bindString(p0, p1);
        return;
    }
}
