package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import one.me.sdk.arch.Widget;

/* loaded from: classes.dex */
public abstract class rr3 {
    private static final String KEY_ARGS = "Controller.args";
    private static final String KEY_CHILD_ROUTERS = "Controller.childRouters";
    private static final String KEY_CLASS_NAME = "Controller.className";
    private static final String KEY_INSTANCE_ID = "Controller.instanceId";
    private static final String KEY_NEEDS_ATTACH = "Controller.needsAttach";
    private static final String KEY_OVERRIDDEN_POP_HANDLER = "Controller.overriddenPopHandler";
    private static final String KEY_OVERRIDDEN_PUSH_HANDLER = "Controller.overriddenPushHandler";
    private static final String KEY_REQUESTED_PERMISSIONS = "Controller.requestedPermissions";
    private static final String KEY_RETAIN_VIEW_MODE = "Controller.retainViewMode";
    private static final String KEY_SAVED_STATE = "Controller.savedState";
    private static final String KEY_TARGET_INSTANCE_ID = "Controller.target.instanceId";
    private static final String KEY_VIEW_STATE = "Controller.viewState";
    static final String KEY_VIEW_STATE_BUNDLE = "Controller.viewState.bundle";
    private static final String KEY_VIEW_STATE_HIERARCHY = "Controller.viewState.hierarchy";
    private final Bundle args;
    private boolean attached;
    private boolean attachedToUnownedParent;
    private boolean awaitingParentAttach;
    private boolean destroyed;
    private WeakReference<View> destroyedView;
    private boolean hasOptionsMenu;
    private boolean hasSavedViewState;
    String instanceId;
    boolean isBeingDestroyed;
    private boolean isContextAvailable;
    boolean isDetachFrozen;
    private boolean isPerformingExitTransition;
    public final nc7 lifecycleOwner;
    private boolean needsAttach;
    final ww9 onBackPressedCallback;
    boolean onBackPressedDispatcherEnabled;
    private boolean optionsMenuHidden;
    private wr3 overriddenPopHandler;
    private wr3 overriddenPushHandler;
    private rr3 parentController;
    sgc router;
    private Bundle savedInstanceState;
    private String targetInstanceId;
    View view;
    private l9f viewAttachHandler;
    boolean viewIsAttached;
    Bundle viewState;
    boolean viewWasDetached;
    private qr3 retainViewMode = qr3.a;
    private final List<as3> childRouters = new ArrayList();
    private final List<pr3> lifecycleListeners = new ArrayList();
    private final ArrayList<String> requestedPermissions = new ArrayList<>();
    private final ArrayList<tgc> onRouterSetListeners = new ArrayList<>();

