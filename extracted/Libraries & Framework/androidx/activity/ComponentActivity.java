// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: androidx.activity.ComponentActivity (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package androidx.activity;

import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.activity.contextaware.ContextAware;
import androidx.activity.contextaware.ContextAwareHelper;
import androidx.activity.contextaware.OnContextAvailableListener;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultCaller;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.ActivityResultRegistry;
import androidx.activity.result.ActivityResultRegistryOwner;
import androidx.activity.result.contract.ActivityResultContract;
import androidx.core.app.ComponentActivity;
import androidx.core.app.OnMultiWindowModeChangedProvider;
import androidx.core.app.OnNewIntentProvider;
import androidx.core.app.OnPictureInPictureModeChangedProvider;
import androidx.core.content.OnConfigurationChangedProvider;
import androidx.core.content.OnTrimMemoryProvider;
import androidx.core.util.Consumer;
import androidx.core.view.MenuHost;
import androidx.core.view.MenuHostHelper;
import androidx.core.view.MenuProvider;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.savedstate.SavedStateRegistry;
import androidx.savedstate.SavedStateRegistryController;
import androidx.savedstate.SavedStateRegistryOwner;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;

public class ComponentActivity extends ComponentActivity implements ContextAware, LifecycleOwner, ViewModelStoreOwner, HasDefaultViewModelProviderFactory, SavedStateRegistryOwner, OnBackPressedDispatcherOwner, ActivityResultRegistryOwner, ActivityResultCaller, OnConfigurationChangedProvider, OnTrimMemoryProvider, OnNewIntentProvider, OnMultiWindowModeChangedProvider, OnPictureInPictureModeChangedProvider, MenuHost, FullyDrawnReporterOwner {

    private static final String ACTIVITY_RESULT_TAG = "android:support:activity-result";
    private final ActivityResultRegistry mActivityResultRegistry;
    private int mContentLayoutId;
    final ContextAwareHelper mContextAwareHelper;
    private ViewModelProvider$Factory mDefaultFactory;
    private boolean mDispatchingOnMultiWindowModeChanged;
    private boolean mDispatchingOnPictureInPictureModeChanged;
    final FullyDrawnReporter mFullyDrawnReporter;
    private final LifecycleRegistry mLifecycleRegistry;
    private final MenuHostHelper mMenuHostHelper;
    private final AtomicInteger mNextLocalRequestCode;
    private OnBackPressedDispatcher mOnBackPressedDispatcher;
    private final CopyOnWriteArrayList mOnConfigurationChangedListeners;
    private final CopyOnWriteArrayList mOnMultiWindowModeChangedListeners;
    private final CopyOnWriteArrayList mOnNewIntentListeners;
    private final CopyOnWriteArrayList mOnPictureInPictureModeChangedListeners;
    private final CopyOnWriteArrayList mOnTrimMemoryListeners;
    final ComponentActivity$ReportFullyDrawnExecutor mReportFullyDrawnExecutor;
    final SavedStateRegistryController mSavedStateRegistryController;
    private ViewModelStore mViewModelStore;

