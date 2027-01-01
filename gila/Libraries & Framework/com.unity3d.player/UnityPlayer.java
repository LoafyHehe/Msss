// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.UnityPlayer (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

import android.app.Activity;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Handler;
import android.telephony.TelephonyManager;
import android.view.InputEvent;
import android.view.OrientationEventListener;
import android.view.SurfaceView;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import com.unity3d.player.a.K;
import com.unity3d.player.a.P;
import com.unity3d.player.a.S;
import com.unity3d.player.a.o;
import com.unity3d.player.a.v;
import com.unity3d.player.a.x;
import java.util.HashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.fmod.FmodAndroidAudioManager;

public abstract class UnityPlayer implements IUnityPlayerLifecycleEvents {

    private static final String ARCORE_ENABLE_METADATA_NAME = "unity.arcore-enable";
    private static final String AUTO_REPORT_FULLY_DRAWN_ENABLE_METADATA_NAME = "unity.auto-report-fully-drawn";
    private static final String AUTO_SET_GAME_STATE_ENABLE_METADATA_NAME = "unity.auto-set-game-state";
    private static final String RUN_WITHOUT_FOCUS = "unity.run-without-focus";
    private static final String SPLASH_ENABLE_METADATA_NAME = "unity.splash-enable";
    private static final String SPLASH_MODE_METADATA_NAME = "unity.splash-mode";
    public static Activity currentActivity;
    public static Context currentContext;
    Activity mActivity;
    Context mContext;
    private o mContextType;
    Handler mHandler;
    private int mInitialScreenOrientation;
    private boolean mIsFullscreen;
    int mNaturalOrientation;
    private OrientationEventListener mOrientationListener;
    boolean mQuitting;
    S mState;
    private i1 mVideoPlayerProxy;
    private GoogleARCoreApi m_ARCoreApi;
    private UnityAccessibilityDelegate m_AccessibilityDelegate;
    boolean m_AddPhoneCallListener;
    private AudioDeviceObserver m_AudioDeviceObserver;
    private AudioVolumeHandler m_AudioVolumeHandler;
    private Camera2Wrapper m_Camera2Wrapper;
    private ClipboardManager m_ClipboardManager;
    private P m_Cursor;
    private boolean m_DeferredPauseForRunWithoutFocus;
    private u0 m_FakeListener;
    private FmodAndroidAudioManager m_FmodAndroidAudioManager;
    private FrameLayout m_FrameLayout;
    private HFPStatus m_HFPStatus;
    private final ConcurrentLinkedQueue m_MainThreadJobs;
    private v m_NetworkConnectivity;
    private x m_OnBackPressedDispatcher;
    private OrientationLockListener m_OrientationLockListener;
    private HashMap m_PermissionRequests;
    UnityPlayer$a m_PhoneCallListener;
    boolean m_RunWithoutFocus;
    private K m_SplashScreen;
    TelephonyManager m_TelephonyManager;
    private Thread m_UIThread;
    protected IUnityPlayerLifecycleEvents m_UnityPlayerLifecycleEvents;
    Window m_Window;
    private l1 m_WindowSupport;
    private Configuration prevConfig;

    static int -$$Nest$fgetmInitialScreenOrientation(UnityPlayer p0) {
        return p0.mInitialScreenOrientation;
    }

    static K -$$Nest$fgetm_SplashScreen(UnityPlayer p0) {
        return p0.m_SplashScreen;
    }

    static l1 -$$Nest$fgetm_WindowSupport(UnityPlayer p0) {
        return p0.m_WindowSupport;
    }

    static void -$$Nest$fputmVideoPlayerProxy(UnityPlayer p0, i1 p1) {
        p0.mVideoPlayerProxy = p1;
        return;
    }

    static void -$$Nest$fputm_SplashScreen(UnityPlayer p0, K p1) {
        p0.m_SplashScreen = p1;
        return;
    }

    static void -$$Nest$minvokeOnMainThread(UnityPlayer p0, UnityPlayer$b p1) {
        p0.invokeOnMainThread(p1);
        return;
    }

    static boolean -$$Nest$mnativeIsAutorotationOn(UnityPlayer p0) {
        boolean var1 = p0.nativeIsAutorotationOn();
        return var1;
    }

    static void -$$Nest$mnativeOnApplyWindowInsets(UnityPlayer p0, WindowInsets p1) {
        p0.nativeOnApplyWindowInsets(p1);
        return;
    }

    static boolean -$$Nest$mshouldRunWithoutFocus(UnityPlayer p0) {
        boolean var1 = p0.shouldRunWithoutFocus();
        return var1;
    }

    static void -$$Nest$smnativeSetLaunchURL(String p0) {
        UnityPlayer.nativeSetLaunchURL(p0);
        return;
    }

    static {
        Q var1 = new Q();
        Thread$UncaughtExceptionHandler var2 = Thread.getDefaultUncaughtExceptionHandler();
        if (var2 == var1) {
            return;
        }
        var1.a = var2;
        var1.b = "Unknown";
        Thread.setDefaultUncaughtExceptionHandler(var1);
        return;
        throw var3;
    }

