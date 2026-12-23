// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.l6.i (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.l6;

import android.content.Context;
import ax.x6.o0;
import com.alphainventor.filemanager.file.j;
import java.util.HashMap;
import java.util.List;

public enum i {

    public static i A0;
    public static i A1;
    public static i B0;
    public static i B1;
    public static i C0;
    public static i C1;
    public static i D0;
    public static i D1;
    public static i E0;
    static HashMap E1;
    public static i F0;
    static final List F1;
    public static i G0;
    static final List G1;
    public static i H0;
    static final List H1;
    public static i I0;
    static final List I1;
    public static i J0;
    static final List J1;
    public static i K0;
    static final List K1;
    public static i L0;
    static final List L1;
    public static i M0;
    static final List M1;
    public static i N0;
    static final List N1;
    public static i O0;
    static final List O1;
    public static i P0;
    static final List P1;
    public static i Q0;
    static final List Q1;
    public static i R0;
    private static final i[] R1;
    public static i S0;
    public static i T0;
    public static i U0;
    public static i V0;
    public static i W0;
    public static i X0;
    public static i Y0;
    public static i Z0;
    public static i a1;
    public static i b1;
    public static i c1;
    public static i d1;
    public static i e1;
    public static i f1;
    public static i g1;
    public static i h1;
    public static i i1;
    public static i j1;
    public static i k1;
    public static i l1;
    public static i m1;
    public static i n1;
    public static i o1;
    public static i p1;
    public static i q1;
    public static i r1;
    public static i s1;
    public static i t0;
    public static i t1;
    public static i u0;
    public static i u1;
    public static i v0;
    public static i v1;
    public static i w0;
    public static i w1;
    public static i x0;
    public static i x1;
    public static i y0;
    public static i y1;
    public static i z0;
    public static i z1;
    private String X;
    private String Y;
    private i Z;
    private boolean n0;
    private boolean o0;
    private boolean p0;
    private final String q;
    private String q0;
    private Class r0;
    private Class s0;

