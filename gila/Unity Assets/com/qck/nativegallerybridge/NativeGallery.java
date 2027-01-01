// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.qck.nativegallerybridge.NativeGallery (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.qck.nativegallerybridge;

import android.content.Context;

public class NativeGallery {

    public static final int MEDIA_TYPE_VIDEO = 2;
    public static boolean PermissionFreeMode = false;
    public static boolean mediaSaveOmitDCIM = false;
    public static boolean overwriteExistingMedia = false;

    static {
        return;
    }

    public NativeGallery() {
        super();
        return;
    }

    public static boolean CanSelectMultipleMedia() {
        return true;
    }

    public static boolean CanSelectMultipleMediaTypes() {
        return true;
    }

    public static int CheckPermission(Context p0, boolean p1, int p2) {
        if (NativeGallery.PermissionFreeMode) {
            return 1;
        }
        if (!p1) {
            return 1;
        }
        if (Build$VERSION.SDK_INT >= 33) {
            ApplicationInfo var1 = p0.getApplicationInfo();
            if (var1.targetSdkVersion >= 33) { break; }
        }
        int var2 = p0.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE");
        if (var2 != 0) {
            return 0;
        }
        return 1;
    }

    public static String GetExternalStoragePublicDirectory() {
        File var1 = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MOVIES);
        String var2 = var1.getAbsolutePath();
        return var2;
    }

    public static void OpenSettings(Context p0) {
        String var1 = p0.getPackageName();
        Uri var2 = Uri.fromParts("package", var1, null);
        Intent var3 = new Intent();
        Intent var4 = var3.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
        Intent var5 = var3.setData(var2);
        p0.startActivity(var3);
        return;
    }

    public static void RequestPermission(Context p0, NativeGalleryPermissionReceiver p1, boolean p2, int p3, int p4) {
        int var1 = NativeGallery.CheckPermission(p0, p2, p3);
        if (var1 == 1) {
            p1.OnPermissionResult(1);
            return;
        }
        if (p4 == 0) {
            p1.OnPermissionResult(0);
            return;
        }
        Bundle var2 = new Bundle();
        var2.putBoolean("NG_ReadOnly", p2);
        var2.putInt("NG_MediaType", p3);
        NativeGalleryPermissionFragment var3 = new NativeGalleryPermissionFragment(p1);
        var3.setArguments(var2);
        FragmentManager var4 = p0.getFragmentManager();
        FragmentTransaction var5 = var4.beginTransaction();
        FragmentTransaction var6 = var5.add(0, var3);
        int var7 = var6.commitAllowingStateLoss();
        return;
    }

    public static String SaveMedia(Context p0, int p1, String p2, String p3) {
        File var1 = new File(p2);
        boolean var2 = var1.exists();
        if (!var2) {
            int var3 = Log.e("LCK", "Original media file is missing or inaccessible!");
            return "";
        }
        int var4 = p2.lastIndexOf(47);
        int var5 = p2.lastIndexOf(46);
        if (var4 >= 0) {
            String var6 = p2.substring((var4 + 1));
        }
        if (var5 >= 0) {
            String var7 = p2.substring((var5 + 1));
        }
        int var8 = "".length();
        if (var8 > 0) {
            MimeTypeMap var9 = MimeTypeMap.getSingleton();
            String var10 = "".toLowerCase(Locale.ENGLISH);
            String var11 = var9.getMimeTypeFromExtension(var10);
        }
        ContentValues var12 = new ContentValues();
        var12.put("title", p2);
        var12.put("_display_name", p2);
        long var13 = System.currentTimeMillis();
        Long var14 = Long.valueOf((var13 / 1000L));
        var12.put("date_added", var14);
        if (false) {
            int var15 = 0.length();
            if (var15 > 0) {
                var12.put("mime_type", null);
            }
        }
        if (NativeGallery.mediaSaveOmitDCIM) {
            StringBuilder var16 = new StringBuilder();
            var16.append(p3);
            var16.append("/");
            String var17 = var16.toString();
        } else {
            StringBuilder var18 = new StringBuilder("DCIM/");
            var18.append(p3);
            var18.append("/");
            String var19 = var18.toString();
        }
        var12.put("relative_path", var19);
        long var20 = System.currentTimeMillis();
        Long var21 = Long.valueOf(var20);
        var12.put("datetaken", var21);
        if (0 < 2) {
            Boolean var22 = Boolean.valueOf(true);
            var12.put("is_pending", var22);
            if (0 == 1) {
                int var23 = "".length();
                if (var23 > 0) {
                    int var24 = p2.length();
                    int var25 = "".length();
                    if (var24 > var25) {
                        int var26 = p2.length();
                        int var27 = "".length();
                        String var28 = p2.substring(0, ((var26 - var27) + -1));
                    }
                }
                StringBuilder var29 = new StringBuilder();
                var29.append(p2);
                var29.append(" ");
                SimpleDateFormat var30 = new SimpleDateFormat("yyyy-MM-dd'T'HH.mm.ss");
                Date var31 = new Date();
                String var32 = var30.format(var31);
                var29.append(var32);
                String var33 = var29.toString();
                int var34 = "".length();
                if (var34 > 0) {
                    StringBuilder var35 = new StringBuilder();
                    var35.append(var33);
                    var35.append(".");
                    var35.append("");
                    String var36 = var35.toString();
                }
                var12.put("title", var36);
                var12.put("_display_name", var36);
            }
            if (!NativeGallery.overwriteExistingMedia) {
                ContentResolver var37 = p0.getContentResolver();
                Uri var38 = var37.insert(MediaStore$Video$Media.EXTERNAL_CONTENT_URI, var12);
            } else {
                String var39 = var12.getAsString("relative_path");
                new String[2][0] = var39;
                String var40 = var12.getAsString("_display_name");
                new String[2][1] = var40;
                ContentResolver var41 = p0.getContentResolver();
                new String[1][0] = "_id";
                Cursor var42 = var41.query(MediaStore$Video$Media.EXTERNAL_CONTENT_URI, new String[1], "relative_path=? AND _display_name=?", new String[2], null);
                if (var42 != null) {
                    boolean var43 = var42.moveToFirst();
                    if (var43) {
                        int var44 = var42.getColumnIndex("_id");
                        long var45 = var42.getLong(var44);
                        Uri var46 = ContentUris.withAppendedId(MediaStore$Video$Media.EXTERNAL_CONTENT_URI, var45);
                        int var47 = Log.d("LCK", "Overwriting existing media");
                    } else {
                        if (var42 == null) { break; }
                    }
                }
                int var55 = Log.e("LCK", "Couldn't overwrite existing media's metadata:", var52);
                if (false) {
                    0.close();
                }
                if (true) {
                    ContentResolver var56 = p0.getContentResolver();
                    Uri var57 = var56.insert(MediaStore$Video$Media.EXTERNAL_CONTENT_URI, var12);
                }
            }
            if (var57 != null) {
                ContentResolver var58 = p0.getContentResolver();
                OutputStream var59 = var58.openOutputStream(var57);
                boolean var60 = NativeGalleryUtils.WriteFileToStream(var1, var59);
                if (var60) {
                    Boolean var61 = Boolean.valueOf(false);
                    var12.put("is_pending", var61);
                    ContentResolver var62 = p0.getContentResolver();
                    int var63 = var62.update(var57, var12, null, null);
                    StringBuilder var64 = new StringBuilder();
                    var64.append("Saved media to: ");
                    String var65 = var57.toString();
                    var64.append(var65);
                    String var66 = var64.toString();
                    int var67 = Log.d("LCK", var66);
                    Intent var68 = new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE");
                    Intent var69 = var68.setData(var57);
                    p0.sendBroadcast(var68);
                    int var71 = Log.e("LCK", "Exception:", var70);
                    String var72 = NativeGalleryUtils.GetPathFromURI(p0, var57);
                    if (var72 != null) {
                        int var73 = var72.length();
                        if (var73 <= 0) {
                            String var74 = var57.toString();
                        }
                    }
                    return var74;
                    int var77 = Log.e("LCK", "Exception:", var76);
                    if (NativeGallery.overwriteExistingMedia) {
                        Class var78 = var76.getClass();
                        String var79 = var78.getName();
                        boolean var80 = var79.equals("android.app.RecoverableSecurityException");
                        if (var80) {
                            Class var81 = var76.getClass();
                            Method var82 = var81.getMethod("getUserAction", new Class[0]);
                            Object var83 = var82.invoke(var76, new Object[0]);
                            PendingIntent var84 = var83.getActionIntent();
                            IntentSender var85 = var84.getIntentSender();
                            p0.startIntentSender(var85, null, 0, 0, 0);
                            String var86 = NativeGalleryUtils.GetPathFromURI(p0, var57);
                            if (var86 != null) {
                                int var87 = var86.length();
                                if (var87 <= 0) { break; }
                            } else {
                                String var88 = var57.toString();
                            }
                            return var88;
                            int var90 = Log.e("LCK", "RecoverableSecurityException failure:", var89);
                            return "";
                        }
                    }
                    ContentResolver var91 = p0.getContentResolver();
                    int var92 = var91.delete(var57, null, null);
                    return "";
                    if (0 == 1) {
                        int var94 = Log.e("LCK", "Exception:", var75);
                    }
                    ContentResolver var95 = p0.getContentResolver();
                    int var96 = var95.delete(var57, null, null);
                }
            }
            if (!(NativeGallery.overwriteExistingMedia)) {
                continue;
                if (false) {
                    0.close();
                }
                throw var53;
            }
        }
        return "";
    }

    public static void saveMediaAsync(Context p0, String p1, String p2, NativeGallery$SaveMediaCallback p3) {
        NativeGallery$SaveMediaTask var1 = new NativeGallery$SaveMediaTask(p0, p1, p2, p3);
        AsyncTask var2 = var1.execute(new Void[0]);
        return;
    }
}