    protected UnityPlayer(Context p0, o p1, IUnityPlayerLifecycleEvents p2) {
        super();
        Handler var1 = new Handler();
        this.mHandler = var1;
        this.mInitialScreenOrientation = -1;
        this.mIsFullscreen = true;
        S var2 = new S();
        this.mState = var2;
        this.mOrientationListener = null;
        this.mNaturalOrientation = -1;
        this.m_AddPhoneCallListener = false;
        UnityPlayer$a var3 = new UnityPlayer$a(this);
        this.m_PhoneCallListener = var3;
        this.m_ARCoreApi = null;
        u0 var4 = new u0();
        this.m_FakeListener = var4;
        this.m_Camera2Wrapper = null;
        this.m_HFPStatus = null;
        this.m_AudioVolumeHandler = null;
        this.m_OrientationLockListener = null;
        this.m_FmodAndroidAudioManager = null;
        this.m_AudioDeviceObserver = null;
        this.m_NetworkConnectivity = null;
        this.m_OnBackPressedDispatcher = null;
        this.m_Cursor = null;
        this.m_UnityPlayerLifecycleEvents = null;
        this.m_AccessibilityDelegate = null;
        this.m_DeferredPauseForRunWithoutFocus = false;
        ConcurrentLinkedQueue var5 = new ConcurrentLinkedQueue();
        this.m_MainThreadJobs = var5;
        Thread var6 = Thread.currentThread();
        this.m_UIThread = var6;
        this.mContext = p0;
        this.mContextType = p1;
        boolean var7 = this.getMetaDataValue("unity.run-without-focus");
        this.m_RunWithoutFocus = var7;
        if (p2 == null) {
        }
        this.m_UnityPlayerLifecycleEvents = this;
        String var8 = UnityPlayer.getUnityNativeLibraryPath(p0);
        Thread$UncaughtExceptionHandler var9 = Thread.getDefaultUncaughtExceptionHandler();
        if ((var9 instanceof Q)) {
            int var10 = var8.indexOf(47, (-1 + 1));
            if (var10 == -1) {
                if (-1 >= 0) {
                    String var11 = var8.substring((-1 + 1));
                }
                var9.b = var11;
            } else {
                continue;
            }
        }
        UnityPlayer.currentContext = p0;
        if ((p0 instanceof Activity)) {
            this.mActivity = p0;
            if (p0 != null) {
                Window var12 = p0.getWindow();
                this.m_Window = var12;
            }
            UnityPlayer.currentActivity = this.mActivity;
            int var13 = this.mActivity.getRequestedOrientation();
            this.mInitialScreenOrientation = var13;
        }
        return;
    }

    private String GetGlViewContentDescription(Context p0) {
        Resources var1 = p0.getResources();
        Resources var2 = p0.getResources();
        String var3 = p0.getPackageName();
        int var4 = var2.getIdentifier("game_view_content_description", "string", var3);
        String var5 = var1.getString(var4);
        return var5;
    }

    public static void UnitySendMessage(String p0, String p1, String p2) {
        if (!S.e) {
            StringBuilder var1 = new StringBuilder("Native libraries not loaded - dropping message for ");
            var1.append(p0);
            var1.append(".");
            var1.append(p1);
            String var2 = var1.toString();
            t.Log(5, var2);
            return;
        }
        if (p2 != null) {
            byte[] var3 = p2.getBytes("UTF-8");
        }
        UnityPlayer.nativeUnitySendMessage(p0, p1, var3);
        return;
    }

    private void developmentPlayerInitialize() {
        return;
    }

    private boolean getARCoreEnabled() {
        ApplicationInfo var1 = this.getApplicationInfo();
        boolean var2 = var1.metaData.getBoolean("unity.arcore-enable");
        return var2;
        return false;
    }

    private ActivityInfo getActivityInfo() {
        PackageManager var1 = this.mActivity.getPackageManager();
        ComponentName var2 = this.mActivity.getComponentName();
        ActivityInfo var3 = var1.getActivityInfo(var2, 128);
        return var3;
    }

    private int getNaturalOrientation(int p0) {
        Object var1 = this.mContext.getSystemService("window");
        Display var2 = var1.getDefaultDisplay();
        int var3 = var2.getRotation();
        if (var3 != 0) {
            if (var3 != 2) { break; }
        }
        if (p0 != 2) {
            if (var3 != 1) {
                if (var3 != 3) { break; }
            }
            if (p0 != 1) {
                return 1;
            }
        }
        return 0;
    }

    private String getProcessName() {
        int var1 = Process.myPid();
        Object var2 = this.mContext.getSystemService("activity");
        List var3 = var2.getRunningAppProcesses();
        if (var3 == null) {
            return null;
        }
        Iterator var4 = var3.iterator();
        boolean var5 = var4.hasNext();
        if (var5) {
            Object var6 = var4.next();
            if (var6.pid != var1) { continue; }
            return var6.processName;
        }
        return null;
    }

    private float getScreenBrightness() {
        if (this.m_Window == null) {
            return 1065353216;
        }
        WindowManager$LayoutParams var1 = this.m_Window.getAttributes();
        if (Float.compare(var1.screenBrightness, 0) < 0) {
            Context var2 = this.getContext();
            ContentResolver var3 = var2.getContentResolver();
            int var4 = Settings$System.getInt(var3, "screen_brightness", 255);
            if (PlatformSupport.PIE_SUPPORT) {
                double var5 = Math.log(((double) var4));
                double var6 = Math.min(4607182418800017408L, (((var5 * 4626269518445743702L) - 4621487540066406367L) / 4636737291354636288L));
                double var7 = Math.max(0L, var6);
                return ((float) var7);
            }
            return (((float) var4) / 1132396544);
        }
        return var1.screenBrightness;
    }

    private int getSystemBarsBehavior() {
        if (this.m_WindowSupport == null) {
            return -1;
        }
        int var1 = this.m_WindowSupport.b();
        return var1;
    }

    private static String getUnityNativeLibraryPath(Context p0) {
        ApplicationInfo var1 = p0.getApplicationInfo();
        return var1.nativeLibraryDir;
    }

    private void hideInsets(int p0) {
        if (p0 != 0) {
            if (this.m_WindowSupport != null) {
                g0 var1 = new g0(this, p0);
                this.runOnUiThread(var1);
            }
        }
        return;
    }

    private final void initJni(Context p0, int p1, String p2) /* native */;

    private void invokeOnMainThread(UnityPlayer$b p0) {
        boolean var1 = this.isFinishing();
        if (var1) {
            return;
        }
        this.invokeOnMainThread(p0);
        return;
    }

    private boolean isWindowTranslucent() {
        if (this.mActivity == null) {
            return false;
        }
        Resources$Theme var1 = this.mActivity.getTheme();
        TypedArray var2 = var1.obtainStyledAttributes(var1);
        boolean var3 = var2.getBoolean(0, false);
        var2.recycle();
        return var3;
    }

    private static String loadNative(String p0) {
        StringBuilder var1 = new StringBuilder();
        var1.append(p0);
        var1.append("/libmain.so");
        String var2 = var1.toString();
        System.load(var2);
        System.loadLibrary("main");
        boolean var4 = NativeLoader.load(p0);
        if (var4) {
            S.e = true;
            return "";
        }
        t.Log(6, "NativeLoader.load failure, Unity libraries were not loaded.");
        return "NativeLoader.load failure, Unity libraries were not loaded.";
        String var5 = var3.toString();
        String var6 = UnityPlayer.logLoadLibMainError(var2, var5);
        return var6;
        String var8 = var7.toString();
        String var9 = UnityPlayer.logLoadLibMainError(var2, var8);
        return var9;
    }

