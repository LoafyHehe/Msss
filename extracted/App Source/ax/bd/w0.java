// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.w0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

public final class w0 {

    public final Object a;

    public w0(Object p0) {
        this.a = p0;
        super();
        return;
    }

    public static w0 b(String p0) {
        boolean var1 = TextUtils.isEmpty(p0);
        if (!var1) {
            int var2 = p0.length();
            if (var2 > 1) {
            } else {
                char var3 = p0.charAt(0);
                i4 var4 = l4.e(var3);
            }
        }
        w0 var5 = new w0(i4.X);
        return var5;
    }

    public Object a() {
        Cursor var1 = this.a.a.query(this.a.b, n.h, null, null, null);
        if (var1 == null) {
            return Collections.EMPTY_MAP;
        }
        int var2 = var1.getCount();
        if (var2 == 0) {
            var1.close();
            return Collections.EMPTY_MAP;
        } else {
            if (var2 <= 256) {
                s var4 = new s(var2);
            } else {
                HashMap var5 = new HashMap(var2, 1065353216);
            }
            boolean var6 = var1.moveToNext();
            if (var6) {
                String var7 = var1.getString(0);
                String var8 = var1.getString(1);
                Object var9 = var5.put(var7, var8);
                continue;
            }
            var1.close();
            return var5;
        }
        var1.close();
        throw var3;
    }
}
