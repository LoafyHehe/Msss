// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.android.ex.photo.PhotoViewPager$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.android.ex.photo;

public enum PhotoViewPager$b {

    public static PhotoViewPager$b X;
    public static PhotoViewPager$b Y;
    public static PhotoViewPager$b Z;
    private static final PhotoViewPager$b[] n0;
    public static PhotoViewPager$b q;

    static {
        PhotoViewPager$b var1 = new PhotoViewPager$b("NONE", 0);
        PhotoViewPager$b.q = var1;
        PhotoViewPager$b var2 = new PhotoViewPager$b("LEFT", 1);
        PhotoViewPager$b.X = var2;
        PhotoViewPager$b var3 = new PhotoViewPager$b("RIGHT", 2);
        PhotoViewPager$b.Y = var3;
        PhotoViewPager$b var4 = new PhotoViewPager$b("BOTH", 3);
        PhotoViewPager$b.Z = var4;
        PhotoViewPager$b[] var5 = PhotoViewPager$b.c();
        PhotoViewPager$b.n0 = var5;
        return;
    }

    private PhotoViewPager$b(String p0, int p1) {
        super(p0, p1);
        return;
    }

    private static PhotoViewPager$b[] c() {
        new PhotoViewPager$b[4][0] = PhotoViewPager$b.q;
        new PhotoViewPager$b[4][1] = PhotoViewPager$b.X;
        new PhotoViewPager$b[4][2] = PhotoViewPager$b.Y;
        new PhotoViewPager$b[4][3] = PhotoViewPager$b.Z;
        return new PhotoViewPager$b[4];
    }

    public static PhotoViewPager$b valueOf(String p0) {
        Enum var1 = Enum.valueOf(PhotoViewPager$b.class, p0);
        return var1;
    }

    public static PhotoViewPager$b[] values() {
        Object var1 = PhotoViewPager$b.n0.clone();
        return var1;
    }
}