    private static String logLoadLibMainError(String p0, String p1) {
        StringBuilder var1 = new StringBuilder("Failed to load 'libmain.so'\n\n");
        var1.append(p1);
        String var2 = var1.toString();
        t.Log(6, var2);
        return var2;
    }

    private final void nativeApplicationUnload() /* native */;

    private final void nativeHidePreservedContent() /* native */;

    private final boolean nativeInjectEvent(InputEvent p0, int p1) /* native */;

    private final boolean nativeIsAutorotationOn() /* native */;

    private final void nativeOnApplyWindowInsets(WindowInsets p0) /* native */;

    private static void nativeSetLaunchURL(String p0) /* native */;

    private static void nativeUnitySendMessage(String p0, String p1, byte[] p2) /* native */;

    private final void nativeViewPaddingChanged(int p0, int p1, int p2, int p3, int p4) /* native */;

    private void pauseJavaAndCallUnloadCallback() {
        d0 var1 = new d0(this);
        this.runOnUiThread(var1);
        return;
    }

    static void permissionResponseToNative(long p0, boolean p1) /* native */;

    private static void preloadJavaPlugins() {
        Class var1 = Class.forName("com.unity3d.JavaPluginPreloader");
        return;
        StringBuilder var3 = new StringBuilder("Java class preloading failed: ");
        String var4 = var2.getMessage();
        var3.append(var4);
        String var5 = var3.toString();
        t.Log(6, var5);
        return;
    }

    private void releasePointerCapture() {
        Class var1 = this.m_Cursor.getClass();
        if (!PlatformSupport.OREO_SUPPORT) {
            return;
        }
        O var2 = new O(this.m_Cursor);
        this.m_Cursor.a.runOnUiThread(var2);
        return;
    }

    private void requestPointerCapture() {
        Class var1 = this.m_Cursor.getClass();
        if (!PlatformSupport.OREO_SUPPORT) {
            return;
        }
        N var2 = new N(this.m_Cursor);
        this.m_Cursor.a.runOnUiThread(var2);
        return;
    }

    private void requestUserAuthorization(String p0, long p1) {
        if (p0 != null) {
            boolean var1 = p0.isEmpty();
            if (!var1) {
                if (this.mActivity != null) {
                    if (Long.compare(p1, 0L) != 0) {
                        w0 var2 = new w0(p1, this);
                    }
                    new String[1][0] = p0;
                    UnityPermissions.requestUserPermissions(this.mActivity, new String[1], null);
                }
            }
        }
        return;
    }

    private void restoreInsetsIfNeeded() {
        if (this.m_WindowSupport != null) {
            if (!(PlatformSupport.RED_VELVET_CAKE_SUPPORT)) {
                h0 var1 = new h0(this);
                this.runOnUiThread(var1);
            }
        }
        return;
    }

    private boolean runningOnUIThread() {
        Thread var1 = Thread.currentThread();
        if (var1 == this.m_UIThread) {
            return true;
        }
        return false;
    }

    private void setBackButtonLeavesApp(boolean p0) {
        if (this.m_OnBackPressedDispatcher != null) {
            if (!p0) {
                this.m_OnBackPressedDispatcher.registerOnBackPressedCallback();
                return;
            }
            this.m_OnBackPressedDispatcher.unregisterOnBackPressedCallback();
        }
        return;
    }

    private void setScreenBrightness(float p0) {
        float var1 = Math.max(1025758986, p0);
        if (this.m_Window != null) {
            float var2 = this.getScreenBrightness();
            if (Float.compare(var2, var1) != 0) {
                c0 var3 = new c0(this, var1);
                this.runOnUiThread(var3);
            }
        }
        return;
    }

    private void setSystemBarsBehavior(int p0) {
        if (this.m_WindowSupport == null) {
            return;
        }
        i0 var1 = new i0(this, p0);
        this.runOnUiThread(var1);
        return;
    }

    private boolean shouldRunWithoutFocus() {
        boolean var1 = MultiWindowSupport.isInMultiWindowMode(this.mActivity);
        if (!var1) {
            if (!(this.m_RunWithoutFocus)) {
                return false;
            }
        }
        return true;
    }

    private void showInsets(int p0) {
        if (p0 != 0) {
            if (this.m_WindowSupport != null) {
                f0 var1 = new f0(this, p0);
                this.runOnUiThread(var1);
            }
        }
        return;
    }

    private void startActivityIndicator(int p0) {
        j0 var1 = new j0(this, p0);
        this.postOnUiThread(var1);
        return;
    }

    private void stopActivityIndicator() {
        k0 var1 = new k0();
        this.postOnUiThread(var1);
        return;
    }

    private boolean supportsWindowInsetController() {
        return PlatformSupport.RED_VELVET_CAKE_SUPPORT;
    }

    private void swapViews(View p0, View p1) {
        if (!this.mState.c) {
            this.setupUnityToBePaused();
        }
        FrameLayout var1 = this.getFrameLayout();
        if (var1 != null) {
            if (p0 != null) {
                ViewParent var2 = p0.getParent();
                if (var2 != var1) {
                    if ((var2 instanceof ViewGroup)) {
                        var2.removeView(p0);
                    }
                    var1.addView(p0);
                    var1.bringChildToFront(p0);
                    p0.setVisibility(0);
                }
            }
            if (p1 != null) {
                ViewParent var3 = p1.getParent();
                if (var3 == var1) {
                    p1.setVisibility(8);
                    var1.removeView(p1);
                }
            }
        }
        if (false) {
            this.setupUnityToBeResumed();
        }
        return;
    }

    private static void unloadNative() {
        if (!S.e) {
            return;
        }
        boolean var1 = NativeLoader.unload();
        if (var1) {
            S.e = false;
            return;
        }
        UnsatisfiedLinkError var2 = new UnsatisfiedLinkError("Unable to unload libraries from libmain.so");
        throw var2;
    }

    public void addPermissionRequest(PermissionRequest p0) {
        if (this.m_PermissionRequests == null) {
            HashMap var1 = new HashMap();
            this.m_PermissionRequests = var1;
        }
        Integer var2 = Integer.valueOf(1);
        boolean var3 = this.m_PermissionRequests.containsKey(var2);
        if (!var3) {
            Object var4 = this.m_PermissionRequests.put(var2, p0);
            int var5 = this.m_PermissionRequests.size();
            if (var5 == 1) {
                String[] var6 = p0.getPermissionNames();
                this.requestPermissionsFromActivity(var6, 1);
                return;
            }
            return;
        }
        continue;
        throw var7;
    }

