// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.w0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

public final class w0 {

    public final Object a;

    public w0(Object p0) {
        this.a = p0;
        new Object();
        return;
    }

    public static w0 b(String p0) {
        boolean var1 = TextUtils.isEmpty(p0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 20]
        }
        int var5 = p0.length();
        if (var5 <= 1) {
            // jump to target [offset 3]
        }
        char var9 = p0.charAt(0);
        i4 var10 = l4.e(var9);
        new w0(i4.X);
        return new w0(i4.X);
    }

    public Object a() {
        Cursor var1 = this.a.a.query(this.a.b, n.h, 0, 0, 0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 5]
        }
        return Collections.EMPTY_MAP;
        int var6 = var1.getCount();
        if (var6 != null && var6 != 0) {
            // jump to target [offset 10]
        }
        var1.close();
        return Collections.EMPTY_MAP;
        if (Collections.EMPTY_MAP > 256) {
            // jump to target [offset 8]
        }
        new s(Collections.EMPTY_MAP);
        new HashMap(Collections.EMPTY_MAP, 1065353216);
        boolean var17 = var1.moveToNext();
        if (var17 == null || var17 == 0) {
            // jump to target [offset 16]
        }
        String var21 = var1.getString(0);
        String var22 = var1.getString(1);
        Object var23 = new HashMap(Collections.EMPTY_MAP, 1065353216).put(var21, var22);
        var1.close();
        return new HashMap(Collections.EMPTY_MAP, 1065353216);
        var1.close();
        throw var21;
    }
}