    public ComponentActivity() {
        super();
        ContextAwareHelper var1 = new ContextAwareHelper();
        this.mContextAwareHelper = var1;
        ComponentActivity$$ExternalSyntheticLambda0 var2 = new ComponentActivity$$ExternalSyntheticLambda0(this);
        MenuHostHelper var3 = new MenuHostHelper(var2);
        this.mMenuHostHelper = var3;
        LifecycleRegistry var4 = new LifecycleRegistry(this);
        this.mLifecycleRegistry = var4;
        SavedStateRegistryController var5 = SavedStateRegistryController.create(this);
        this.mSavedStateRegistryController = var5;
        this.mOnBackPressedDispatcher = null;
        ComponentActivity$ReportFullyDrawnExecutor var6 = this.createFullyDrawnExecutor();
        this.mReportFullyDrawnExecutor = var6;
        ComponentActivity$$ExternalSyntheticLambda1 var7 = new ComponentActivity$$ExternalSyntheticLambda1(this);
        FullyDrawnReporter var8 = new FullyDrawnReporter(var6, var7);
        this.mFullyDrawnReporter = var8;
        AtomicInteger var9 = new AtomicInteger();
        this.mNextLocalRequestCode = var9;
        ComponentActivity$1 var10 = new ComponentActivity$1(this);
        this.mActivityResultRegistry = var10;
        CopyOnWriteArrayList var11 = new CopyOnWriteArrayList();
        this.mOnConfigurationChangedListeners = var11;
        CopyOnWriteArrayList var12 = new CopyOnWriteArrayList();
        this.mOnTrimMemoryListeners = var12;
        CopyOnWriteArrayList var13 = new CopyOnWriteArrayList();
        this.mOnNewIntentListeners = var13;
        CopyOnWriteArrayList var14 = new CopyOnWriteArrayList();
        this.mOnMultiWindowModeChangedListeners = var14;
        CopyOnWriteArrayList var15 = new CopyOnWriteArrayList();
        this.mOnPictureInPictureModeChangedListeners = var15;
        this.mDispatchingOnMultiWindowModeChanged = false;
        this.mDispatchingOnPictureInPictureModeChanged = false;
        Lifecycle var16 = this.getLifecycle();
        if (var16 != null) {
            Lifecycle var17 = this.getLifecycle();
            ComponentActivity$2 var18 = new ComponentActivity$2(this);
            var17.addObserver(var18);
            Lifecycle var19 = this.getLifecycle();
            ComponentActivity$3 var20 = new ComponentActivity$3(this);
            var19.addObserver(var20);
            Lifecycle var21 = this.getLifecycle();
            ComponentActivity$4 var22 = new ComponentActivity$4(this);
            var21.addObserver(var22);
            var5.performAttach();
            SavedStateHandleSupport.enableSavedStateHandles(this);
            SavedStateRegistry var23 = this.getSavedStateRegistry();
            ComponentActivity$$ExternalSyntheticLambda2 var24 = new ComponentActivity$$ExternalSyntheticLambda2(this);
            var23.registerSavedStateProvider("android:support:activity-result", var24);
            ComponentActivity$$ExternalSyntheticLambda3 var25 = new ComponentActivity$$ExternalSyntheticLambda3(this);
            this.addOnContextAvailableListener(var25);
            return;
        }
        IllegalStateException var26 = new IllegalStateException("getLifecycle() returned null in ComponentActivity's constructor. Please make sure you are lazily constructing your Lifecycle in the first call to getLifecycle() rather than relying");
        throw var26;
    }

    public ComponentActivity(int p0) {
        this();
        this.mContentLayoutId = p0;
        return;
    }

    static void access$001(ComponentActivity p0) {
        super.onBackPressed();
        return;
    }

    static OnBackPressedDispatcher access$100(ComponentActivity p0) {
        return p0.mOnBackPressedDispatcher;
    }

    private ComponentActivity$ReportFullyDrawnExecutor createFullyDrawnExecutor() {
        ComponentActivity$ReportFullyDrawnExecutorApi16Impl var1 = new ComponentActivity$ReportFullyDrawnExecutorApi16Impl(this);
        return var1;
    }

    public void addContentView(View p0, ViewGroup$LayoutParams p1) {
        this.initializeViewTreeOwners();
        Window var1 = this.getWindow();
        View var2 = var1.getDecorView();
        this.mReportFullyDrawnExecutor.viewCreated(var2);
        super.addContentView(p0, p1);
        return;
    }

    public void addMenuProvider(MenuProvider p0) {
        this.mMenuHostHelper.addMenuProvider(p0);
        return;
    }

    public void addMenuProvider(MenuProvider p0, LifecycleOwner p1) {
        this.mMenuHostHelper.addMenuProvider(p0, p1);
        return;
    }

    public void addMenuProvider(MenuProvider p0, LifecycleOwner p1, Lifecycle$State p2) {
        this.mMenuHostHelper.addMenuProvider(p0, p1, p2);
        return;
    }

    public final void addOnConfigurationChangedListener(Consumer p0) {
        boolean var1 = this.mOnConfigurationChangedListeners.add(p0);
        return;
    }

    public final void addOnContextAvailableListener(OnContextAvailableListener p0) {
        this.mContextAwareHelper.addOnContextAvailableListener(p0);
        return;
    }