    public rr3(Bundle bundle) throws SecurityException {
        Constructor<?> constructor;
        Widget widget = (Widget) this;
        this.onBackPressedCallback = new or3(widget, 0);
        this.lifecycleOwner = new iu1(widget);
        this.args = bundle == null ? new Bundle(getClass().getClassLoader()) : bundle;
        this.instanceId = UUID.randomUUID().toString();
        Constructor<?>[] constructors = getClass().getConstructors();
        if (Z(constructors) == null) {
            int length = constructors.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    constructor = null;
                    break;
                }
                constructor = constructors[i];
                if (constructor.getParameterTypes().length == 0) {
                    break;
                } else {
                    i++;
                }
            }
            if (constructor == null) {
                throw new RuntimeException(getClass() + " does not have a constructor that takes a Bundle argument or a default constructor. Controllers must have one of these in order to restore their states.");
            }
        }
        xha xhaVar = new xha();
        xhaVar.o = Bundle.EMPTY;
        addLifecycleListener(new vha(xhaVar, widget));
    }

    public static Constructor Z(Constructor[] constructorArr) {
        for (Constructor constructor : constructorArr) {
            if (constructor.getParameterTypes().length == 1 && constructor.getParameterTypes()[0] == Bundle.class) {
                return constructor;
            }
        }
        return null;
    }

    public static rr3 newInstance(Bundle bundle) throws SecurityException {
        Constructor<?> constructor;
        rr3 rr3Var;
        String string = bundle.getString(KEY_CLASS_NAME);
        Class clsL = udd.l(string, false);
        Constructor<?>[] constructors = clsL.getConstructors();
        Constructor constructorZ = Z(constructors);
        Bundle bundle2 = bundle.getBundle(KEY_ARGS);
        if (bundle2 != null) {
            bundle2.setClassLoader(clsL.getClassLoader());
        }
        try {
            if (constructorZ != null) {
                rr3Var = (rr3) constructorZ.newInstance(bundle2);
            } else {
                int length = constructors.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        constructor = null;
                        break;
                    }
                    constructor = constructors[i];
                    if (constructor.getParameterTypes().length == 0) {
                        break;
                    }
                    i++;
                }
                rr3Var = (rr3) constructor.newInstance(null);
                if (bundle2 != null) {
                    rr3Var.args.putAll(bundle2);
                }
            }
            rr3Var.getClass();
            Bundle bundle3 = bundle.getBundle(KEY_VIEW_STATE);
            rr3Var.viewState = bundle3;
            if (bundle3 != null) {
                bundle3.setClassLoader(rr3Var.getClass().getClassLoader());
            }
            rr3Var.instanceId = bundle.getString(KEY_INSTANCE_ID);
            rr3Var.targetInstanceId = bundle.getString(KEY_TARGET_INSTANCE_ID);
            rr3Var.requestedPermissions.addAll(bundle.getStringArrayList(KEY_REQUESTED_PERMISSIONS));
            Bundle bundle4 = bundle.getBundle(KEY_OVERRIDDEN_PUSH_HANDLER);
            HashMap map = wr3.c;
            rr3Var.overriddenPushHandler = swb.s(bundle4);
            rr3Var.overriddenPopHandler = swb.s(bundle.getBundle(KEY_OVERRIDDEN_POP_HANDLER));
            rr3Var.needsAttach = bundle.getBoolean(KEY_NEEDS_ATTACH);
            rr3Var.retainViewMode = qr3.values()[bundle.getInt(KEY_RETAIN_VIEW_MODE, 0)];
            for (Bundle bundle5 : bundle.getParcelableArrayList(KEY_CHILD_ROUTERS)) {
                as3 as3Var = new as3();
                if (as3Var.j == null) {
                    as3Var.j = rr3Var;
                    as3Var.Q(rr3Var.onBackPressedDispatcherEnabled);
                }
                as3Var.N(bundle5);
                rr3Var.childRouters.add(as3Var);
            }
            Bundle bundle6 = bundle.getBundle(KEY_SAVED_STATE);
            rr3Var.savedInstanceState = bundle6;
            if (bundle6 != null) {
                bundle6.setClassLoader(rr3Var.getClass().getClassLoader());
            }
            rr3Var.a0();
            return rr3Var;
        } catch (Exception e) {
            StringBuilder sbM = hr1.m("An exception occurred while creating a new instance of ", string, ". ");
            sbM.append(e.getMessage());
            throw new RuntimeException(sbM.toString(), e);
        }
    }

    private void removeViewReference(Context context) {
        View view = this.view;
        if (view != null) {
            if (context == null) {
                context = view.getContext();
            }
            if (!this.isBeingDestroyed && !this.hasSavedViewState) {
                c0(this.view);
            }
            Iterator it = new ArrayList(this.lifecycleListeners).iterator();
            while (it.hasNext()) {
                ((pr3) it.next()).s(this, this.view);
            }
            onDestroyView(this.view);
            l9f l9fVar = this.viewAttachHandler;
            if (l9fVar != null) {
                View view2 = this.view;
                view2.removeOnAttachStateChangeListener(l9fVar);
                if (l9fVar.Y != null && (view2 instanceof ViewGroup)) {
                    l9f.a((ViewGroup) view2).removeOnAttachStateChangeListener(l9fVar.Y);
                    l9fVar.Y = null;
                }
            }
            this.viewAttachHandler = null;
            this.viewIsAttached = false;
            if (this.isBeingDestroyed) {
                this.destroyedView = new WeakReference<>(this.view);
            }
            this.view = null;
            Iterator it2 = new ArrayList(this.lifecycleListeners).iterator();
            while (it2.hasNext()) {
                ((pr3) it2.next()).l(this);
            }
            Iterator<as3> it3 = this.childRouters.iterator();
            while (it3.hasNext()) {
                it3.next().Z();
            }
        }
        if (this.isBeingDestroyed) {
            if (context == null) {
                context = getActivity();
            }
            if (this.isContextAvailable) {
                onContextUnavailable(context);
            }
            if (this.destroyed) {
                return;
            }
            Iterator it4 = new ArrayList(this.lifecycleListeners).iterator();
            while (it4.hasNext()) {
                ((pr3) it4.next()).r(this);
            }
            this.destroyed = true;
            onDestroy();
            this.parentController = null;
            Iterator it5 = new ArrayList(this.lifecycleListeners).iterator();
            while (it5.hasNext()) {
                ((pr3) it5.next()).k(this);
            }
        }
    }

    public final void Y(boolean z) {
        this.isBeingDestroyed = true;
        sgc sgcVar = this.router;
        if (sgcVar != null) {
            sgcVar.Y(this.instanceId);
        }
        Iterator<as3> it = this.childRouters.iterator();
        while (it.hasNext()) {
            it.next().c(false);
        }
        if (!this.attached) {
            removeViewReference(null);
        } else if (z) {
            detach(this.view, true, false);
        }
    }

    public final void a0() {
        Bundle bundle = this.savedInstanceState;
        if (bundle == null || this.router == null) {
            return;
        }
        onRestoreInstanceState(bundle);
        Iterator it = new ArrayList(this.lifecycleListeners).iterator();
        while (it.hasNext()) {
            ((pr3) it.next()).c(this, this.savedInstanceState);
        }
        this.savedInstanceState = null;
    }

    public final void activityDestroyed(Activity activity) {
        if (activity.isChangingConfigurations()) {
            detach(this.view, true, false);
        } else {
            Y(true);
        }
        onContextUnavailable(activity);
    }

    public final void activityPaused(Activity activity) {
        onActivityPaused(activity);
    }

    public final void activityResumed(Activity activity) {
        View view;
        boolean z = this.attached;
        if (!z && (view = this.view) != null && this.viewIsAttached) {
            attach(view);
        } else if (z) {
            this.needsAttach = false;
            this.hasSavedViewState = false;
        }
        onActivityResumed(activity);
    }

    public final void activityStarted(Activity activity) {
        l9f l9fVar = this.viewAttachHandler;
        if (l9fVar != null) {
            l9fVar.c = false;
            l9fVar.b();
        }
        onActivityStarted(activity);
    }

    public final void activityStopped(Activity activity) {
        boolean z = this.attached;
        l9f l9fVar = this.viewAttachHandler;
        if (l9fVar != null) {
            l9fVar.c = true;
            l9fVar.c(true);
        }
        if (z && activity.isChangingConfigurations()) {
            this.needsAttach = true;
        }
        onActivityStopped(activity);
    }

    public final void addLifecycleListener(pr3 pr3Var) {
        if (this.lifecycleListeners.contains(pr3Var)) {
            return;
        }
        this.lifecycleListeners.add(pr3Var);
    }

    public void attach(View view) {
        boolean z = this.router == null || view.getParent() != this.router.i;
        this.attachedToUnownedParent = z;
        if (z || this.isBeingDestroyed) {
            return;
        }
        rr3 rr3Var = this.parentController;
        if (rr3Var != null && !rr3Var.attached) {
            this.awaitingParentAttach = true;
            return;
        }
        this.awaitingParentAttach = false;
        this.hasSavedViewState = false;
        Iterator it = new ArrayList(this.lifecycleListeners).iterator();
        while (it.hasNext()) {
            ((pr3) it.next()).n(this, view);
        }
        this.attached = true;
        this.needsAttach = this.router.h;
        onAttach(view);
        if (this.hasOptionsMenu && !this.optionsMenuHidden) {
            this.router.o();
        }
        Iterator it2 = new ArrayList(this.lifecycleListeners).iterator();
        while (it2.hasNext()) {
            ((pr3) it2.next()).g(this);
        }
        for (as3 as3Var : this.childRouters) {
            Iterator it3 = as3Var.a.iterator();
            while (true) {
                u1 u1Var = (u1) it3;
                if (!u1Var.hasNext()) {
                    break;
                }
                rr3 rr3Var2 = ((vgc) u1Var.next()).a;
                if (rr3Var2.awaitingParentAttach) {
                    rr3Var2.attach(rr3Var2.view);
                }
            }
            if ((as3Var.j == null || as3Var.i == null) ? false : true) {
                as3Var.I();
            }
        }
    }

    public final void b0() {
        for (as3 as3Var : this.childRouters) {
            if (as3Var.j == null || as3Var.i == null) {
                View viewFindViewById = this.view.findViewById(as3Var.k);
                if (viewFindViewById instanceof ViewGroup) {
                    as3Var.b0(this, (ViewGroup) viewFindViewById);
                    as3Var.I();
                }
            }
        }
    }

    public final void c0(View view) {
        this.hasSavedViewState = true;
        this.viewState = new Bundle(getClass().getClassLoader());
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        view.saveHierarchyState(sparseArray);
        this.viewState.putSparseParcelableArray(KEY_VIEW_STATE_HIERARCHY, sparseArray);
        Bundle bundle = new Bundle(getClass().getClassLoader());
        onSaveViewState(view, bundle);
        this.viewState.putBundle(KEY_VIEW_STATE_BUNDLE, bundle);
        Iterator it = new ArrayList(this.lifecycleListeners).iterator();
        while (it.hasNext()) {
            ((pr3) it.next()).f(this);
        }
    }

    public final void changeEnded(wr3 wr3Var, xr3 xr3Var) {
        WeakReference<View> weakReference;
        if (!xr3Var.b) {
            this.isPerformingExitTransition = false;
            Iterator<as3> it = this.childRouters.iterator();
            while (it.hasNext()) {
                it.next().a0(false);
            }
        }
        onChangeEnded(wr3Var, xr3Var);
        Iterator it2 = new ArrayList(this.lifecycleListeners).iterator();
        while (it2.hasNext()) {
            ((pr3) it2.next()).a(this, wr3Var, xr3Var);
        }
        if (this.isBeingDestroyed && !this.viewIsAttached && !this.attached && (weakReference = this.destroyedView) != null) {
            View view = weakReference.get();
            if (this.router.i != null && view != null) {
                ViewParent parent = view.getParent();
                ViewGroup viewGroup = this.router.i;
                if (parent == viewGroup) {
                    viewGroup.removeView(view);
                }
            }
            this.destroyedView = null;
        }
        wr3Var.getClass();
    }

    public final void changeStarted(wr3 wr3Var, xr3 xr3Var) {
        if (!xr3Var.b) {
            this.isPerformingExitTransition = true;
            Iterator<as3> it = this.childRouters.iterator();
            while (it.hasNext()) {
                it.next().a0(true);
            }
        }
        onChangeStarted(wr3Var, xr3Var);
        Iterator it2 = new ArrayList(this.lifecycleListeners).iterator();
        while (it2.hasNext()) {
            ((pr3) it2.next()).b(this, wr3Var, xr3Var);
        }
    }

    public final void createOptionsMenu(Menu menu, MenuInflater menuInflater) {
        if (this.attached && this.hasOptionsMenu && !this.optionsMenuHidden) {
            onCreateOptionsMenu(menu, menuInflater);
        }
    }

    public final void destroy() {
        Y(false);
    }

    public void detach(View view, boolean z, boolean z2) {
        if (!this.attachedToUnownedParent) {
            Iterator<as3> it = this.childRouters.iterator();
            while (it.hasNext()) {
                it.next().F();
            }
        }
        boolean z3 = !z2 && (z || this.retainViewMode == qr3.a || this.isBeingDestroyed);
        if (this.attached) {
            if (this.awaitingParentAttach) {
                this.attached = false;
            } else {
                Iterator it2 = new ArrayList(this.lifecycleListeners).iterator();
                while (it2.hasNext()) {
                    ((pr3) it2.next()).t(this);
                }
                this.attached = false;
                onDetach(view);
                if (this.hasOptionsMenu && !this.optionsMenuHidden) {
                    this.router.o();
                }
                Iterator it3 = new ArrayList(this.lifecycleListeners).iterator();
                while (it3.hasNext()) {
                    ((pr3) it3.next()).m(this);
                }
            }
        }
        this.awaitingParentAttach = false;
        if (z3) {
            removeViewReference(view != null ? view.getContext() : null);
        }
    }

    public final boolean didRequestPermission(String str) {
        return this.requestedPermissions.contains(str);
    }

    public final void executeWithRouter(tgc tgcVar) {
        if (this.router != null) {
            tgcVar.a();
        } else {
            this.onRouterSetListeners.add(tgcVar);
        }
    }

    public final rr3 findController(String str) {
        if (this.instanceId.equals(str)) {
            return this;
        }
        Iterator<as3> it = this.childRouters.iterator();
        while (it.hasNext()) {
            rr3 rr3VarF = it.next().f(str);
            if (rr3VarF != null) {
                return rr3VarF;
            }
        }
        return null;
    }

    public final Activity getActivity() {
        sgc sgcVar = this.router;
        if (sgcVar != null) {
            return sgcVar.d();
        }
        return null;
    }

    public final Context getApplicationContext() {
        Activity activity = getActivity();
        if (activity != null) {
            return activity.getApplicationContext();
        }
        return null;
    }

    public Bundle getArgs() {
        return this.args;
    }

    public final sgc getChildRouter(ViewGroup viewGroup) {
        return getChildRouter(viewGroup, null);
    }

    public final List<sgc> getChildRouters() {
        ArrayList arrayList = new ArrayList(this.childRouters.size());
        arrayList.addAll(this.childRouters);
        return arrayList;
    }

    public final String getInstanceId() {
        return this.instanceId;
    }

    public final boolean getNeedsAttach() {
        return this.needsAttach;
    }

    public final ex9 getOnBackPressedDispatcher() {
        sgc sgcVar = this.router;
        if (sgcVar != null) {
            return sgcVar.h();
        }
        return null;
    }

    public wr3 getOverriddenPopHandler() {
        return this.overriddenPopHandler;
    }

    public final wr3 getOverriddenPushHandler() {
        return this.overriddenPushHandler;
    }

    public final rr3 getParentController() {
        return this.parentController;
    }

    public final Resources getResources() {
        Activity activity = getActivity();
        if (activity != null) {
            return activity.getResources();
        }
        return null;
    }

    public qr3 getRetainViewMode() {
        return this.retainViewMode;
    }

    public final sgc getRouter() {
        return this.router;
    }

    public final rr3 getTargetController() {
        if (this.targetInstanceId != null) {
            return this.router.i().f(this.targetInstanceId);
        }
        return null;
    }

    public final View getView() {
        return this.view;
    }

    @Deprecated
    public boolean handleBack() {
        ArrayList arrayList = new ArrayList();
        Iterator<as3> it = this.childRouters.iterator();
        while (it.hasNext()) {
            arrayList.addAll(it.next().e());
        }
        Collections.sort(arrayList, new yz(17));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            rr3 rr3Var = ((vgc) it2.next()).a;
            if (rr3Var.isAttached()) {
                sgc router = rr3Var.getRouter();
                router.getClass();
                ct0.i();
                if (router.m()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final View inflate(ViewGroup viewGroup) {
        View view = this.view;
        if (view != null && view.getParent() != null && this.view.getParent() != viewGroup) {
            View view2 = this.view;
            detach(view2, true, false);
            removeViewReference(view2.getContext());
        }
        if (this.view == null) {
            Iterator it = new ArrayList(this.lifecycleListeners).iterator();
            while (it.hasNext()) {
                ((pr3) it.next()).q(this);
            }
            Bundle bundle = this.viewState;
            View viewOnCreateView = onCreateView(LayoutInflater.from(viewGroup.getContext()), viewGroup, bundle == null ? null : bundle.getBundle(KEY_VIEW_STATE_BUNDLE));
            this.view = viewOnCreateView;
            if (viewOnCreateView == viewGroup) {
                throw new IllegalStateException("Controller's onCreateView method returned the parent ViewGroup. Perhaps you forgot to pass false for LayoutInflater.inflate's attachToRoot parameter?");
            }
            Iterator it2 = new ArrayList(this.lifecycleListeners).iterator();
            while (it2.hasNext()) {
                ((pr3) it2.next()).j(this, this.view);
            }
            View view3 = this.view;
            Bundle bundle2 = this.viewState;
            if (bundle2 != null) {
                view3.restoreHierarchyState(bundle2.getSparseParcelableArray(KEY_VIEW_STATE_HIERARCHY));
                Bundle bundle3 = this.viewState.getBundle(KEY_VIEW_STATE_BUNDLE);
                bundle3.setClassLoader(getClass().getClassLoader());
                onRestoreViewState(view3, bundle3);
                b0();
                Iterator it3 = new ArrayList(this.lifecycleListeners).iterator();
                while (it3.hasNext()) {
                    ((pr3) it3.next()).d(this);
                }
            }
            if (!this.isBeingDestroyed) {
                lv1 lv1Var = new lv1(1, this);
                l9f l9fVar = new l9f();
                l9fVar.a = false;
                l9fVar.b = false;
                l9fVar.c = false;
                l9fVar.o = 1;
                l9fVar.X = lv1Var;
                this.viewAttachHandler = l9fVar;
                this.view.addOnAttachStateChangeListener(l9fVar);
            }
        } else {
            b0();
        }
        return this.view;
    }

    public final boolean isAttached() {
        return this.attached;
    }

    public final boolean isBeingDestroyed() {
        return this.isBeingDestroyed;
    }

    public final boolean isDestroyed() {
        return this.destroyed;
    }

    public abstract void onActivityPaused(Activity activity);

    public void onActivityResult(int i, int i2, Intent intent) {
    }

    public abstract void onActivityResumed(Activity activity);

    public void onActivityStarted(Activity activity) {
    }

    public void onActivityStopped(Activity activity) {
    }

    public void onAttach(View view) {
    }

    public void onChangeEnded(wr3 wr3Var, xr3 xr3Var) {
    }

    public abstract void onChangeStarted(wr3 wr3Var, xr3 xr3Var);

    public void onContextAvailable(Context context) {
    }

    public void onContextUnavailable() {
    }

    public void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
    }

    public abstract View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle);

    public void onDestroy() {
    }

    public void onDestroyView(View view) {
    }

    public void onDetach(View view) {
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        return false;
    }

    public void onPrepareOptionsMenu(Menu menu) {
    }

    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
    }

    public void onRestoreInstanceState(Bundle bundle) {
    }

    public void onRestoreViewState(View view, Bundle bundle) {
    }

    public void onSaveInstanceState(Bundle bundle) {
    }

    public void onSaveViewState(View view, Bundle bundle) {
    }

    public final boolean optionsItemSelected(MenuItem menuItem) {
        return this.attached && this.hasOptionsMenu && !this.optionsMenuHidden && onOptionsItemSelected(menuItem);
    }

    public void overridePopHandler(wr3 wr3Var) {
        this.overriddenPopHandler = wr3Var;
    }

    public void overridePushHandler(wr3 wr3Var) {
        this.overriddenPushHandler = wr3Var;
    }

    public final void prepareForHostDetach() {
        this.needsAttach = this.needsAttach || this.attached;
        Iterator<as3> it = this.childRouters.iterator();
        while (it.hasNext()) {
            it.next().F();
        }
    }

    public final void prepareOptionsMenu(Menu menu) {
        if (this.attached && this.hasOptionsMenu && !this.optionsMenuHidden) {
            onPrepareOptionsMenu(menu);
        }
    }

    public final void registerForActivityResult(final int i) {
        executeWithRouter(new tgc() { // from class: kr3
            @Override // defpackage.tgc
            public final void a() {
                rr3 rr3Var = this.a;
                rr3Var.router.J(i, rr3Var.instanceId);
            }
        });
    }

    public final void removeChildRouter(sgc sgcVar) {
        if ((sgcVar instanceof as3) && this.childRouters.remove(sgcVar)) {
            sgcVar.c(true);
        }
    }

    public final void removeLifecycleListener(pr3 pr3Var) {
        this.lifecycleListeners.remove(pr3Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void requestPermissions(String[] strArr, int i) {
        this.requestedPermissions.addAll(Arrays.asList(strArr));
        executeWithRouter(new lr3(this, strArr, i, 1));
    }

    public final void requestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.requestedPermissions.removeAll(Arrays.asList(strArr));
        onRequestPermissionsResult(i, strArr, iArr);
    }

    public final Bundle saveInstanceState() {
        View view;
        if (!this.hasSavedViewState && (view = this.view) != null) {
            c0(view);
        }
        Bundle bundle = new Bundle();
        bundle.putString(KEY_CLASS_NAME, getClass().getName());
        bundle.putBundle(KEY_VIEW_STATE, this.viewState);
        bundle.putBundle(KEY_ARGS, this.args);
        bundle.putString(KEY_INSTANCE_ID, this.instanceId);
        bundle.putString(KEY_TARGET_INSTANCE_ID, this.targetInstanceId);
        bundle.putStringArrayList(KEY_REQUESTED_PERMISSIONS, this.requestedPermissions);
        bundle.putBoolean(KEY_NEEDS_ATTACH, this.needsAttach || this.attached);
        bundle.putInt(KEY_RETAIN_VIEW_MODE, this.retainViewMode.ordinal());
        wr3 wr3Var = this.overriddenPushHandler;
        if (wr3Var != null) {
            bundle.putBundle(KEY_OVERRIDDEN_PUSH_HANDLER, wr3Var.j());
        }
        wr3 wr3Var2 = this.overriddenPopHandler;
        if (wr3Var2 != null) {
            bundle.putBundle(KEY_OVERRIDDEN_POP_HANDLER, wr3Var2.j());
        }
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(this.childRouters.size());
        for (as3 as3Var : this.childRouters) {
            Bundle bundle2 = new Bundle();
            as3Var.O(bundle2);
            arrayList.add(bundle2);
        }
        bundle.putParcelableArrayList(KEY_CHILD_ROUTERS, arrayList);
        Bundle bundle3 = new Bundle(getClass().getClassLoader());
        onSaveInstanceState(bundle3);
        Iterator it = new ArrayList(this.lifecycleListeners).iterator();
        while (it.hasNext()) {
            ((pr3) it.next()).e(this, bundle3);
        }
        bundle.putBundle(KEY_SAVED_STATE, bundle3);
        return bundle;
    }

    public final void setDetachFrozen(boolean z) {
        if (this.isDetachFrozen != z) {
            this.isDetachFrozen = z;
            boolean z2 = (z || this.view == null || !this.viewWasDetached) ? false : true;
            for (as3 as3Var : this.childRouters) {
                if (z2) {
                    as3Var.F();
                }
                as3Var.a0(z);
            }
            if (z2) {
                View view = this.view;
                detach(view, false, false);
                if (this.view == null) {
                    ViewParent parent = view.getParent();
                    ViewGroup viewGroup = this.router.i;
                    if (parent == viewGroup) {
                        viewGroup.removeView(view);
                    }
                }
            }
        }
    }

    public final void setHasOptionsMenu(boolean z) {
        boolean z2 = (!this.attached || this.optionsMenuHidden || this.hasOptionsMenu == z) ? false : true;
        this.hasOptionsMenu = z;
        if (z2) {
            this.router.o();
        }
    }

    public final void setNeedsAttach(boolean z) {
        this.needsAttach = z;
    }

    public final void setOptionsMenuHidden(boolean z) {
        boolean z2 = this.attached && this.hasOptionsMenu && this.optionsMenuHidden != z;
        this.optionsMenuHidden = z;
        if (z2) {
            this.router.o();
        }
    }

    public final void setParentController(rr3 rr3Var) {
        this.parentController = rr3Var;
    }

    public void setRetainViewMode(qr3 qr3Var) {
        qr3 qr3Var2 = qr3.a;
        if (qr3Var == null) {
            qr3Var = qr3Var2;
        }
        this.retainViewMode = qr3Var;
        if (qr3Var != qr3Var2 || this.attached) {
            return;
        }
        removeViewReference(null);
    }

    public final void setRouter(sgc sgcVar) {
        if (this.router == sgcVar) {
            a0();
            return;
        }
        this.router = sgcVar;
        a0();
        Iterator<tgc> it = this.onRouterSetListeners.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
        this.onRouterSetListeners.clear();
    }

    public void setTargetController(rr3 rr3Var) {
        if (this.targetInstanceId != null) {
            throw new RuntimeException("Target controller already set. A controller's target may only be set once.");
        }
        this.targetInstanceId = rr3Var != null ? rr3Var.getInstanceId() : null;
    }

    public boolean shouldShowRequestPermissionRationale(String str) {
        return getActivity().shouldShowRequestPermissionRationale(str);
    }

    public final void startActivity(final Intent intent) {
        executeWithRouter(new tgc() { // from class: nr3
            @Override // defpackage.tgc
            public final void a() {
                this.a.router.T(intent);
            }
        });
    }

    public final void startActivityForResult(Intent intent, int i) {
        executeWithRouter(new lr3(this, intent, i, 0));
    }

    public final void startIntentSenderForResult(IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) throws IntentSender.SendIntentException {
        this.router.W(this.instanceId, intentSender, i, intent, i2, i3, i4, bundle);
    }

    public final sgc getChildRouter(ViewGroup viewGroup, String str) {
        return getChildRouter(viewGroup, str, true);
    }

    public final void onContextAvailable() {
        Activity activityD = this.router.d();
        if (activityD != null && !this.isContextAvailable) {
            Iterator it = new ArrayList(this.lifecycleListeners).iterator();
            while (it.hasNext()) {
                ((pr3) it.next()).o(this);
            }
            boolean z = this.router.f;
            this.onBackPressedDispatcherEnabled = z;
            if (z) {
                if (!(activityD instanceof e83)) {
                    throw new IllegalStateException("Host activities must extend ComponentActivity when enabling OnBackPressedDispatcher support.");
                }
                getOnBackPressedDispatcher().b(this.onBackPressedCallback);
            }
            this.isContextAvailable = true;
            onContextAvailable(activityD);
            Iterator it2 = new ArrayList(this.lifecycleListeners).iterator();
            while (it2.hasNext()) {
                ((pr3) it2.next()).h(this);
            }
        }
        Iterator<as3> it3 = this.childRouters.iterator();
        while (it3.hasNext()) {
            it3.next().u();
        }
    }

    public final void onContextUnavailable(Context context) {
        for (as3 as3Var : this.childRouters) {
            Iterator it = as3Var.a.iterator();
            while (true) {
                u1 u1Var = (u1) it;
                if (!u1Var.hasNext()) {
                    break;
                } else {
                    ((vgc) u1Var.next()).a.onContextUnavailable(context);
                }
            }
            Iterator it2 = as3Var.d.iterator();
            while (it2.hasNext()) {
                ((rr3) it2.next()).onContextUnavailable(context);
            }
        }
        if (this.isContextAvailable) {
            Iterator it3 = new ArrayList(this.lifecycleListeners).iterator();
            while (it3.hasNext()) {
                ((pr3) it3.next()).p(this);
            }
            this.isContextAvailable = false;
            onContextUnavailable();
            if (this.onBackPressedDispatcherEnabled) {
                this.onBackPressedCallback.e();
            }
            Iterator it4 = new ArrayList(this.lifecycleListeners).iterator();
            while (it4.hasNext()) {
                ((pr3) it4.next()).i(this);
            }
        }
    }

    public final void startActivityForResult(final Intent intent, final int i, final Bundle bundle) {
        executeWithRouter(new tgc() { // from class: mr3
            @Override // defpackage.tgc
            public final void a() {
                rr3 rr3Var = this.a;
                rr3Var.router.V(rr3Var.instanceId, intent, i, bundle);
            }
        });
    }

    public final sgc getChildRouter(ViewGroup viewGroup, String str, boolean z) {
        return getChildRouter(viewGroup, str, z, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final defpackage.sgc getChildRouter(android.view.ViewGroup r5, java.lang.String r6, boolean r7, boolean r8) {
        /*
            r4 = this;
            int r0 = r5.getId()
            r1 = -1
            if (r0 == r1) goto L85
            java.util.List<as3> r1 = r4.childRouters
            java.util.Iterator r1 = r1.iterator()
        Ld:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L43
            java.lang.Object r2 = r1.next()
            as3 r2 = (defpackage.as3) r2
            boolean r3 = r2.n
            if (r3 != 0) goto L36
            android.view.ViewGroup r3 = r2.i
            if (r3 != 0) goto L36
            java.lang.String r3 = r2.l
            if (r3 == 0) goto L2e
            boolean r3 = r3.equals(r6)
            if (r3 == 0) goto L36
            r2.k = r0
            goto L44
        L2e:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "Host ID can't be variable with a null tag"
            r4.<init>(r5)
            throw r4
        L36:
            int r3 = r2.k
            if (r3 != r0) goto Ld
            java.lang.String r3 = r2.l
            boolean r3 = android.text.TextUtils.equals(r6, r3)
            if (r3 == 0) goto Ld
            goto L44
        L43:
            r2 = 0
        L44:
            if (r2 != 0) goto L75
            if (r7 == 0) goto L84
            as3 r2 = new as3
            int r7 = r5.getId()
            r2.<init>()
            if (r8 != 0) goto L5e
            if (r6 == 0) goto L56
            goto L5e
        L56:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "ControllerHostedRouter can't be created without a tag if not bounded to its container"
            r4.<init>(r5)
            throw r4
        L5e:
            r2.k = r7
            r2.l = r6
            r2.n = r8
            r2.b0(r4, r5)
            java.util.List<as3> r5 = r4.childRouters
            r5.add(r2)
            boolean r4 = r4.isPerformingExitTransition
            if (r4 == 0) goto L84
            r4 = 1
            r2.a0(r4)
            goto L84
        L75:
            rr3 r6 = r2.j
            if (r6 == 0) goto L7e
            android.view.ViewGroup r6 = r2.i
            if (r6 == 0) goto L7e
            goto L84
        L7e:
            r2.b0(r4, r5)
            r2.I()
        L84:
            return r2
        L85:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "You must set an id on your container."
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rr3.getChildRouter(android.view.ViewGroup, java.lang.String, boolean, boolean):sgc");
    }
}
