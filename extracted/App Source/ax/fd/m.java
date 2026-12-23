// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.fd.m (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.fd;

import ax.wc.q0;

public final class m implements f, q0 {

    public final Object X;
    public final byte q;

    public m(Object p0, byte p1) {
        this.q = p1;
        this.X = p0;
        new Object();
        return;
    }

    public Object a() {
        ContentProviderClient var1 = this.X.a.acquireUnstableContentProviderClient(this.X.b);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 11]
        }
        int var5 = Log.w("ConfigurationContentLdr", "Unable to acquire ContentProviderClient, using default values");
        Cursor var6 = var1.query(this.X.b, y6.i, 0, 0, 0);
        if (var6 != null && var6 != 0) {
            // jump to target [offset 16]
        }
        int var10 = Log.w("ConfigurationContentLdr", "ContentProvider query returned null cursor, using default values");
        boolean var11 = var1.release();
        int var12 = var6.getCount();
        if (var12 != null && var12 != 0) {
            // jump to target [offset 12]
        }
        var6.close();
        if (Collections.EMPTY_MAP > 256) {
            // jump to target [offset 9]
        }
        new s(Collections.EMPTY_MAP);
        new HashMap(new s(Collections.EMPTY_MAP), 1065353216);
        boolean var22 = var6.moveToNext();
        if (var22 == null || var22 == 0) {
            // jump to target [offset 16]
        }
        String var26 = var6.getString(0);
        String var27 = var6.getString(1);
        Object var28 = new s(Collections.EMPTY_MAP).put(var26, var27);
        boolean var29 = var6.isAfterLast();
        if (var29 != null && var29 != 0) {
            // jump to target [offset -51]
        }
        int var33 = Log.w("ConfigurationContentLdr", "Cursor read incomplete (ContentProvider dead?), using default values");
        if (var6 == null || var6 == 0) {
            // jump to target [offset 10]
        }
        var6.close();
        var29.addSuppressed(Collections.EMPTY_MAP);
        throw var29;
        int var40 = Log.w("ConfigurationContentLdr", "ContentProvider query failed, using default values", Collections.EMPTY_MAP);
        return Collections.EMPTY_MAP;
        boolean var42 = var1.release();
        throw Collections.EMPTY_MAP;
        new i("ConfigurationContentLdr".q);
        return new i("ConfigurationContentLdr".q);
    }

    public void b(Object p0) {
        this.X.q.a.p();
        return;
    }
}