    public final void addOnMultiWindowModeChangedListener(Consumer p0) {
        boolean var1 = this.mOnMultiWindowModeChangedListeners.add(p0);
        return;
    }

    public final void addOnNewIntentListener(Consumer p0) {
        boolean var1 = this.mOnNewIntentListeners.add(p0);
        return;
    }

    public final void addOnPictureInPictureModeChangedListener(Consumer p0) {
        boolean var1 = this.mOnPictureInPictureModeChangedListeners.add(p0);
        return;
    }

    public final void addOnTrimMemoryListener(Consumer p0) {
        boolean var1 = this.mOnTrimMemoryListeners.add(p0);
        return;
    }

    void ensureViewModelStore() {
        if (this.mViewModelStore == null) {
            Object var1 = this.getLastNonConfigurationInstance();
            if (var1 != null) {
                this.mViewModelStore = var1.viewModelStore;
            }
            if (this.mViewModelStore == null) {
                ViewModelStore var2 = new ViewModelStore();
                this.mViewModelStore = var2;
            }
        }
        return;
    }

    public final ActivityResultRegistry getActivityResultRegistry() {
        return this.mActivityResultRegistry;
    }

    public CreationExtras getDefaultViewModelCreationExtras() {
        MutableCreationExtras var1 = new MutableCreationExtras();
        Application var2 = this.getApplication();
        if (var2 != null) {
            Application var3 = this.getApplication();
            var1.set(ViewModelProvider$AndroidViewModelFactory.APPLICATION_KEY, var3);
        }
        var1.set(SavedStateHandleSupport.SAVED_STATE_REGISTRY_OWNER_KEY, this);
        var1.set(SavedStateHandleSupport.VIEW_MODEL_STORE_OWNER_KEY, this);
        Intent var4 = this.getIntent();
        if (var4 != null) {
            Intent var5 = this.getIntent();
            Bundle var6 = var5.getExtras();
            if (var6 != null) {
                Intent var7 = this.getIntent();
                Bundle var8 = var7.getExtras();
                var1.set(SavedStateHandleSupport.DEFAULT_ARGS_KEY, var8);
            }
        }
        return var1;
    }

    public ViewModelProvider$Factory getDefaultViewModelProviderFactory() {
        if (this.mDefaultFactory == null) {
            Application var1 = this.getApplication();
            Intent var2 = this.getIntent();
            if (var2 != null) {
                Intent var3 = this.getIntent();
                Bundle var4 = var3.getExtras();
            }
            SavedStateViewModelFactory var5 = new SavedStateViewModelFactory(var1, this, null);
            this.mDefaultFactory = var5;
        }
        return this.mDefaultFactory;
    }

    public FullyDrawnReporter getFullyDrawnReporter() {
        return this.mFullyDrawnReporter;
    }

    @Deprecated
    public Object getLastCustomNonConfigurationInstance() {
        Object var1 = this.getLastNonConfigurationInstance();
        if (var1 == null) {
        }
        return null;
    }

    public Lifecycle getLifecycle() {
        return this.mLifecycleRegistry;
    }

    public final OnBackPressedDispatcher getOnBackPressedDispatcher() {
        if (this.mOnBackPressedDispatcher == null) {
            ComponentActivity$5 var1 = new ComponentActivity$5(this);
            OnBackPressedDispatcher var2 = new OnBackPressedDispatcher(var1);
            this.mOnBackPressedDispatcher = var2;
            Lifecycle var3 = this.getLifecycle();
            ComponentActivity$6 var4 = new ComponentActivity$6(this);
            var3.addObserver(var4);
        }
        return this.mOnBackPressedDispatcher;
    }

    public final SavedStateRegistry getSavedStateRegistry() {
        SavedStateRegistry var1 = this.mSavedStateRegistryController.getSavedStateRegistry();
        return var1;
    }