    static {
        new i("HOME", 0, "home", s.class, 0, 0, 0, 0, 1, 0, 0, 0);
        i.t0 = new i("HOME", 0, "home", s.class, 0, 0, 0, 0, 1, 0, 0, 0);
        new i("EMPTY", 1, "empty", 0, 0, 0, 0, 0, 1, 0, 0, 0);
        i.u0 = new i("EMPTY", 1, "empty", 0, 0, 0, 0, 0, 1, 0, 0, 0);
        new i("LOCAL", 2, "local", 0, 0, 0, 0, 0, 0, 0, 0, 0);
        i.v0 = new i("LOCAL", 2, "local", 0, 0, 0, 0, 0, 0, 0, 0, 0);
        new i("MAINSTORAGE", 3, "main", l0.class, s.class, 0, "local", new i("LOCAL", 2, "local", 0, 0, 0, 0, 0, 0, 0, 0, 0), 0, 1, 1, "NameUp");
        i.w0 = new i("MAINSTORAGE", 3, "main", l0.class, s.class, 0, "local", new i("LOCAL", 2, "local", 0, 0, 0, 0, 0, 0, 0, 0, 0), 0, 1, 1, "NameUp");
        new i("SDCARD", 4, "sdcard", l0.class, s.class, 0, "local", new i("LOCAL", 2, "local", 0, 0, 0, 0, 0, 0, 0, 0, 0), 0, 1, 1, "NameUp");
        i.x0 = new i("SDCARD", 4, "sdcard", l0.class, s.class, 0, "local", new i("LOCAL", 2, "local", 0, 0, 0, 0, 0, 0, 0, 0, 0), 0, 1, 1, "NameUp");
        new i("DOWNLOAD", 5, "download", l0.class, s.class, 0, "local", new i("LOCAL", 2, "local", 0, 0, 0, 0, 0, 0, 0, 0, 0), 0, 1, 0, "DateDown");
        i.y0 = new i("DOWNLOAD", 5, "download", l0.class, s.class, 0, "local", new i("LOCAL", 2, "local", 0, 0, 0, 0, 0, 0, 0, 0, 0), 0, 1, 0, "DateDown");
        new i("CAMERA", 6, "camera", l0.class, s.class, 0, "local", new i("LOCAL", 2, "local", 0, 0, 0, 0, 0, 0, 0, 0, 0), 0, 1, 0, "DateDown");
        i.z0 = new i("CAMERA", 6, "camera", l0.class, s.class, 0, "local", new i("LOCAL", 2, "local", 0, 0, 0, 0, 0, 0, 0, 0, 0), 0, 1, 0, "DateDown");
        new i("DUAL_APPS", 7, "dual", l0.class, s.class, 0, "local", new i("LOCAL", 2, "local", 0, 0, 0, 0, 0, 0, 0, 0, 0), 0, 1, 0, "NameUp");
        i.A0 = new i("DUAL_APPS", 7, "dual", l0.class, s.class, 0, "local", new i("LOCAL", 2, "local", 0, 0, 0, 0, 0, 0, 0, 0, 0), 0, 1, 0, "NameUp");
        new i("SYSTEM", 8, "system", l0.class, s.class, "/", "local", new i("LOCAL", 2, "local", 0, 0, 0, 0, 0, 0, 0, 0, 0), 0, 1, 0, "NameUp");
        i.B0 = new i("SYSTEM", 8, "system", l0.class, s.class, "/", "local", new i("LOCAL", 2, "local", 0, 0, 0, 0, 0, 0, 0, 0, 0), 0, 1, 0, "NameUp");
        new i("USBMOUNT", 9, "usbmount", l0.class, s.class, 0, "local", new i("LOCAL", 2, "local", 0, 0, 0, 0, 0, 0, 0, 0, 0), 0, 1, 0, "NameUp");
        i.C0 = new i("USBMOUNT", 9, "usbmount", l0.class, s.class, 0, "local", new i("LOCAL", 2, "local", 0, 0, 0, 0, 0, 0, 0, 0, 0), 0, 1, 0, "NameUp");
        new i("USBVOLUME", 10, "usbvolume", l0.class, s.class, 0, "local", new i("LOCAL", 2, "local", 0, 0, 0, 0, 0, 0, 0, 0, 0), 0, 1, 0, "NameUp");
        i.D0 = new i("USBVOLUME", 10, "usbvolume", l0.class, s.class, 0, "local", new i("LOCAL", 2, "local", 0, 0, 0, 0, 0, 0, 0, 0, 0), 0, 1, 0, "NameUp");
        new i("CHROME_VOLUME", 11, "chrome_volume", l0.class, s.class, 0, "local", new i("LOCAL", 2, "local", 0, 0, 0, 0, 0, 0, 0, 0, 0), 0, 1, 0, "NameUp");
        i.E0 = new i("CHROME_VOLUME", 11, "chrome_volume", l0.class, s.class, 0, "local", new i("LOCAL", 2, "local", 0, 0, 0, 0, 0, 0, 0, 0, 0), 0, 1, 0, "NameUp");
        new i("SDCARD_VOLUME", 12, "sdcard_volume", l0.class, s.class, 0, "local", new i("LOCAL", 2, "local", 0, 0, 0, 0, 0, 0, 0, 0, 0), 0, 1, 1, "NameUp");
        i.F0 = new i("SDCARD_VOLUME", 12, "sdcard_volume", l0.class, s.class, 0, "local", new i("LOCAL", 2, "local", 0, 0, 0, 0, 0, 0, 0, 0, 0), 0, 1, 1, "NameUp");
        new i("LIBRARY", 13, "library", 0, 0, 0, 0, 0, 0, 0, 0, 0);
        i.G0 = new i("LIBRARY", 13, "library", 0, 0, 0, 0, 0, 0, 0, 0, 0);
        new i("IMAGE", 14, "image", k0.class, p.class, "/", "image", new i("LIBRARY", 13, "library", 0, 0, 0, 0, 0, 0, 0, 0, 0), 0, 1, 0, "DateDown");
        i.H0 = new i("IMAGE", 14, "image", k0.class, p.class, "/", "image", new i("LIBRARY", 13, "library", 0, 0, 0, 0, 0, 0, 0, 0, 0), 0, 1, 0, "DateDown");
        new i("AUDIO", 15, "audio", k0.class, p.class, "/", "audio", new i("LIBRARY", 13, "library", 0, 0, 0, 0, 0, 0, 0, 0, 0), 0, 1, 0, "DateDown");
        i.I0 = new i("AUDIO", 15, "audio", k0.class, p.class, "/", "audio", new i("LIBRARY", 13, "library", 0, 0, 0, 0, 0, 0, 0, 0, 0), 0, 1, 0, "DateDown");
        new i("VIDEO", 16, "video", k0.class, p.class, "/", "video", new i("LIBRARY", 13, "library", 0, 0, 0, 0, 0, 0, 0, 0, 0), 0, 1, 0, "DateDown");
        i.J0 = new i("VIDEO", 16, "video", k0.class, p.class, "/", "video", new i("LIBRARY", 13, "library", 0, 0, 0, 0, 0, 0, 0, 0, 0), 0, 1, 0, "DateDown");
        new i("DOCUMENT", 17, "document", k0.class, p.class, "/", "local", new i("LIBRARY", 13, "library", 0, 0, 0, 0, 0, 0, 0, 0, 0), 0, 1, 0, "DateDown");
        i.K0 = new i("DOCUMENT", 17, "document", k0.class, p.class, "/", "local", new i("LIBRARY", 13, "library", 0, 0, 0, 0, 0, 0, 0, 0, 0), 0, 1, 0, "DateDown");
        new i("ARCHIVE", 18, "archive", k0.class, p.class, "/", "local", new i("LIBRARY", 13, "library", 0, 0, 0, 0, 0, 0, 0, 0, 0), 0, 1, 0, "DateDown");
        i.L0 = new i("ARCHIVE", 18, "archive", k0.class, p.class, "/", "local", new i("LIBRARY", 13, "library", 0, 0, 0, 0, 0, 0, 0, 0, 0), 0, 1, 0, "DateDown");
        new i("FAVORITE", 19, "favorite", 0, 0, 0, 0, 0, 0, 0, 0, "NameUp");
        i.M0 = new i("FAVORITE", 19, "favorite", 0, 0, 0, 0, 0, 0, 0, 0, "NameUp");
        new i("NEW_FILES", 20, "new_files", s0.class, v.class, "/", "new_files", 0, 1, 0, 0, "TypeUp");
        i.N0 = new i("NEW_FILES", 20, "new_files", s0.class, v.class, "/", "new_files", 0, 1, 0, 0, "TypeUp");
        new i("REMOTE", 21, "remote", e1.class, 0, 0, 0, 0, 0, 0, 0, 0);
        i.O0 = new i("REMOTE", 21, "remote", e1.class, 0, 0, 0, 0, 0, 0, 0, 0);
        new i("FTP", 22, "FTP", f0.class, l.class, "/", "ftp", new i("REMOTE", 21, "remote", e1.class, 0, 0, 0, 0, 0, 0, 0, 0), 1, 1, 0, "NameUp");
        i.P0 = new i("FTP", 22, "FTP", f0.class, l.class, "/", "ftp", new i("REMOTE", 21, "remote", e1.class, 0, 0, 0, 0, 0, 0, 0, 0), 1, 1, 0, "NameUp");
        new i("SFTP", 23, "SFTP", n1.class, f0.class, "/", "sftp", new i("REMOTE", 21, "remote", e1.class, 0, 0, 0, 0, 0, 0, 0, 0), 1, 1, 0, "NameUp");
        i.Q0 = new i("SFTP", 23, "SFTP", n1.class, f0.class, "/", "sftp", new i("REMOTE", 21, "remote", e1.class, 0, 0, 0, 0, 0, 0, 0, 0), 1, 1, 0, "NameUp");
        new i("SMB", 24, "SMB", o1.class, i0.class, "/", "smb", new i("REMOTE", 21, "remote", e1.class, 0, 0, 0, 0, 0, 0, 0, 0), 1, 1, 0, "NameUp");
        i.R0 = new i("SMB", 24, "SMB", o1.class, i0.class, "/", "smb", new i("REMOTE", 21, "remote", e1.class, 0, 0, 0, 0, 0, 0, 0, 0), 1, 1, 0, "NameUp");
        new i("WEBDAV", 25, "webdav", v1.class, l0.class, "/", "webdav", new i("REMOTE", 21, "remote", e1.class, 0, 0, 0, 0, 0, 0, 0, 0), 1, 1, 0, "NameUp");
        i.S0 = new i("WEBDAV", 25, "webdav", v1.class, l0.class, "/", "webdav", new i("REMOTE", 21, "remote", e1.class, 0, 0, 0, 0, 0, 0, 0, 0), 1, 1, 0, "NameUp");
        new i("LOCAL_NETWORK", 26, "local_network", 0, 0, 0, 0, 0, 0, 0, 0, "NameUp");
        i.T0 = new i("LOCAL_NETWORK", 26, "local_network", 0, 0, 0, 0, 0, 0, 0, 0, "NameUp");
        new i("CLOUD", 27, "cloud", n.class, 0, 0, 0, 0, 0, 0, 0, 0);
        i.U0 = new i("CLOUD", 27, "cloud", n.class, 0, 0, 0, 0, 0, 0, 0, 0);
        new i("DROPBOX", 28, "dropbox", u.class, g.class, "/", "dropbox", new i("CLOUD", 27, "cloud", n.class, 0, 0, 0, 0, 0, 0, 0, 0), 1, 1, 0, "NameUp");
        i.V0 = new i("DROPBOX", 28, "dropbox", u.class, g.class, "/", "dropbox", new i("CLOUD", 27, "cloud", n.class, 0, 0, 0, 0, 0, 0, 0, 0), 1, 1, 0, "NameUp");
        new i("GOOGLEDRIVE", 29, "googledrive", g0.class, m.class, "/", "googledrive", new i("CLOUD", 27, "cloud", n.class, 0, 0, 0, 0, 0, 0, 0, 0), 1, 1, 0, "NameUp");
        i.W0 = new i("GOOGLEDRIVE", 29, "googledrive", g0.class, m.class, "/", "googledrive", new i("CLOUD", 27, "cloud", n.class, 0, 0, 0, 0, 0, 0, 0, 0), 1, 1, 0, "NameUp");
        new i("ONEDRIVE", 30, "onedrive", x0.class, OneDriveFileHelper.class, "/", "onedrive", new i("CLOUD", 27, "cloud", n.class, 0, 0, 0, 0, 0, 0, 0, 0), 1, 1, 0, "NameUp");
        i.X0 = new i("ONEDRIVE", 30, "onedrive", x0.class, OneDriveFileHelper.class, "/", "onedrive", new i("CLOUD", 27, "cloud", n.class, 0, 0, 0, 0, 0, 0, 0, 0), 1, 1, 0, "NameUp");
        new i("YANDEX", 31, "yandexdisk", y1.class, m0.class, "/", "yandex", new i("CLOUD", 27, "cloud", n.class, 0, 0, 0, 0, 0, 0, 0, 0), 1, 1, 0, "NameUp");
        i.Y0 = new i("YANDEX", 31, "yandexdisk", y1.class, m0.class, "/", "yandex", new i("CLOUD", 27, "cloud", n.class, 0, 0, 0, 0, 0, 0, 0, 0), 1, 1, 0, "NameUp");
        new i("PCLOUD", 32, "pcloud", z0.class, c0.class, "/", "pcloud", new i("CLOUD", 27, "cloud", n.class, 0, 0, 0, 0, 0, 0, 0, 0), 1, 1, 0, "NameUp");
        i.Z0 = new i("PCLOUD", 32, "pcloud", z0.class, c0.class, "/", "pcloud", new i("CLOUD", 27, "cloud", n.class, 0, 0, 0, 0, 0, 0, 0, 0), 1, 1, 0, "NameUp");
        new i("BOX", 33, "box", k.class, d.class, "/", "box", new i("CLOUD", 27, "cloud", n.class, 0, 0, 0, 0, 0, 0, 0, 0), 1, 1, 0, "NameUp");
        i.a1 = new i("BOX", 33, "box", k.class, d.class, "/", "box", new i("CLOUD", 27, "cloud", n.class, 0, 0, 0, 0, 0, 0, 0, 0), 1, 1, 0, "NameUp");
        new i("NEXTCLOUD", 34, "nextcloud", t0.class, x.class, "/", "nextcloud", new i("CLOUD", 27, "cloud", n.class, 0, 0, 0, 0, 0, 0, 0, 0), 1, 1, 0, "NameUp");
        i.b1 = new i("NEXTCLOUD", 34, "nextcloud", t0.class, x.class, "/", "nextcloud", new i("CLOUD", 27, "cloud", n.class, 0, 0, 0, 0, 0, 0, 0, 0), 1, 1, 0, "NameUp");
        new i("OWNCLOUD", 35, "owncloud", y0.class, b0.class, "/", "owncloud", new i("CLOUD", 27, "cloud", n.class, 0, 0, 0, 0, 0, 0, 0, 0), 1, 1, 0, "NameUp");
        i.c1 = new i("OWNCLOUD", 35, "owncloud", y0.class, b0.class, "/", "owncloud", new i("CLOUD", 27, "cloud", n.class, 0, 0, 0, 0, 0, 0, 0, 0), 1, 1, 0, "NameUp");
        new i("APP", 36, "app", g.class, 0, "/", "apps", 0, 0, 1, 0, "NameUp");
        i.d1 = new i("APP", 36, "app", g.class, 0, "/", "apps", 0, 0, 1, 0, "NameUp");
        new i("SERVER", 37, "server", i1.class, 0, 0, 0, 0, 0, 0, 0, 0);
        i.e1 = new i("SERVER", 37, "server", i1.class, 0, 0, 0, 0, 0, 0, 0, 0);
        new i("ARCHIVE_VIEWER", 38, "archiveviewer", i.class, b.class, "/", "archiveviewer", 0, 0, 1, 0, "NameUp");
        i.f1 = new i("ARCHIVE_VIEWER", 38, "archiveviewer", i.class, b.class, "/", "archiveviewer", 0, 0, 1, 0, "NameUp");
        new i("ADD_NETWORK", 39, "add_network", 0, 0, 0, 0, 0, 0, 0, 0, 0);
        i.g1 = new i("ADD_NETWORK", 39, "add_network", 0, 0, 0, 0, 0, 0, 0, 0, 0);
        new i("PREMIUM", 40, "premium", 0, 0, 0, 0, 0, 0, 0, 0, 0);
        i.h1 = new i("PREMIUM", 40, "premium", 0, 0, 0, 0, 0, 0, 0, 0, 0);
        new i("DEBUG", 41, "debug", 0, 0, 0, 0, 0, 0, 0, 0, 0);
        i.i1 = new i("DEBUG", 41, "debug", 0, 0, 0, 0, 0, 0, 0, 0, 0);
        new i("USBSTORAGE", 42, "usb", u1.class, k0.class, "/", "usb", 0, 0, 1, 0, "NameUp");
        i.j1 = new i("USBSTORAGE", 42, "usb", u1.class, k0.class, "/", "usb", 0, 0, 1, 0, "NameUp");
        new i("USBDOCUMENT", 43, "usbdocument", t1.class, u1.class, "/", "usbdoc", 0, 0, 1, 0, "NameUp");
        i.k1 = new i("USBDOCUMENT", 43, "usbdocument", t1.class, u1.class, "/", "usbdoc", 0, 0, 1, 0, "NameUp");
        new i("SDCARD_DOCUMENT", 44, "sdcard_document", f1.class, l1.class, "/", "sdcarddoc", 0, 0, 1, 0, "NameUp");
        i.l1 = new i("SDCARD_DOCUMENT", 44, "sdcard_document", f1.class, l1.class, "/", "sdcarddoc", 0, 0, 1, 0, "NameUp");
        new i("ODD_DOCUMENT", 45, "odd_document", u0.class, w0.class, "/", "odddoc", 0, 0, 1, 0, "NameUp");
        i.m1 = new i("ODD_DOCUMENT", 45, "odd_document", u0.class, w0.class, "/", "odddoc", 0, 0, 1, 0, "NameUp");
        new i("CHROME_DOCUMENT", 46, "chrome_document", m.class, e.class, "/", "chromedoc", 0, 0, 1, 0, "NameUp");
        i.n1 = new i("CHROME_DOCUMENT", 46, "chrome_document", m.class, e.class, "/", "chromedoc", 0, 0, 1, 0, "NameUp");
        new i("UNKNOWN_DOCUMENT", 47, "unknown_document", r1.class, t1.class, "/", "unknowndoc", 0, 0, 1, 0, "NameUp");
        i.o1 = new i("UNKNOWN_DOCUMENT", 47, "unknown_document", r1.class, t1.class, "/", "unknowndoc", 0, 0, 1, 0, "NameUp");
        new i("MTP_DOCUMENT", 48, "mtp_document", n0.class, p0.class, "/", "mtpdoc", 0, 0, 1, 0, "NameUp");
        i.p1 = new i("MTP_DOCUMENT", 48, "mtp_document", n0.class, p0.class, "/", "mtpdoc", 0, 0, 1, 0, "NameUp");
        new i("STORAGE_ANALYSIS", 49, "storage_analysis", b.class, 0, 0, 0, 0, 0, 0, 0, 0);
        i.q1 = new i("STORAGE_ANALYSIS", 49, "storage_analysis", b.class, 0, 0, 0, 0, 0, 0, 0, 0);
        new i("LARGE_FILES", 50, "large_files", i0.class, n.class, "/", "local", new i("STORAGE_ANALYSIS", 49, "storage_analysis", b.class, 0, 0, 0, 0, 0, 0, 0, 0), 0, 0, 0, "SizeDown");
        i.r1 = new i("LARGE_FILES", 50, "large_files", i0.class, n.class, "/", "local", new i("STORAGE_ANALYSIS", 49, "storage_analysis", b.class, 0, 0, 0, 0, 0, 0, 0, 0), 0, 0, 0, "SizeDown");
        new i("LARGE_FOLDERS", 51, "large_folders", j0.class, o.class, "/", "local", new i("STORAGE_ANALYSIS", 49, "storage_analysis", b.class, 0, 0, 0, 0, 0, 0, 0, 0), 0, 0, 0, "SizeDown");
        i.s1 = new i("LARGE_FOLDERS", 51, "large_folders", j0.class, o.class, "/", "local", new i("STORAGE_ANALYSIS", 49, "storage_analysis", b.class, 0, 0, 0, 0, 0, 0, 0, 0), 0, 0, 0, "SizeDown");
        new i("APP_CACHES", 52, "app_cache", c.class, a.class, "/", "local", new i("STORAGE_ANALYSIS", 49, "storage_analysis", b.class, 0, 0, 0, 0, 0, 0, 0, 0), 0, 0, 0, "SizeDown");
        i.t1 = new i("APP_CACHES", 52, "app_cache", c.class, a.class, "/", "local", new i("STORAGE_ANALYSIS", 49, "storage_analysis", b.class, 0, 0, 0, 0, 0, 0, 0, 0), 0, 0, 0, "SizeDown");
        new i("DUPLICATE_FILES", 53, "dup_files", v.class, h.class, "/", "local", new i("STORAGE_ANALYSIS", 49, "storage_analysis", b.class, 0, 0, 0, 0, 0, 0, 0, 0), 0, 0, 0, "SizeDown");
        i.u1 = new i("DUPLICATE_FILES", 53, "dup_files", v.class, h.class, "/", "local", new i("STORAGE_ANALYSIS", 49, "storage_analysis", b.class, 0, 0, 0, 0, 0, 0, 0, 0), 0, 0, 0, "SizeDown");
        new i("DUPLICATE_DOWNLOADS", 54, "dup_downloads", v.class, h.class, "/", "local", new i("STORAGE_ANALYSIS", 49, "storage_analysis", b.class, 0, 0, 0, 0, 0, 0, 0, 0), 0, 0, 0, "SizeDown");
        i.v1 = new i("DUPLICATE_DOWNLOADS", 54, "dup_downloads", v.class, h.class, "/", "local", new i("STORAGE_ANALYSIS", 49, "storage_analysis", b.class, 0, 0, 0, 0, 0, 0, 0, 0), 0, 0, 0, "SizeDown");
        new i("RECYCLE_BIN", 55, "recycle_bin", d1.class, d0.class, "/", "recyclebin", 0, 0, 0, 0, "DateDown");
        i.w1 = new i("RECYCLE_BIN", 55, "recycle_bin", d1.class, d0.class, "/", "recyclebin", 0, 0, 0, 0, "DateDown");
        new i("MEDIASTORE_TRASH", 56, "mediastore_trash", q0.class, u.class, "/", "mediastore_trash", 0, 0, 0, 0, "DateDown");
        i.x1 = new i("MEDIASTORE_TRASH", 56, "mediastore_trash", q0.class, u.class, "/", "mediastore_trash", 0, 0, 0, 0, "DateDown");
        new i("RECYCLE_BIN_CARD", 57, "recycle_bin_card", c1.class, 0, "/", 0, 0, 0, 0, 0, 0);
        i.y1 = new i("RECYCLE_BIN_CARD", 57, "recycle_bin_card", c1.class, 0, "/", 0, 0, 0, 0, 0, 0);
        new i("APP_STATS", 58, "appstats", e.class, 0, "/", 0, new i("STORAGE_ANALYSIS", 49, "storage_analysis", b.class, 0, 0, 0, 0, 0, 0, 0, 0), 0, 0, 0, "SizeDown");
        i.z1 = new i("APP_STATS", 58, "appstats", e.class, 0, "/", 0, new i("STORAGE_ANALYSIS", 49, "storage_analysis", b.class, 0, 0, 0, 0, 0, 0, 0, 0), 0, 0, 0, "SizeDown");
        new i("UNUSED_APPS", 59, "unused_apps", s1.class, 0, "/", 0, new i("STORAGE_ANALYSIS", 49, "storage_analysis", b.class, 0, 0, 0, 0, 0, 0, 0, 0), 0, 0, 0, "SizeDown");
        i.A1 = new i("UNUSED_APPS", 59, "unused_apps", s1.class, 0, "/", 0, new i("STORAGE_ANALYSIS", 49, "storage_analysis", b.class, 0, 0, 0, 0, 0, 0, 0, 0), 0, 0, 0, "SizeDown");
        // ... (188 additional opcodes)
    }

