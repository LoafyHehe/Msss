// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.gilla.gallery.GillaGallery (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.gilla.gallery;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;

public final class GillaGallery {

    private static final String TAG = "Gilla";
    private static Context app;

    private GillaGallery() {
        super();
        return;
    }

    private static String alreadyThere(ContentResolver p0, Uri p1, String p2, String p3, long p4) {
        new String[2][0] = "_id";
        new String[2][1] = "_size";
        new String[2][0] = p2;
        new String[2][1] = p3;
        Cursor var1 = p0.query(p1, new String[2], "relative_path=? AND _display_name=?", new String[2], null);
        if (var1 == null) {
            if (var1 != null) {
                var1.close();
            }
            return null;
        }
        boolean var2 = var1.moveToNext();
        if (var2) {
            long var3 = var1.getLong(0);
            Uri var4 = ContentUris.withAppendedId(p1, var3);
            boolean var5 = var1.isNull(1);
            if (!(var5)) {
                long var6 = var1.getLong(1);
            }
            if (Long.compare(var6, p4) == 0) {
                String var7 = GillaGallery.pathOf(p0, var4);
                if (var1 != null) {
                    var1.close();
                }
                return var7;
            }
            if (Long.compare(var6, 0L) < 0) { continue; }
            if (Long.compare(var6, p4) >= 0) { continue; }
            int var8 = p0.delete(var4, null, null);
            StringBuilder var9 = new StringBuilder();
            var9.append("GillaGallery: a cut-off ");
            var9.append(p3);
            var9.append(" (");
            var9.append(var6);
            var9.append(" of ");
            var9.append(p4);
            var9.append(" bytes) taken out of the gallery");
            String var10 = var9.toString();
            int var11 = Log.i("Gilla", var10);
            continue;
            StringBuilder var13 = new StringBuilder();
            var13.append("GillaGallery: a cut-off ");
            var13.append(p3);
            var13.append(" is in the gallery and isn't the game's to delete: ");
            var13.append(var12);
            String var14 = var13.toString();
            int var15 = Log.w("Gilla", var14);
            continue;
        }
        if (var1 != null) {
            StringBuilder var18 = new StringBuilder();
            var18.append("GillaGallery: couldn't look for ");
            var18.append(p3);
            var18.append(" in the gallery: ");
            var18.append(var16);
            String var19 = var18.toString();
            int var20 = Log.w("Gilla", var19);
            if (var1 != null) {
                var1.close();
            }
        }
        return null;
        if (var1 != null) {
            var1.close();
        }
        throw var21;
    }

    public static void init(Context p0) {
        Context var1 = p0.getApplicationContext();
        if (var1 != null) {
        }
        GillaGallery.app = var1;
        return;
    }

    private static String pathOf(ContentResolver p0, Uri p1) {
        new String[1][0] = "_data";
        Cursor var1 = p0.query(p1, new String[1], null, null, null);
        if (var1 != null) {
            boolean var2 = var1.moveToFirst();
            if (var2) {
                boolean var3 = var1.isNull(0);
                if (!var3) {
                    String var4 = var1.getString(0);
                    if (var4 != null) {
                        int var5 = var4.length();
                        if (var5 > 0) {
                            if (var1 != null) {
                                var1.close();
                            }
                            return var4;
                        }
                    }
                }
            }
        }
        if (var1 != null) {
            if (var1 != null) {
                var1.close();
            }
        }
        String var6 = p1.toString();
        return var6;
    }