    protected void addPhoneCallListener() {
        this.m_AddPhoneCallListener = true;
        this.m_TelephonyManager.listen(this.m_PhoneCallListener, 32);
        return;
    }

    public boolean addViewToPlayer(View p0, boolean p1) {
        FrameLayout var1 = this.getFrameLayout();
        if (var1 == null) {
            return false;
        }
        View var2 = this.getView();
        if (!(p1)) {
        }
        this.swapViews(p0, null);
        ViewParent var3 = p0.getParent();
        if (var3 != var1) {
        }
        if (p1) {
            ViewParent var4 = var2.getParent();
            if (var4 != null) {
            }
        }
        ViewParent var5 = var2.getParent();
        if (var5 != var1) {
        }
        if (false) {
            if (true) {
                if (true) { break; }
            }
        }
        if (false) {
            if (true) {
                t.Log(6, "addViewToPlayer: Failure adding view to hierarchy");
            }
            if (true) {
                if (true) {
                    t.Log(6, "addViewToPlayer: Failure removing old view from hierarchy");
                }
            }
        }
        return true;
    }

    protected void applySurfaceViewSettings(SurfaceView p0) {
        boolean var1 = this.isWindowTranslucent();
        if (var1) {
            SurfaceHolder var2 = p0.getHolder();
            var2.setFormat(-3);
            p0.setZOrderOnTop(true);
            return;
        }
        SurfaceHolder var3 = p0.getHolder();
        var3.setFormat(-1);
        return;
    }

    protected boolean canPauseUnity() {
        if (!this.mState.b) {
            if (this.mState.c) {
                return false;
            }
        }
        return true;
    }

    protected boolean canResumeUnity() {
        if (this.mActivity != null) {
            boolean var1 = this.shouldRunWithoutFocus();
        }
        if (S.e) {
            if (!(false)) {
                if (!this.mState.a) { break; }
            }
            if (this.mState.c) { break; }
            if (this.mState.b) { break; }
            return true;
        }
        Class var2 = this.mState.getClass();
        return false;
    }

    abstract void cleanupResourcesForDestroy();

    public void configurationChanged(Configuration p0) {
        int var1 = this.prevConfig.diff(p0);
        if ((var1 & 256) == 0) {
            if ((var1 & 1024) == 0) {
                if ((var1 & 2048) == 0) {
                    if ((var1 & 128) == 0) { break; }
                }
            }
        }
        this.nativeHidePreservedContent();
        Configuration var2 = new Configuration(p0);
        this.prevConfig = var2;
        if (this.mVideoPlayerProxy != null) {
            this.mVideoPlayerProxy.e.lock();
            if (this.mVideoPlayerProxy.f != null) {
                this.mVideoPlayerProxy.f.updateVideoLayout();
            }
            this.mVideoPlayerProxy.e.unlock();
        }
        if (this.m_AccessibilityDelegate != null) {
            this.m_AccessibilityDelegate.a(p0);
        }
        return;
    }

    public void destroy() {
        if (this.m_Camera2Wrapper != null) {
            this.m_Camera2Wrapper.closeCamera2();
            this.m_Camera2Wrapper = null;
        }
        if (this.m_HFPStatus != null) {
            this.m_HFPStatus.b();
            this.m_HFPStatus = null;
        }
        if (this.m_FmodAndroidAudioManager != null) {
            this.m_FmodAndroidAudioManager.setActivity(null);
        }
        if (this.m_AudioDeviceObserver != null) {
            this.m_AudioDeviceObserver.b();
        }
        if (this.m_NetworkConnectivity != null) {
            this.m_NetworkConnectivity.a();
            this.m_NetworkConnectivity = null;
        }
        if (this.m_OnBackPressedDispatcher != null) {
            this.m_OnBackPressedDispatcher.unregisterOnBackPressedCallback();
            this.m_OnBackPressedDispatcher = null;
        }
        this.mQuitting = true;
        if (!this.mState.c) {
            this.setupUnityToBePaused();
        }
        this.cleanupResourcesForDestroy();
        UnityPlayer.unloadNative();
        return;
    }

    protected void disableLogger() {
        t.a = true;
        return;
    }

    void disableStaticSplashScreen() {
        FrameLayout var1 = this.getFrameLayout();
        if (var1 == null) {
            return;
        }
        n0 var2 = new n0(this);
        this.runOnUiThread(var2);
        return;
    }

    void dispatchFrameLayoutPadding() {
        View var1 = this.getViewForPadding();
        if (S.e) {
            if (var1 != null) {
                int var2 = var1.getPaddingLeft();
                int var3 = var1.getPaddingTop();
                int var4 = var1.getPaddingRight();
                int var5 = var1.getPaddingBottom();
                this.nativeViewPaddingChanged(0, var2, var3, var4, var5);
            }
        }
        return;
    }

    protected void dispatchOnApplyWindowInsets(WindowInsets p0) {
        o var1 = this.getContextType();
        if (var1 == o.b) {
            if (S.e) { break; }
        }
        return;
        e0 var2 = new e0(this, p0);
        this.invokeOnMainThread(var2);
        return;
    }

    protected void executeMainThreadJobs() {
        Object var1 = this.m_MainThreadJobs.poll();
        if (var1 != null) {
            var1.run();
            continue;
        }
        return;
    }

    void finish() {
        if (this.mActivity != null) {
            boolean var1 = this.mActivity.isFinishing();
            if (!var1) {
                this.mActivity.finish();
            }
        }
        return;
    }

    Activity getActivity() {
        return this.mActivity;
    }

    ApplicationInfo getApplicationInfo() {
        PackageManager var1 = this.mContext.getPackageManager();
        String var2 = this.mContext.getPackageName();
        ApplicationInfo var3 = var1.getApplicationInfo(var2, 128);
        return var3;
    }

    boolean getAutoReportFullyDrawnEnabled() {
        ApplicationInfo var1 = this.getApplicationInfo();
        boolean var2 = var1.metaData.getBoolean("unity.auto-report-fully-drawn");
        return var2;
        return false;
    }