    private i(String p0, int p1, String p2, Class p3, Class p4, String p5, String p6, i p7, boolean p8, boolean p9, boolean p10, String p11) {
        new Enum(p0, p1);
        new Enum(p0, p1).q = p2;
        new Enum(p0, p1).X = p5;
        new Enum(p0, p1).Z = p7;
        new Enum(p0, p1).n0 = p8;
        new Enum(p0, p1).o0 = p9;
        new Enum(p0, p1).Y = p6;
        new Enum(p0, p1).q0 = p11;
        new Enum(p0, p1).r0 = p3;
        new Enum(p0, p1).s0 = p4;
        new Enum(p0, p1).p0 = p10;
        return;
    }

    public static boolean A0(i p0) {
        boolean var1 = i.h0(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        boolean var6 = i.X(p0);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        boolean var11 = i.i0(p0);
        if (var11 == null || var11 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public static o0 D(o0 p0) {
        i var1 = p0.d();
        boolean var2 = i.d0(var1);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 22]
        }
        boolean var6 = i.c0(var1);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 3]
        }
        if (i.w0 != var1) {
            // jump to target [offset 3]
        }
        if (i.A0 != var1) {
            // jump to target [offset 3]
        }
        return o0.f;
        boolean var17 = i.X(var1);
        if (var17 != null && var17 != 0) {
            // jump to target [offset 10]
        }
        boolean var21 = i.i0(var1);
        if (var21 == null || var21 == 0) {
            // jump to target [offset 3]
        }
        return 0;
    }

    private int F() {
        int var1 = b.l(this);
        return var1;
    }

    private boolean G() {
        return this.n0;
    }

    public static boolean I(o0 p0) {
        boolean var1 = t.K();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        if (p0 == o0.e) {
            // jump to target [offset 12]
        }
        if (p0 == o0.f) {
            // jump to target [offset 8]
        }
        if (p0 != o0.g) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    public static boolean J(o0 p0) {
        boolean var1 = t.K();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        if (p0 == o0.e) {
            // jump to target [offset 12]
        }
        if (p0 == o0.f) {
            // jump to target [offset 8]
        }
        if (p0 != o0.g) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    public static boolean K(i p0) {
        i var1 = p0.B();
        if (var1 != i.q1) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public static boolean L(i p0) {
        boolean var1 = i.M(p0);
        return var1;
    }

    public static boolean M(i p0) {
        boolean var1 = t.m();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 7]
        }
        if (p0 != i.D0) {
            // jump to target [offset 3]
        }
        return 1;
        if (p0 == i.w0) {
            // jump to target [offset 9]
        }
        if (p0 != i.x0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    public static boolean N(i p0) {
        boolean var1 = i.c0(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        boolean var6 = i.X(p0);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public static boolean P(i p0) {
        i var1 = p0.B();
        if (var1 != i.U0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public static boolean Q(i p0) {
        boolean var1 = i.f0(p0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 11]
        }
        boolean var5 = i.Z(p0);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    public static boolean R(i p0) {
        Class var1 = p0.r();
        boolean var2 = k.class.isAssignableFrom(var1);
        return var2;
    }

    public static boolean S(i p0) {
        boolean var1 = i.h0(p0);
        return var1;
    }

    public static boolean T(i p0) {
        if (p0 == i.l1) {
            // jump to target [offset 45]
        }
        if (p0 == i.F0) {
            // jump to target [offset 41]
        }
        if (p0 == i.C0) {
            // jump to target [offset 37]
        }
        if (p0 == i.D0) {
            // jump to target [offset 33]
        }
        if (p0 == i.k1) {
            // jump to target [offset 29]
        }
        if (p0 == i.j1) {
            // jump to target [offset 25]
        }
        if (p0 == i.n1) {
            // jump to target [offset 21]
        }
        if (p0 == i.E0) {
            // jump to target [offset 17]
        }
        if (p0 == i.m1) {
            // jump to target [offset 13]
        }
        if (p0 == i.o1) {
            // jump to target [offset 9]
        }
        if (p0 != i.p1) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    public static boolean U(i p0) {
        if (p0 != i.w0) {
            // jump to target [offset 3]
        }
        return 1;
        boolean var5 = i.V(p0);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public static boolean V(i p0) {
        boolean var1 = i.c0(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        boolean var6 = i.X(p0);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public static boolean W(i p0) {
        Class var1 = p0.s();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        boolean var6 = a0.class.isAssignableFrom(0);
        return var6;
    }

    public static boolean X(i p0) {
        boolean var1 = i.M1.contains(p0);
        return var1;
    }

    public static boolean Y(i p0) {
        if (p0 == i.w0) {
            // jump to target [offset 9]
        }
        if (p0 != i.x0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    public static boolean Z(i p0) {
        boolean var1 = i.O1.contains(p0);
        return var1;
    }

    public static boolean a0(j p0) {
        if ((p0 instanceof q) != null && (p0 instanceof q) != 0) {
            // jump to target [offset 4]
        }
        return 0;
        boolean var5 = h1.F(0);
        return var5;
    }

    public static boolean b0(i p0) {
        boolean var1 = i.d0(p0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 11]
        }
        boolean var5 = i.Z(p0);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    private static i[] c() {
        array[idx] = i.t0;
        array[idx] = i.u0;
        array[idx] = i.v0;
        array[idx] = i.w0;
        array[idx] = i.x0;
        array[idx] = i.y0;
        array[idx] = i.z0;
        array[idx] = i.A0;
        array[idx] = i.B0;
        array[idx] = i.C0;
        array[idx] = i.D0;
        array[idx] = i.E0;
        array[idx] = i.F0;
        array[idx] = i.G0;
        array[idx] = i.H0;
        array[idx] = i.I0;
        array[idx] = i.J0;
        array[idx] = i.K0;
        array[idx] = i.L0;
        array[idx] = i.M0;
        array[idx] = i.N0;
        array[idx] = i.O0;
        array[idx] = i.P0;
        array[idx] = i.Q0;
        array[idx] = i.R0;
        array[idx] = i.S0;
        array[idx] = i.T0;
        array[idx] = i.U0;
        array[idx] = i.V0;
        array[idx] = i.W0;
        array[idx] = i.X0;
        array[idx] = i.Y0;
        array[idx] = i.Z0;
        array[idx] = i.a1;
        array[idx] = i.b1;
        array[idx] = i.c1;
        array[idx] = i.d1;
        array[idx] = i.e1;
        array[idx] = i.f1;
        array[idx] = i.g1;
        array[idx] = i.h1;
        array[idx] = i.i1;
        array[idx] = i.j1;
        array[idx] = i.k1;
        array[idx] = i.l1;
        array[idx] = i.m1;
        array[idx] = i.n1;
        array[idx] = i.o1;
        array[idx] = i.p1;
        array[idx] = i.q1;
        array[idx] = i.r1;
        array[idx] = i.s1;
        array[idx] = i.t1;
        array[idx] = i.u1;
        array[idx] = i.v1;
        array[idx] = i.w1;
        array[idx] = i.x1;
        array[idx] = i.y1;
        array[idx] = i.z1;
        array[idx] = i.A1;
        array[idx] = i.B1;
        array[idx] = i.C1;
        array[idx] = i.D1;
        return new i[63];
    }

    public static boolean c0(i p0) {
        boolean var1 = i.L1.contains(p0);
        return var1;
    }

    public static boolean d0(i p0) {
        boolean var1 = i.I1.contains(p0);
        return var1;
    }

    public static boolean e0(i p0) {
        boolean var1 = i.J1.contains(p0);
        return var1;
    }

    public static boolean f(i p0) {
        boolean var1 = i.H1.contains(p0);
        return var1;
    }

    public static boolean f0(i p0) {
        boolean var1 = i.d0(p0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 17]
        }
        boolean var5 = i.X(p0);
        if (var5 != null && var5 != 0) {
            // jump to target [offset 11]
        }
        boolean var9 = i.i0(p0);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    public static boolean g(i p0) {
        boolean var1 = i.d0(p0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 11]
        }
        boolean var5 = i.Z(p0);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    public static boolean g0(i p0) {
        if (p0 == i.H0) {
            // jump to target [offset 13]
        }
        if (p0 == i.J0) {
            // jump to target [offset 9]
        }
        if (p0 != i.I0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    public static boolean h(i p0) {
        boolean var1 = i.P1.contains(p0);
        return var1;
    }

    public static boolean h0(i p0) {
        boolean var1 = i.F1.contains(p0);
        return var1;
    }

    public static boolean i(i p0) {
        boolean var1 = i.W(p0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var6 = i.Q1.contains(p0);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    public static boolean i0(i p0) {
        boolean var1 = i.N1.contains(p0);
        return var1;
    }

    public static i j(String p0) {
        i[] var1 = i.values();
        if (0 >= r1) {
            // jump to target [offset 18]
        }
        String var5 = var1[idx].A();
        boolean var6 = var5.equals(p0);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 3]
        }
        return var1[idx];
        return 0;
    }

    public static boolean j0(i p0) {
        boolean var1 = i.f0(p0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 11]
        }
        boolean var5 = i.Z(p0);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    public static String k() {
        File var1 = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM);
        new File(var1, "Camera");
        boolean var3 = new File(var1, "Camera").exists();
        if (var3 == null || var3 == 0) {
            // jump to target [offset 7]
        }
        String var7 = new File(var1, "Camera").getAbsolutePath();
        return var7;
        new File(var7, "100ANDRO");
        boolean var10 = new File(var7, "100ANDRO").exists();
        if (var10 == null || var10 == 0) {
            // jump to target [offset 7]
        }
        String var14 = new File(var7, "100ANDRO").getAbsolutePath();
        return var14;
        new File(var14, "100MEDIA");
        boolean var17 = new File(var14, "100MEDIA").exists();
        if (var17 == null || var17 == 0) {
            // jump to target [offset 7]
        }
        String var21 = new File(var14, "100MEDIA").getAbsolutePath();
        return var21;
        String var23 = var21.getAbsolutePath();
        return var23;
    }

    public static boolean k0(i p0) {
        boolean var1 = i.G1.contains(p0);
        return var1;
    }

    public static boolean m0(o0 p0, boolean p1) {
        i var1 = p0.d();
        int var2 = var1.ordinal();
        if (var2 == 3) {
            // jump to target [offset 61]
        }
        if (var2 == 4) {
            // jump to target [offset 49]
        }
        if (var2 == 7) {
            // jump to target [offset 37]
        }
        if (var2 == 22) {
            // jump to target [offset 13]
        }
        if (var2 == 48) {
            // jump to target [offset 29]
        }
        return 1;
        int var19 = p0.b();
        boolean var20 = l.I0(var19);
        if (var20 == null || var20 == 0) {
            // jump to target [offset 11]
        }
        k var24 = z.e(p0);
        boolean var25 = var24.a();
        return var25;
        return 1;
        j var28 = j.G();
        boolean var29 = var28.m0(var25);
        return var29;
        j var31 = j.G();
        boolean var32 = var31.t0();
        return var32;
        if (var28 == null || var28 == 0) {
            // jump to target [offset 7]
        }
        boolean var37 = h.O();
        return var37;
        return 1;
    }

    public static boolean n0(i p0) {
        boolean var1 = i.v0(p0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var6 = i.s0(p0);
        if (var6 != null && var6 != 0) {
            // jump to target [offset 13]
        }
        if (p0 == i.t1) {
            // jump to target [offset 9]
        }
        if (p0 != i.A0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public static boolean o0(i p0) {
        if (p0 == i.x0) {
            // jump to target [offset 13]
        }
        if (p0 == i.l1) {
            // jump to target [offset 9]
        }
        if (p0 != i.F0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    public static String p() {
        File var1 = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
        String var2 = var1.getAbsolutePath();
        return var2;
        b var4 = c.h();
        b var5 = var4.f();
        b var6 = var5.b("DOWNLOAD PATH ERROR");
        b var7 = var6.l(var2);
        var7.h();
        String var9 = h.z();
        String var10 = h1.R(var9, "Download");
        return var10;
    }

    public static boolean p0(i p0) {
        if (p0 != i.w0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public static String q() {
        boolean var1 = m.y();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 16]
        }
        new File("/storage/emulated/999");
        boolean var6 = new File("/storage/emulated/999").exists();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 3]
        }
        return "/storage/emulated/999";
        new File("/storage/emulated/95");
        boolean var12 = new File("/storage/emulated/95").exists();
        if (var12 == null || var12 == 0) {
            // jump to target [offset 3]
        }
        return "/storage/emulated/95";
        new File("/storage/emulated/96");
        boolean var18 = new File("/storage/emulated/96").exists();
        if (var18 == null || var18 == 0) {
            // jump to target [offset 3]
        }
        return "/storage/emulated/96";
        return 0;
    }

    public static boolean q0(i p0) {
        boolean var1 = i.P(p0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 15]
        }
        if (p0 == i.S0) {
            // jump to target [offset 11]
        }
        boolean var8 = i.f(p0);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    public static boolean r0(i p0) {
        if (p0 == i.C0) {
            // jump to target [offset 13]
        }
        if (p0 == i.D0) {
            // jump to target [offset 9]
        }
        if (p0 != i.k1) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    public static boolean s0(i p0) {
        if (p0 == i.C0) {
            // jump to target [offset 17]
        }
        if (p0 == i.D0) {
            // jump to target [offset 13]
        }
        if (p0 == i.k1) {
            // jump to target [offset 9]
        }
        if (p0 != i.j1) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    public static List t() {
        return i.O1;
    }

    public static boolean t0(i p0) {
        if (p0 == i.D0) {
            // jump to target [offset 9]
        }
        if (p0 != i.k1) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    public static List u() {
        return i.Q1;
    }

    public static boolean u0(i p0) {
        boolean var1 = i.s0(p0);
        return var1;
    }

    public static i v(String p0) {
        i[] var1 = i.values();
        if (0 >= r2) {
            // jump to target [offset 21]
        }
        String var5 = var1[idx].A();
        boolean var6 = var5.equals(p0);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 4]
        }
        return var1[idx];
        return 0;
        throw 0;
    }

    public static boolean v0(i p0) {
        boolean var1 = i.d0(p0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 39]
        }
        boolean var5 = i.Z(p0);
        if (var5 != null && var5 != 0) {
            // jump to target [offset 33]
        }
        if (p0 == i.N0) {
            // jump to target [offset 29]
        }
        if (p0 == i.r1) {
            // jump to target [offset 25]
        }
        if (p0 == i.s1) {
            // jump to target [offset 21]
        }
        if (p0 == i.v1) {
            // jump to target [offset 17]
        }
        if (p0 == i.u1) {
            // jump to target [offset 13]
        }
        if (p0 == i.w1) {
            // jump to target [offset 9]
        }
        if (p0 != i.t1) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    public static i valueOf(String p0) {
        Enum var1 = Enum.valueOf(i.class, p0);
        return var1;
    }

    public static i[] values() {
        Object var1 = i.R1.clone();
        return var1;
    }

    public static i w(String p0) {
        if (i.E1 != null && i.E1 != 0) {
            // jump to target [offset 67]
        }
        new HashMap();
        i.E1 = new HashMap();
        i[] var6 = i.values();
        if (0 >= r2) {
            // jump to target [offset 34]
        }
        String var10 = var6[idx].C();
        if (var10 == null || var10 == 0) {
            // jump to target [offset 23]
        }
        String var14 = var6[idx].C();
        Object var15 = i.E1.put(var14, var6[idx]);
        String var16 = var6[idx].o();
        Object var17 = i.E1.put(var16, var6[idx]);
        Object var18 = i.E1.put("local", i.B0);
        String var19 = i.B0.o();
        Object var20 = i.E1.put(var19, i.B0);
        Object var21 = i.E1.get(p0);
        return var21;
        throw var21;
    }

    public static boolean w0(i p0) {
        boolean var1 = i.A0(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 8]
        }
        if (p0 == i.X0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public static int x(i p0, int p1) {
        if (p0 != i.f1) {
            // jump to target [offset 4]
        }
        return 0;
        return p1;
    }

    public static boolean x0(i p0) {
        boolean var1 = i.k0(p0);
        return var1;
    }

    public static String y(Context p0, o0 p1) {
        i var1 = p1.d();
        j0 var2 = j0.e(p0, var1);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 15]
        }
        int var6 = p1.b();
        s var7 = var2.i(var6);
        String var8 = var7.c();
        return var8;
        return 0;
    }

    public static boolean y0(i p0) {
        if (p0 == i.P0) {
            // jump to target [offset 9]
        }
        if (p0 != i.Q0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    public static String z(Context p0, o0 p1) {
        i var1 = p1.d();
        k1 var2 = j0.g(p0, var1);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 15]
        }
        int var6 = p1.b();
        s var7 = var2.i(var6);
        String var8 = var7.g();
        return var8;
        String var10 = p1.f(var8);
        return var10;
    }

    public static boolean z0(i p0, j p1) {
        boolean var1 = p0.G();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 17]
        }
        boolean var5 = h1.F(p1);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 9]
        }
        boolean var9 = i.Z(p0);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    public String A() {
        return this.q;
    }

    public i B() {
        return this.Z;
    }

    public String C() {
        return this.Y;
    }

    public String E(Context p0) {
        int var1 = this.F();
        String var2 = p0.getString(var1);
        return var2;
    }

    public boolean H() {
        return this.o0;
    }

    public boolean O() {
        if (this == i.V0) {
            // jump to target [offset 17]
        }
        boolean var4 = i.v0(this);
        if (var4 != null && var4 != 0) {
            // jump to target [offset 11]
        }
        boolean var8 = i.V(this);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    public boolean l0() {
        if (this != i.w0) {
            // jump to target [offset 11]
        }
        j var4 = j.G();
        boolean var5 = var4.p0();
        return var5;
        if (this != i.x0) {
            // jump to target [offset 11]
        }
        j var10 = j.G();
        boolean var11 = var10.w0();
        return var11;
        return 0;
    }

    public String m() {
        return this.X;
    }

    public String n() {
        return this.q0;
    }

    public String o() {
        new StringBuilder("dir_");
        StringBuilder var2 = new StringBuilder("dir_").append(this.Y);
        String var3 = new StringBuilder("dir_").toString();
        return var3;
    }

    public Class r() {
        return this.s0;
    }

    public Class s() {
        if (i.t0 != this) {
            // jump to target [offset 5]
        }
        return r.class;
        return this.r0;
    }

    public String toString() {
        return this.q;
    }
}
