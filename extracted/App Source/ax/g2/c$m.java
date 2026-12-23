// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.g2.c$m (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.g2;

public final class c$m {

    public final MediaBrowserService$Result a;

    public c$m(MediaBrowserService$Result p0) {
        new Object();
        new Object().a = p0;
        return;
    }

    public final void a(Object p0) {
        if ((p0 instanceof List) == null || (p0 instanceof List) == 0) {
            // jump to target [offset 51]
        }
        int var4 = p0.size();
        new ArrayList(var4);
        Iterator var6 = p0.iterator();
        boolean var7 = var6.hasNext();
        if (var7 == null || var7 == 0) {
            // jump to target [offset 26]
        }
        Object var11 = var6.next();
        var11.setDataPosition(0);
        Object var13 = MediaBrowser$MediaItem.CREATOR.createFromParcel(var11);
        boolean var14 = new ArrayList(var4).add(var13);
        var11.recycle();
        this.a.sendResult(new ArrayList(var4));
        return;
        if ((var6 instanceof Parcel) == null || (var6 instanceof Parcel) == 0) {
            // jump to target [offset 20]
        }
        var6.setDataPosition(0);
        Object var22 = MediaBrowser$MediaItem.CREATOR.createFromParcel(var6);
        this.a.sendResult(var22);
        var6.recycle();
        return;
        this.a.sendResult(0);
        return;
    }
}