    boolean getAutoSetGameStateEnabled() {
        ApplicationInfo var1 = this.getApplicationInfo();
        boolean var2 = var1.metaData.getBoolean("unity.auto-set-game-state");
        return var2;
        return false;
    }

    protected String getClipboardText() {
        ClipData var1 = this.m_ClipboardManager.getPrimaryClip();
        if (var1 != null) {
            ClipData$Item var2 = var1.getItemAt(0);
            CharSequence var3 = var2.coerceToText(this.mContext);
            String var4 = var3.toString();
            return var4;
        }
        return "";
    }

    public Context getContext() {
        return this.mContext;
    }

    o getContextType() {
        return this.mContextType;
    }

    public FrameLayout getFrameLayout() {
        return this.m_FrameLayout;
    }

    protected String getKeyboardLayout() {
        Object var1 = this.mContext.getSystemService("input_method");
        InputMethodSubtype var2 = var1.getCurrentInputMethodSubtype();
        if (var2 == null) {
            return null;
        }
        String var3 = s.a(var2);
        if (var3 != null) {
            boolean var4 = var3.equals("");
            if (!var4) {
                return var3;
            }
        }
        String var5 = var2.getMode();
        String var6 = var2.getExtraValue();
        StringBuilder var7 = new StringBuilder();
        var7.append(var5);
        var7.append(" ");
        var7.append(var6);
        String var8 = var7.toString();
        return var8;
    }

    protected String getLaunchURL() {
        if (this.mActivity == null) {
            return null;
        }
        Intent var1 = this.mActivity.getIntent();
        Uri var2 = var1.getData();
        if (var2 != null) {
            String var3 = var2.toString();
            return var3;
        }
        return null;
    }

    boolean getMetaDataValue(String p0) {
        ApplicationInfo var1 = this.getApplicationInfo();
        boolean var2 = var1.metaData.getBoolean(p0);
        return var2;
        return false;
    }

    protected int getNetworkConnectivity() {
        if (this.m_NetworkConnectivity != null) {
            return this.m_NetworkConnectivity.b;
        }
        v var1 = new v(this.mContext);
        this.m_NetworkConnectivity = var1;
        return var1.b;
    }

    public String getNetworkProxySettings(String p0) {
        boolean var1 = p0.startsWith("http:");
        if (!(var1)) {
            boolean var2 = p0.startsWith("https:");
            if (!var2) { break; }
        }
        Properties var3 = System.getProperties();
        String var4 = var3.getProperty("https.proxyHost");
        if (var4 != null) {
            boolean var5 = "".equals(var4);
            if (!(var5)) {
                StringBuilder var6 = new StringBuilder(var4);
                Properties var7 = System.getProperties();
                String var8 = var7.getProperty("https.proxyPort");
                if (var8 != null) {
                    boolean var9 = "".equals(var8);
                    if (!var9) {
                        var6.append(":");
                        var6.append(var8);
                    }
                }
                Properties var10 = System.getProperties();
                String var11 = var10.getProperty("http.nonProxyHosts");
                if (var11 != null) {
                    boolean var12 = "".equals(var11);
                    if (!var12) {
                        var6.append(10);
                        var6.append(var11);
                    }
                }
                String var13 = var6.toString();
                return var13;
            }
        }
        return null;
    }

    boolean getSplashEnabled() {
        ApplicationInfo var1 = this.getApplicationInfo();
        boolean var2 = var1.metaData.getBoolean("unity.splash-enable");
        return var2;
        return false;
    }

    protected int getSplashMode() {
        ApplicationInfo var1 = this.getApplicationInfo();
        int var2 = var1.metaData.getInt("unity.splash-mode");
        return var2;
        return 0;
    }

    String getState() {
        StringBuilder var1 = new StringBuilder();
        StringBuilder var2 = new StringBuilder();
        String var3 = this.mState.toString();
        var2.append(var3);
        var2.append("\n");
        String var4 = var2.toString();
        var1.append(var4);
        String var5 = String.format("m_AudioVolumeHandler = %b", var1);
        String var6 = var5.concat("\n");
        var1.append(var6);
        String var7 = String.format("m_OrientationLockListener = %b", var1);
        String var8 = var7.concat("\n");
        var1.append(var8);
        String var9 = var1.toString();
        return var9;
    }

    public abstract SurfaceView getSurfaceView();

    protected int getUaaLLaunchProcessType() {
        String var1 = this.getProcessName();
        if (var1 != null) {
            String var2 = this.mContext.getPackageName();
            boolean var3 = var1.equals(var2);
            if (!var3) {
                return 1;
            }
        }
        return 0;
    }

    public abstract View getView();

    abstract View getViewForPadding();

    Window getWindow() {
        return this.m_Window;
    }

    l1 getWindowSupport() {
        return this.m_WindowSupport;
    }

    void handleDeferredPauseOnSurfaceDestroyed() {
        if (!this.m_DeferredPauseForRunWithoutFocus) {
            return;
        }
        this.setupUnityToBePaused();
        return;
    }

    abstract boolean handleFocus(boolean p0);

    abstract void hidePreservedContent();

    protected void initialize(FrameLayout p0) {
        this.initialize(p0, "");
        return;
    }