    public static String save(String p0, String p1, String p2, String p3) {
        if (GillaGallery.app == null) {
            return "!init was never called";
        }
        File var1 = new File(p0);
        boolean var2 = var1.isFile();
        if (!var2) {
            StringBuilder var3 = new StringBuilder("!no file at ");
            var3.append(p0);
            String var4 = var3.toString();
            return var4;
        }
        long var5 = var1.length();
        boolean var6 = p1.endsWith("/");
        if (!(var6)) {
            StringBuilder var7 = new StringBuilder();
            var7.append(p1);
            var7.append("/");
            String var8 = var7.toString();
        }
        boolean var9 = p3.startsWith("video/");
        if (var9) {
            Uri var10 = MediaStore$Video$Media.getContentUri("external_primary");
        } else {
            Uri var11 = MediaStore$Images$Media.getContentUri("external_primary");
        }
        ContentResolver var12 = GillaGallery.app.getContentResolver();
        String var13 = GillaGallery.alreadyThere(var12, var11, var8, p2, var5);
        if (var13 != null) {
            StringBuilder var14 = new StringBuilder("GillaGallery: ");
            var14.append(p2);
            var14.append(" is in the gallery already: ");
            var14.append(var13);
            String var15 = var14.toString();
            int var16 = Log.i("Gilla", var15);
            return var13;
        }
        ContentValues var17 = new ContentValues();
        var17.put("_display_name", p2);
        var17.put("mime_type", p3);
        var17.put("relative_path", var8);
        Integer var18 = Integer.valueOf(1);
        var17.put("is_pending", var18);
        long var19 = var1.lastModified();
        if (Long.compare(var19, 0L) <= 0) {
            long var20 = System.currentTimeMillis();
        }
        Long var21 = Long.valueOf(var20);
        var17.put("datetaken", var21);
        Uri var22 = var12.insert(var11, var17);
        if (var22 == null) {
            return "!Android wouldn't add it to the gallery";
        }
        ParcelFileDescriptor var23 = var12.openFileDescriptor(var22, "w");
        if (var23 != null) {
            ParcelFileDescriptor$AutoCloseOutputStream var24 = new ParcelFileDescriptor$AutoCloseOutputStream(var23);
            FileInputStream var25 = new FileInputStream(var1);
            int var26 = var25.read(new byte[1048576]);
            if (var26 > 0) {
                var24.write(new byte[1048576], 0, var26);
                continue;
            }
            var24.flush();
            FileDescriptor var27 = var24.getFD();
            var27.sync();
            var25.close();
            var24.close();
            if (Long.compare(0L, var5) != 0) {
                int var28 = var12.delete(var22, null, null);
                StringBuilder var29 = new StringBuilder();
                var29.append("!copied ");
                var29.append(0L);
                var29.append(" of its ");
                var29.append(var5);
                var29.append(" bytes");
                String var30 = var29.toString();
                return var30;
            }
            ContentValues var31 = new ContentValues();
            Integer var32 = Integer.valueOf(0);
            var31.put("is_pending", var32);
            int var33 = var12.update(var22, var31, null, null);
            if (var33 >= 1) {
                boolean var34 = GillaGallery.stillHidden(var12, var22);
                if (!var34) { break; }
            }
            int var35 = var12.update(var22, var31, null, null);
            if (var35 >= 1) {
                boolean var36 = GillaGallery.stillHidden(var12, var22);
                if (!(var36)) {
                    String var37 = GillaGallery.pathOf(var12, var22);
                    StringBuilder var38 = new StringBuilder();
                    var38.append("GillaGallery: saved ");
                    var38.append(p2);
                    var38.append(" (");
                    var38.append(var5);
                    var38.append(" bytes) to ");
                    var38.append(var37);
                    String var39 = var38.toString();
                    int var40 = Log.i("Gilla", var39);
                    return var37;
                }
            }
            int var41 = var12.delete(var22, null, null);
            return "!Android wouldn't show it in the gallery";
            if (var25 != null) {
                var25.close();
            }
            var24.close();
            throw var42;
        }
        IllegalStateException var44 = new IllegalStateException("Android gave no file to write it to");
        throw var44;
        StringBuilder var47 = new StringBuilder("GillaGallery: couldn't save ");
        var47.append(p0);
        var47.append(" to the gallery");
        String var48 = var47.toString();
        int var49 = Log.e("Gilla", var48, var45);
        if (var22 != null) {
            int var50 = var12.delete(var22, null, null);
        }
        StringBuilder var51 = new StringBuilder("!");
        var51.append(var45);
        String var52 = var51.toString();
        return var52;
    }

    private static boolean stillHidden(ContentResolver p0, Uri p1) {
        new String[1][0] = "is_pending";
        Cursor var1 = p0.query(p1, new String[1], null, null, null);
        if (var1 != null) {
            boolean var2 = var1.moveToFirst();
            if (var2) {
                boolean var3 = var1.isNull(0);
                if (!var3) {
                    int var4 = var1.getInt(0);
                    if (var4 == 0) {
                    }
                }
                if (var1 != null) {
                    var1.close();
                }
                return false;
            }
        }
        if (var1 != null) {
            var1.close();
        }
        return true;
        StringBuilder var7 = new StringBuilder("GillaGallery: couldn't look whether ");
        var7.append(p1);
        var7.append(" is shown: ");
        var7.append(var5);
        String var8 = var7.toString();
        int var9 = Log.w("Gilla", var8);
        if (var1 != null) {
            var1.close();
        }
        return false;
        if (var1 != null) {
            var1.close();
        }
        throw var10;
    }
}