    public ViewModelStore getViewModelStore() {
        Application var1 = this.getApplication();
        if (var1 != null) {
            this.ensureViewModelStore();
            return this.mViewModelStore;
        }
        IllegalStateException var2 = new IllegalStateException("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
        throw var2;
    }

    public void initializeViewTreeOwners() {
        Window var1 = this.getWindow();
        View var2 = var1.getDecorView();
        ViewTreeLifecycleOwner.set(var2, this);
        Window var3 = this.getWindow();
        View var4 = var3.getDecorView();
        ViewTreeViewModelStoreOwner.set(var4, this);
        Window var5 = this.getWindow();
        View var6 = var5.getDecorView();
        ViewTreeSavedStateRegistryOwner.set(var6, this);
        Window var7 = this.getWindow();
        View var8 = var7.getDecorView();
        ViewTreeOnBackPressedDispatcherOwner.set(var8, this);
        Window var9 = this.getWindow();
        View var10 = var9.getDecorView();
        ViewTreeFullyDrawnReporterOwner.set(var10, this);
        return;
    }

    public void invalidateMenu() {
        this.invalidateOptionsMenu();
        return;
    }

    Unit lambda$new$0$androidx-activity-ComponentActivity() {
        this.reportFullyDrawn();
        return null;
    }

    Bundle lambda$new$1$androidx-activity-ComponentActivity() {
        Bundle var1 = new Bundle();
        this.mActivityResultRegistry.onSaveInstanceState(var1);
        return var1;
    }

    void lambda$new$2$androidx-activity-ComponentActivity(Context p0) {
        SavedStateRegistry var1 = this.getSavedStateRegistry();
        Bundle var2 = var1.consumeRestoredStateForKey("android:support:activity-result");
        if (var2 != null) {
            this.mActivityResultRegistry.onRestoreInstanceState(var2);
        }
        return;
    }

    @Deprecated
    protected void onActivityResult(int p0, int p1, Intent p2) {
        boolean var1 = this.mActivityResultRegistry.dispatchResult(p0, p1, p2);
        if (!var1) {
            super.onActivityResult(p0, p1, p2);
        }
        return;
    }

    @Deprecated
    public void onBackPressed() {
        OnBackPressedDispatcher var1 = this.getOnBackPressedDispatcher();
        var1.onBackPressed();
        return;
    }

    public void onConfigurationChanged(Configuration p0) {
        super.onConfigurationChanged(p0);
        Iterator var1 = this.mOnConfigurationChangedListeners.iterator();
        boolean var2 = var1.hasNext();
        if (var2) {
            Object var3 = var1.next();
            var3.accept(p0);
            continue;
        }
        return;
    }

    protected void onCreate(Bundle p0) {
        this.mSavedStateRegistryController.performRestore(p0);
        this.mContextAwareHelper.dispatchOnContextAvailable(this);
        super.onCreate(p0);
        ReportFragment.injectIfNeededIn(this);
        if (this.mContentLayoutId != 0) {
            this.setContentView(this.mContentLayoutId);
        }
        return;
    }

    public boolean onCreatePanelMenu(int p0, Menu p1) {
        if (p0 == 0) {
            boolean var1 = super.onCreatePanelMenu(p0, p1);
            MenuInflater var2 = this.getMenuInflater();
            this.mMenuHostHelper.onCreateMenu(p1, var2);
        }
        return true;
    }

    public boolean onMenuItemSelected(int p0, MenuItem p1) {
        boolean var1 = super.onMenuItemSelected(p0, p1);
        if (var1) {
            return true;
        }
        if (p0 == 0) {
            boolean var2 = this.mMenuHostHelper.onMenuItemSelected(p1);
            return var2;
        }
        return false;
    }

    public void onMultiWindowModeChanged(boolean p0) {
        if (this.mDispatchingOnMultiWindowModeChanged) {
            return;
        }
        Iterator var1 = this.mOnMultiWindowModeChangedListeners.iterator();
        boolean var2 = var1.hasNext();
        if (var2) {
            Object var3 = var1.next();
            MultiWindowModeChangedInfo var4 = new MultiWindowModeChangedInfo(p0);
            var3.accept(var4);
            continue;
        }
        return;
    }

    public void onMultiWindowModeChanged(boolean p0, Configuration p1) {
        this.mDispatchingOnMultiWindowModeChanged = true;
        super.onMultiWindowModeChanged(p0, p1);
        this.mDispatchingOnMultiWindowModeChanged = false;
        Iterator var1 = this.mOnMultiWindowModeChangedListeners.iterator();
        boolean var2 = var1.hasNext();
        if (var2) {
            Object var3 = var1.next();
            MultiWindowModeChangedInfo var4 = new MultiWindowModeChangedInfo(p0, p1);
            var3.accept(var4);
            continue;
        }
        return;
        this.mDispatchingOnMultiWindowModeChanged = var1;
        throw var5;
    }

    protected void onNewIntent(Intent p0) {
        super.onNewIntent(p0);
        Iterator var1 = this.mOnNewIntentListeners.iterator();
        boolean var2 = var1.hasNext();
        if (var2) {
            Object var3 = var1.next();
            var3.accept(p0);
            continue;
        }
        return;
    }

    public void onPanelClosed(int p0, Menu p1) {
        this.mMenuHostHelper.onMenuClosed(p1);
        super.onPanelClosed(p0, p1);
        return;
    }

    public void onPictureInPictureModeChanged(boolean p0) {
        if (this.mDispatchingOnPictureInPictureModeChanged) {
            return;
        }
        Iterator var1 = this.mOnPictureInPictureModeChangedListeners.iterator();
        boolean var2 = var1.hasNext();
        if (var2) {
            Object var3 = var1.next();
            PictureInPictureModeChangedInfo var4 = new PictureInPictureModeChangedInfo(p0);
            var3.accept(var4);
            continue;
        }
        return;
    }

    public void onPictureInPictureModeChanged(boolean p0, Configuration p1) {
        this.mDispatchingOnPictureInPictureModeChanged = true;
        super.onPictureInPictureModeChanged(p0, p1);
        this.mDispatchingOnPictureInPictureModeChanged = false;
        Iterator var1 = this.mOnPictureInPictureModeChangedListeners.iterator();
        boolean var2 = var1.hasNext();
        if (var2) {
            Object var3 = var1.next();
            PictureInPictureModeChangedInfo var4 = new PictureInPictureModeChangedInfo(p0, p1);
            var3.accept(var4);
            continue;
        }
        return;
        this.mDispatchingOnPictureInPictureModeChanged = var1;
        throw var5;
    }

    public boolean onPreparePanel(int p0, View p1, Menu p2) {
        if (p0 == 0) {
            boolean var1 = super.onPreparePanel(p0, p1, p2);
            this.mMenuHostHelper.onPrepareMenu(p2);
        }
        return true;
    }

    @Deprecated
    public void onRequestPermissionsResult(int p0, String[] p1, int[] p2) {
        Intent var1 = new Intent();
        Intent var2 = var1.putExtra("androidx.activity.result.contract.extra.PERMISSIONS", p1);
        Intent var3 = var2.putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", p2);
        boolean var4 = this.mActivityResultRegistry.dispatchResult(p0, -1, var3);
        if (!var4) {
            super.onRequestPermissionsResult(p0, p1, p2);
        }
        return;
    }

    @Deprecated
    public Object onRetainCustomNonConfigurationInstance() {
        return null;
    }

    public final Object onRetainNonConfigurationInstance() {
        Object var1 = this.onRetainCustomNonConfigurationInstance();
        if (this.mViewModelStore == null) {
            Object var2 = this.getLastNonConfigurationInstance();
            if (var2 != null) {
            }
        }
        if (var2.viewModelStore == null) {
            if (var1 == null) {
                return null;
            }
        }
        ComponentActivity$NonConfigurationInstances var3 = new ComponentActivity$NonConfigurationInstances();
        var3.custom = var1;
        var3.viewModelStore = var2.viewModelStore;
        return var3;
    }

    protected void onSaveInstanceState(Bundle p0) {
        Lifecycle var1 = this.getLifecycle();
        if ((var1 instanceof LifecycleRegistry)) {
            var1.setCurrentState(Lifecycle$State.CREATED);
        }
        super.onSaveInstanceState(p0);
        this.mSavedStateRegistryController.performSave(p0);
        return;
    }

    public void onTrimMemory(int p0) {
        super.onTrimMemory(p0);
        Iterator var1 = this.mOnTrimMemoryListeners.iterator();
        boolean var2 = var1.hasNext();
        if (var2) {
            Object var3 = var1.next();
            Integer var4 = Integer.valueOf(p0);
            var3.accept(var4);
            continue;
        }
        return;
    }

    public Context peekAvailableContext() {
        Context var1 = this.mContextAwareHelper.peekAvailableContext();
        return var1;
    }

    public final ActivityResultLauncher registerForActivityResult(ActivityResultContract p0, ActivityResultCallback p1) {
        ActivityResultLauncher var1 = this.registerForActivityResult(p0, this.mActivityResultRegistry, p1);
        return var1;
    }

    public final ActivityResultLauncher registerForActivityResult(ActivityResultContract p0, ActivityResultRegistry p1, ActivityResultCallback p2) {
        StringBuilder var1 = new StringBuilder("activity_rq#");
        int var2 = this.mNextLocalRequestCode.getAndIncrement();
        var1.append(var2);
        String var3 = var1.toString();
        ActivityResultLauncher var4 = p1.register(var3, this, p0, p2);
        return var4;
    }

    public void removeMenuProvider(MenuProvider p0) {
        this.mMenuHostHelper.removeMenuProvider(p0);
        return;
    }

    public final void removeOnConfigurationChangedListener(Consumer p0) {
        boolean var1 = this.mOnConfigurationChangedListeners.remove(p0);
        return;
    }

    public final void removeOnContextAvailableListener(OnContextAvailableListener p0) {
        this.mContextAwareHelper.removeOnContextAvailableListener(p0);
        return;
    }

    public final void removeOnMultiWindowModeChangedListener(Consumer p0) {
        boolean var1 = this.mOnMultiWindowModeChangedListeners.remove(p0);
        return;
    }

    public final void removeOnNewIntentListener(Consumer p0) {
        boolean var1 = this.mOnNewIntentListeners.remove(p0);
        return;
    }

    public final void removeOnPictureInPictureModeChangedListener(Consumer p0) {
        boolean var1 = this.mOnPictureInPictureModeChangedListeners.remove(p0);
        return;
    }

    public final void removeOnTrimMemoryListener(Consumer p0) {
        boolean var1 = this.mOnTrimMemoryListeners.remove(p0);
        return;
    }

    public void reportFullyDrawn() {
        boolean var1 = Trace.isEnabled();
        if (var1) {
            Trace.beginSection("reportFullyDrawn() for ComponentActivity");
        }
        super.reportFullyDrawn();
        this.mFullyDrawnReporter.fullyDrawnReported();
        Trace.endSection();
        return;
        Trace.endSection();
        throw var2;
    }

    public void setContentView(int p0) {
        this.initializeViewTreeOwners();
        Window var1 = this.getWindow();
        View var2 = var1.getDecorView();
        this.mReportFullyDrawnExecutor.viewCreated(var2);
        super.setContentView(p0);
        return;
    }

    public void setContentView(View p0) {
        this.initializeViewTreeOwners();
        Window var1 = this.getWindow();
        View var2 = var1.getDecorView();
        this.mReportFullyDrawnExecutor.viewCreated(var2);
        super.setContentView(p0);
        return;
    }

    public void setContentView(View p0, ViewGroup$LayoutParams p1) {
        this.initializeViewTreeOwners();
        Window var1 = this.getWindow();
        View var2 = var1.getDecorView();
        this.mReportFullyDrawnExecutor.viewCreated(var2);
        super.setContentView(p0, p1);
        return;
    }

    @Deprecated
    public void startActivityForResult(Intent p0, int p1) {
        super.startActivityForResult(p0, p1);
        return;
    }

    @Deprecated
    public void startActivityForResult(Intent p0, int p1, Bundle p2) {
        super.startActivityForResult(p0, p1, p2);
        return;
    }

    @Deprecated
    public void startIntentSenderForResult(IntentSender p0, int p1, Intent p2, int p3, int p4, int p5) {
        super.startIntentSenderForResult(p0, p1, p2, p3, p4, p5);
        return;
    }

    @Deprecated
    public void startIntentSenderForResult(IntentSender p0, int p1, Intent p2, int p3, int p4, int p5, Bundle p6) {
        super.startIntentSenderForResult(p0, p1, p2, p3, p4, p5, p6);
        return;
    }
}