    protected void initialize(FrameLayout p0, String p1) {
        this.m_FrameLayout = p0;
        l1 var1 = l1.a(this);
        this.m_WindowSupport = var1;
        Resources var2 = this.mContext.getResources();
        Configuration var3 = var2.getConfiguration();
        this.prevConfig = var3;
        int var4 = this.getNaturalOrientation(var3.orientation);
        this.mNaturalOrientation = var4;
        if (this.mActivity != null) {
            boolean var5 = this.getSplashEnabled();
            if (var5) {
                int[] var6 = k.b(3);
                int var7 = this.getSplashMode();
                K var8 = new K(this.mContext, var6[var7]);
                this.m_SplashScreen = var8;
                this.m_FrameLayout.addView(var8);
                this.m_FrameLayout.bringChildToFront(this.m_SplashScreen);
            }
        }
        UnityFoldingFeaturesWrapper var9 = UnityFoldingFeaturesWrapper.init(this);
        UnityPlayer.preloadJavaPlugins();
        String var10 = UnityPlayer.getUnityNativeLibraryPath(this.mContext);
        String var11 = UnityPlayer.loadNative(var10);
        if (!S.e) {
            t.Log(6, "Your hardware does not support this application.");
            AlertDialog$Builder var12 = new AlertDialog$Builder(this.mContext);
            AlertDialog$Builder var13 = var12.setTitle("Failure to initialize!");
            l0 var14 = new l0(this);
            AlertDialog$Builder var15 = var13.setPositiveButton("OK", var14);
            StringBuilder var16 = new StringBuilder("Your hardware does not support this application.\n\n");
            var16.append(var11);
            var16.append("\n\n Press OK to quit.");
            String var17 = var16.toString();
            AlertDialog$Builder var18 = var15.setMessage(var17);
            AlertDialog var19 = var18.create();
            var19.setCancelable(false);
            var19.show();
            return;
        }
        this.initJni(this.mContext, this.mContextType.a, p1);
        this.mState.d = true;
        this.mQuitting = false;
        this.developmentPlayerInitialize();
        Object var20 = this.mContext.getSystemService("phone");
        this.m_TelephonyManager = var20;
        Object var21 = this.mContext.getSystemService("clipboard");
        this.m_ClipboardManager = var21;
        Camera2Wrapper var22 = new Camera2Wrapper(this.mContext);
        this.m_Camera2Wrapper = var22;
        HFPStatus var23 = new HFPStatus(this.mContext);
        this.m_HFPStatus = var23;
        P var24 = new P(this);
        this.m_Cursor = var24;
        FmodAndroidAudioManager var25 = FmodAndroidAudioManager.getInstance();
        this.m_FmodAndroidAudioManager = var25;
        var25.setActivity(this.mActivity);
        AudioDeviceObserver var26 = new AudioDeviceObserver(this.mContext);
        this.m_AudioDeviceObserver = var26;
        var26.a();
        m0 var27 = new m0(this);
        Context var28 = this.getContext();
        x var29 = s.a(var28, 1, var27);
        this.m_OnBackPressedDispatcher = var29;
        return;
    }

    protected boolean initializeGoogleAr() {
        if (this.m_ARCoreApi == null) {
            if (this.mActivity != null) {
                boolean var1 = this.getARCoreEnabled();
                if (var1) {
                    GoogleARCoreApi var2 = new GoogleARCoreApi();
                    this.m_ARCoreApi = var2;
                    var2.initializeARCore(this.mActivity);
                    if (!this.mState.c) {
                        this.m_ARCoreApi.resumeARCore();
                    }
                }
            }
        }
        return false;
    }

    public boolean injectEvent(InputEvent p0) {
        boolean var1 = this.injectEvent(p0, 0);
        return var1;
    }

    public boolean injectEvent(InputEvent p0, int p1) {
        if (!S.e) {
            return false;
        }
        boolean var1 = this.nativeInjectEvent(p0, p1);
        return var1;
    }

    public void invokeOnMainThread(Runnable p0) {
        if (!S.e) {
            return;
        }
        boolean var1 = this.runningOnUIThread();
        if (!var1) {
            boolean var2 = this.runningOnMainThread();
            if (var2) {
                p0.run();
                return;
            }
        }
        boolean var3 = this.m_MainThreadJobs.add(p0);
        return;
    }

    protected boolean isFinishing() {
        if (this.mQuitting) {
            return true;
        }
        if (this.mActivity != null) {
            boolean var1 = this.mActivity.isFinishing();
            this.mQuitting = var1;
        }
        return this.mQuitting;
    }

    boolean isNativeInitialized() {
        if (S.e) {
            if (this.mState.d) {
                return true;
            }
        }
        return false;
    }

    protected boolean isUaaLUseCase() {
        if (this.mActivity != null) {
            String var1 = this.mActivity.getCallingPackage();
            if (var1 != null) {
                String var2 = this.mContext.getPackageName();
                boolean var3 = var1.equals(var2);
                if (var3) {
                    return true;
                }
            }
        }
        return false;
    }

    protected void kill() {
        t.Log(4, "Quitting process");
        int var1 = Process.myPid();
        Process.killProcess(var1);
        return;
    }

    protected boolean loadLibrary(String p0) {
        System.loadLibrary(p0);
        return true;
    }

    public final void nativeCrashNow() /* native */;

    protected final int nativeGetMainWindowIndex() /* native */;

    protected final void nativeMuteMasterAudio(boolean p0) /* native */;

    protected final void nativeOnMultiWindowModeChanged(boolean p0) /* native */;

    public void newIntent(Intent p0) {
        Uri var1 = p0.getData();
        this.setLaunchURL(var1);
        return;
    }

    public void onMultiWindowModeChanged(boolean p0, Configuration p1) {
        p0 var1 = new p0(this, p0);
        this.invokeOnMainThread(var1);
        return;
    }

    abstract void onOrientationChanged(int p0, int p1);

    public void onPause() {
        MultiWindowSupport.saveMultiWindowMode(this.mActivity);
        boolean var1 = this.shouldRunWithoutFocus();
        if (var1) {
            this.m_DeferredPauseForRunWithoutFocus = true;
            return;
        }
        this.setupUnityToBePaused();
        return;
    }

    public void onResume() {
        this.m_DeferredPauseForRunWithoutFocus = false;
        if (this.mState.b) {
            if (!this.mState.c) {
                return;
            }
        }
        this.setupUnityToBeResumed();
        return;
    }

    public void onStart() {
        UnityFoldingFeaturesWrapper var1 = UnityFoldingFeaturesWrapper.getInstance();
        var1.onStart(this.mActivity);
        boolean var2 = this.shouldRunWithoutFocus();
        if (!var2) {
            return;
        }
        this.setupUnityToBeResumed();
        return;
    }

    public void onStop() {
        UnityFoldingFeaturesWrapper var1 = UnityFoldingFeaturesWrapper.getInstance();
        var1.onStop();
        boolean var2 = this.shouldRunWithoutFocus();
        if (!var2) {
            return;
        }
        this.setupUnityToBePaused();
        return;
    }

    public void onUnityPlayerQuitted() {
        return;
    }

    public void onUnityPlayerUnloaded() {
        return;
    }

    public void pause() {
        this.setupUnityToBePaused();
        return;
    }

    void pauseUnity() {
        this.mState.b = false;
        this.mState.c = true;
        return;
    }

