// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.j5.f (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.j5;

import android.database.sqlite.SQLiteStatement;
import ax.i5.f;

public final class f extends e implements f {

    public final SQLiteStatement X;

    public f(SQLiteStatement p0) {
        new e(p0);
        new e(p0).X = p0;
        return;
    }

    public final long K0() {
        long var1 = this.X.executeInsert();
        return var1;
    }

    public final int z() {
        int var1 = this.X.executeUpdateDelete();
        return var1;
    }
}
