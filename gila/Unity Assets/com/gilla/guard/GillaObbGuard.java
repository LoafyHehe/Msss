// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.gilla.guard.GillaObbGuard (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.gilla.guard;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import java.io.File;

public final class GillaObbGuard extends ContentProvider {

    private static final String TAG = "GillaObbGuard";
    private static String leftFiles = "";
    private static String removedFiles = "";

    static {
        return;
    }

    public GillaObbGuard() {
        super();
        return;
    }

    private static String cut(String p0) {
        int var1 = p0.length();
        if (var1 > 160) {
            String var2 = p0.substring(0, 160);
        }
        return var2;
    }

    private static boolean gone(File p0) {
        Path var1 = p0.toPath();
        new LinkOption[1][0] = LinkOption.NOFOLLOW_LINKS;
        boolean var2 = Files.notExists(var1, new LinkOption[1]);
        return var2;
        boolean var3 = var2.exists();
        return (var3 ^ 1);
    }

    private static boolean isLink(File p0) {
        Path var1 = p0.toPath();
        new LinkOption[1][0] = LinkOption.NOFOLLOW_LINKS;
        BasicFileAttributes var2 = Files.readAttributes(var1, BasicFileAttributes.class, new LinkOption[1]);
        boolean var3 = var2.isSymbolicLink();
        return var3;
        return true;
    }

    public static String left() {
        return GillaObbGuard.leftFiles;
    }

    private static boolean remove(File p0) {
        boolean var1 = GillaObbGuard.isLink(p0);
        if (!var1) {
            boolean var2 = p0.isDirectory();
            if (var2) {
                File[] var3 = p0.listFiles();
            }
        }
        if (false) {
            if (0 < 0.length) {
                boolean var4 = GillaObbGuard.remove(0[0]);
                continue;
            }
        }
        boolean var5 = p0.delete();
        if (!var5) {
            boolean var6 = GillaObbGuard.gone(p0);
            if (!(var6)) {
                return false;
            }
        }
        return true;
    }

    public static String removed() {
        return GillaObbGuard.removedFiles;
    }

    static void sweep(Context p0) {
        if (p0 != null) {
            File[] var1 = p0.getObbDirs();
            if (var1 != null) { break; }
        }
        return;
        StringBuilder var2 = new StringBuilder();
        StringBuilder var3 = new StringBuilder();
        if (0 < var1.length) {
            if (var1[0] != null) {
                File[] var4 = var1[0].listFiles();
                if (var4 != null) {
                    if (0 < var4.length) {
                        boolean var5 = GillaObbGuard.remove(var4[0]);
                        if (!(var5)) {
                        }
                        int var6 = var3.length();
                        if (var6 > 0) {
                            var3.append(", ");
                        }
                        String var7 = var4[0].getName();
                        var3.append(var7);
                        StringBuilder var8 = new StringBuilder();
                        if (!(var5)) {
                        }
                        var8.append("couldn't delete ");
                        String var9 = var4[0].getAbsolutePath();
                        var8.append(var9);
                        var8.append(": Gilla ships no OBB, and Unity would load the game's data from it");
                        String var10 = var8.toString();
                        int var11 = Log.w("GillaObbGuard", var10);
                        continue;
                    }
                }
            }
            continue;
        }
        String var12 = var2.toString();
        String var13 = GillaObbGuard.cut(var12);
        GillaObbGuard.removedFiles = var13;
        String var14 = var3.toString();
        String var15 = GillaObbGuard.cut(var14);
        GillaObbGuard.leftFiles = var15;
        return;
    }

    public int delete(Uri p0, String p1, String[] p2) {
        return 0;
    }

    public String getType(Uri p0) {
        return null;
    }

    public Uri insert(Uri p0, ContentValues p1) {
        return null;
    }

    public boolean onCreate() {
        Context var1 = this.getContext();
        GillaObbGuard.sweep(var1);
        StringBuilder var3 = new StringBuilder("couldn't look for OBB files: ");
        var3.append(var2);
        String var4 = var3.toString();
        int var5 = Log.w("GillaObbGuard", var4);
        return true;
    }

    public Cursor query(Uri p0, String[] p1, String p2, String[] p3, String p4) {
        return null;
    }

    public int update(Uri p0, ContentValues p1, String p2, String[] p3) {
        return 0;
    }
}