    public void permissionResponse(Activity p0, int p1, String[] p2, int[] p3) {
        if (this.m_PermissionRequests != null) {
            Integer var1 = Integer.valueOf(p1);
            Object var2 = this.m_PermissionRequests.get(var1);
            if (var2 != null) { break; }
        }
        return;
        Object var3 = this.m_PermissionRequests.remove(var1);
        String[] var4 = var2.getPermissionNames();
        if (0 < p2.length) {
            if (0 < var4.length) {
                boolean var5 = p2[0].equals(var4[0]);
                if (!(var5)) {
                    continue;
                }
            }
            if (-1 < 0) {
                StringBuilder var6 = new StringBuilder("Permission not found in request: ");
                var6.append(p2[0]);
                String var7 = var6.toString();
                t.Log(6, var7);
            } else {
                if (p3[0] != 0) {
                    if (Build$VERSION.SDK_INT < 30) {
                        boolean var8 = UnityPermissions.shouldShowRequestPermissionRationale(p0, p2[0]);
                        if (!var8) { break; }
                    }
                }
                new int[var4.length][-1] = 3;
            }
            continue;
        }
        o0 var9 = new o0(var2, var4, new int[var4.length]);
        this.invokeOnMainThread(var9);
        this.triggerNextPermissionRequest();
        return;
        throw var10;
    }

    void postOnUiThread(Runnable p0) {
        Looper var1 = Looper.getMainLooper();
        Handler var2 = new Handler(var1);
        boolean var3 = var2.post(p0);
        return;
    }

    public void removeViewFromPlayer(View p0) {
        FrameLayout var1 = this.getFrameLayout();
        if (var1 != null) {
            View var2 = this.getView();
            this.swapViews(var2, p0);
            ViewParent var3 = p0.getParent();
            if (var3 != null) {
            }
            ViewParent var4 = var2.getParent();
            if (var4 != var1) {
            }
            if (false) {
                if (!(false)) {
                    if (true) {
                        t.Log(6, "removeViewFromPlayer: Failure removing view from hierarchy");
                    }
                    if (true) {
                        t.Log(6, "removeViewFromPlayer: Failure adding old view to hierarchy");
                    }
                }
            }
        }
        return;
    }

    public void reportError(String p0, String p1) {
        StringBuilder var1 = new StringBuilder();
        var1.append(p0);
        var1.append(": ");
        var1.append(p1);
        String var2 = var1.toString();
        t.Log(6, var2);
        return;
    }

    void reportFullyDrawn() {
        this.mActivity.reportFullyDrawn();
        return;
    }

    public void requestPermissionsFromActivity(String[] p0, int p1) {
        this.mActivity.requestPermissions(p0, p1);
        return;
    }

    public void resume() {
        this.setupUnityToBeResumed();
        return;
    }

    void resumeUnity() {
        this.mState.b = true;
        return;
    }

    void runOnAnonymousThread(Runnable p0) {
        Thread var1 = new Thread(p0);
        var1.start();
        return;
    }

    void runOnUiThread(Runnable p0) {
        if (this.mActivity != null) {
            this.mActivity.runOnUiThread(p0);
            return;
        }
        Thread var1 = Thread.currentThread();
        Looper var2 = Looper.getMainLooper();
        Thread var3 = var2.getThread();
        if (var1 != var3) {
            boolean var4 = this.mHandler.post(p0);
            return;
        }
        p0.run();
        return;
    }

    public abstract boolean runningOnMainThread();

    protected void saveFocusState(boolean p0) {
        this.mState.a = p0;
        return;
    }

    protected void setAccessibilityDelegate(UnityAccessibilityDelegate p0) {
        this.m_AccessibilityDelegate = p0;
        return;
    }

    protected void setClipboardText(String p0) {
        ClipData var1 = ClipData.newPlainText("Text", p0);
        this.m_ClipboardManager.setPrimaryClip(var1);
        return;
    }

    void setLaunchURL(Uri p0) {
        if (p0 != null) {
            String var1 = p0.toString();
        }
        r0 var2 = new r0(null);
        this.invokeOnMainThread(var2);
        return;
    }

    public abstract void setMainSurfaceViewAspectRatio(float p0);

    public void setRunWithoutFocus(boolean p0) {
        q0 var1 = new q0(this, p0);
        this.runOnUiThread(var1);
        return;
    }

    protected void setupUnityToBePaused() {
        this.m_DeferredPauseForRunWithoutFocus = false;
        if (this.m_ARCoreApi != null) {
            this.m_ARCoreApi.pauseARCore();
        }
        if (this.mVideoPlayerProxy != null) {
            this.mVideoPlayerProxy.e.lock();
            if (this.mVideoPlayerProxy.f != null) {
                if (this.mVideoPlayerProxy.g == 0) {
                    this.mVideoPlayerProxy.f.cancelOnPrepare();
                } else {
                    if (this.mVideoPlayerProxy.i) {
                        boolean var1 = this.mVideoPlayerProxy.f.isPaused();
                        this.mVideoPlayerProxy.h = var1;
                        if (!var1) {
                            this.mVideoPlayerProxy.f.pause();
                        }
                    }
                }
            }
            this.mVideoPlayerProxy.e.unlock();
        }
        if (this.m_AudioVolumeHandler != null) {
            if (this.m_AudioVolumeHandler.a.c != null) {
                ContentResolver var2 = this.m_AudioVolumeHandler.a.a.getContentResolver();
                var2.unregisterContentObserver(this.m_AudioVolumeHandler.a.c);
                this.m_AudioVolumeHandler.a.c = null;
            }
            this.m_AudioVolumeHandler.a = null;
            this.m_AudioVolumeHandler = null;
        }
        if (this.m_OrientationLockListener != null) {
            if (this.m_OrientationLockListener.a.b != null) {
                ContentResolver var3 = this.m_OrientationLockListener.a.a.getContentResolver();
                var3.unregisterContentObserver(this.m_OrientationLockListener.a.b);
                this.m_OrientationLockListener.a.b = null;
            }
            this.m_OrientationLockListener.a = null;
            this.m_OrientationLockListener = null;
        }
        if (this.m_OnBackPressedDispatcher != null) {
            if (this.m_OnBackPressedDispatcher.a != null) {
            }
            this.m_OnBackPressedDispatcher.c = true;
            this.m_OnBackPressedDispatcher.unregisterOnBackPressedCallback();
        }
        boolean var4 = this.canPauseUnity();
        if (var4) {
            this.pauseUnity();
        }
        return;
    }

    protected void setupUnityToBeResumed() {
        if (this.m_ARCoreApi != null) {
            this.m_ARCoreApi.resumeARCore();
        }
        this.mState.c = false;
        if (this.mVideoPlayerProxy != null) {
            this.mVideoPlayerProxy.e.lock();
            if (this.mVideoPlayerProxy.f != null) {
                if (this.mVideoPlayerProxy.i) {
                    if (!this.mVideoPlayerProxy.h) {
                        this.mVideoPlayerProxy.f.start();
                    }
                }
            }
            this.mVideoPlayerProxy.e.unlock();
        }
        boolean var1 = this.canResumeUnity();
        if (var1) {
            this.resumeUnity();
        }
        if (this.m_AudioVolumeHandler == null) {
            AudioVolumeHandler var2 = new AudioVolumeHandler(this.mContext);
            this.m_AudioVolumeHandler = var2;
        }
        if (this.m_OrientationLockListener == null) {
            if (S.e) {
                OrientationLockListener var3 = new OrientationLockListener(this.mContext);
                this.m_OrientationLockListener = var3;
            }
        }
        if (this.m_OnBackPressedDispatcher != null) {
            if (this.m_OnBackPressedDispatcher.c) {
                this.m_OnBackPressedDispatcher.registerOnBackPressedCallback();
            }
        }
        return;
    }

    boolean shouldReportFullyDrawn() {
        if (this.mActivity == null) {
            return false;
        }
        boolean var1 = this.getAutoReportFullyDrawnEnabled();
        return var1;
    }

    boolean shouldSetGameState() {
        if (!PlatformSupport.TIRAMISU_SUPPORT) {
            return false;
        }
        if (this.mActivity == null) {
            return false;
        }
        boolean var1 = this.isUaaLUseCase();
        if (!var1) {
            boolean var2 = this.getAutoSetGameStateEnabled();
            if (var2) {
                Object var3 = UnityGameManager.getGameManager(UnityPlayer.currentContext);
                if (var3 != null) {
                    return true;
                }
            }
        }
        return false;
    }

    protected boolean showVideoPlayer(String p0, int p1, int p2, int p3, boolean p4, int p5, int p6) {
        if (this.mVideoPlayerProxy == null) {
            i1 var1 = new i1(this);
            this.mVideoPlayerProxy = var1;
        }
        s0 var2 = new s0(this);
        this.mVideoPlayerProxy.e.lock();
        this.mVideoPlayerProxy.c = var2;
        this.mVideoPlayerProxy.b = this.mContext;
        int var3 = this.mVideoPlayerProxy.d.drainPermits();
        this.mVideoPlayerProxy.g = 2;
        e1 var4 = new e1(this.mVideoPlayerProxy, p0, p1, p2, p3, p4, ((long) p5), ((long) p6));
        this.mVideoPlayerProxy.runOnUiThread(var4);
        this.mVideoPlayerProxy.e.unlock();
        this.mVideoPlayerProxy.d.acquire();
        this.mVideoPlayerProxy.e.lock();
        if (this.mVideoPlayerProxy.g != 2) {
        }
        f1 var5 = new f1(this.mVideoPlayerProxy);
        this.mVideoPlayerProxy.runOnUiThread(var5);
        if (true) {
            if (this.mVideoPlayerProxy.g != 3) {
                g1 var6 = new g1(this.mVideoPlayerProxy);
                this.mVideoPlayerProxy.runOnUiThread(var6);
            } else {
                h1 var7 = new h1(this.mVideoPlayerProxy);
                this.mVideoPlayerProxy.runOnUiThread(var7);
            }
        }
        this.mVideoPlayerProxy.e.unlock();
        if (true) {
            t0 var8 = new t0(this);
            this.runOnUiThread(var8);
        }
        return true;
    }

    void shutdown() {
        this.mState.d = false;
        return;
    }

    protected boolean skipPermissionsDialog() {
        if (this.mActivity != null) {
            boolean var1 = UnityPermissions.skipPermissionsDialog(this.mActivity);
            return var1;
        }
        return false;
    }

    public boolean startOrientationListener(int p0) {
        if (this.mOrientationListener != null) {
            t.Log(5, "Orientation Listener already started.");
            return false;
        }
        b0 var1 = new b0(this, this.mContext, p0);
        this.mOrientationListener = var1;
        boolean var2 = var1.canDetectOrientation();
        if (var2) {
            this.mOrientationListener.enable();
            return true;
        }
        t.Log(5, "Orientation Listener cannot detect orientation.");
        return false;
    }

    public boolean stopOrientationListener() {
        if (this.mOrientationListener == null) {
            t.Log(5, "Orientation Listener was not started.");
            return false;
        }
        this.mOrientationListener.disable();
        this.mOrientationListener = null;
        return true;
    }

    protected void toggleGyroscopeSensor(boolean p0) {
        Object var1 = this.mContext.getSystemService("sensor");
        Sensor var2 = var1.getDefaultSensor(11);
        if (p0) {
            boolean var3 = var1.registerListener(this.m_FakeListener, var2, 1);
            return;
        }
        var1.unregisterListener(this.m_FakeListener);
        return;
    }

    public void triggerNextPermissionRequest() {
        if (this.m_PermissionRequests != null) {
            Set var1 = this.m_PermissionRequests.entrySet();
            Iterator var2 = var1.iterator();
            if (var2 != null) {
                boolean var3 = var2.hasNext();
                if (var3) {
                    Object var4 = var2.next();
                    Object var5 = var4.getValue();
                    String[] var6 = var5.getPermissionNames();
                    Object var7 = var4.getKey();
                    int var8 = var7.intValue();
                    this.requestPermissionsFromActivity(var6, var8);
                    return;
                }
            }
        }
        return;
        throw var9;
    }

    public void unload() {
        this.nativeApplicationUnload();
        return;
    }

    public void windowFocusChanged(boolean p0) {
        this.saveFocusState(p0);
        if (p0) {
            if (this.m_WindowSupport != null) {
                this.restoreInsetsIfNeeded();
            }
        }
        boolean var1 = this.handleFocus(p0);
        if (var1) {
            boolean var2 = this.canResumeUnity();
            if (var2) {
                this.resumeUnity();
            }
        }
        return;
    }
}
