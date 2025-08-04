package defpackage;

import android.app.Activity;
import android.app.Fragment;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.ViewGroup;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class qxa extends Fragment implements fc7, hc7 {
    public final gc7 a = new gc7(false);

    public qxa() {
        setRetainInstance(true);
        setHasOptionsMenu(true);
    }

    @Override // defpackage.fc7
    public final void A(String str, Intent intent, int i, Bundle bundle) {
        g(i, str);
        startActivityForResult(intent, i, bundle);
    }

    @Override // defpackage.fc7
    public final void B(int i, String str) {
        g(i, str);
    }

    @Override // defpackage.fc7
    public final void F(String str, String[] strArr, int i) {
        x87.f0(this, str, strArr, i);
    }

    @Override // defpackage.fc7
    public final void I(Activity activity) {
        x87.e0(this, activity, this);
    }

    @Override // defpackage.fc7
    public final List V() {
        return o23.s0(this.a.j.values());
    }

    @Override // defpackage.fc7
    public final Activity a() {
        return this.a.b;
    }

    @Override // defpackage.hc7
    /* renamed from: c */
    public final gc7 getP1() {
        return this.a;
    }

    public final void e() {
        x87.a0(this);
    }

    @Override // defpackage.fc7
    public final void f(String str) {
        x87.h0(this, str);
    }

    public final void g(int i, String str) {
        getP1().h.put(i, str);
    }

    @Override // defpackage.hc7
    public final void j(String str, String[] strArr, int i) {
        x87.f0(this, str, strArr, i);
    }

    @Override // defpackage.fc7
    public final void k(String str, IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) {
        le leVar = new le(this, intentSender, i, intent, i2, i3, i4, bundle, 1);
        g(i, str);
        leVar.invoke();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        x87.l0(this, activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        ic7.a.remove(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        x87.m0(this, activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPreDestroyed(Activity activity) {
        if (getP1().b != activity || activity.isChangingConfigurations()) {
            return;
        }
        e();
    }

    @Override // android.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        x87.X(this, i, i2, intent);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        x87.n0(this, activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        x87.o0(this, activity, bundle);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        x87.p0(this, activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        x87.q0(this, activity);
    }

    @Override // android.app.Fragment
    public final void onAttach(Activity activity) {
        super.onAttach(activity);
        x87.Y(this, activity);
    }

    @Override // android.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        x87.Z(this, bundle);
    }

    @Override // android.app.Fragment
    public final void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        super.onCreateOptionsMenu(menu, menuInflater);
        Iterator it = x87.R(this).iterator();
        while (it.hasNext()) {
            ((f8) it.next()).v(menu, menuInflater);
        }
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        x87.a0(this);
    }

    @Override // android.app.Fragment
    public final void onDetach() {
        super.onDetach();
        getP1().e = false;
        Activity activity = getP1().b;
        if (activity != null) {
            x87.E(this, activity.isChangingConfigurations());
        }
    }

    @Override // android.app.Fragment
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        return x87.b0(this, menuItem, new pxa(this, 0, menuItem));
    }

    @Override // android.app.Fragment
    public final void onPrepareOptionsMenu(Menu menu) {
        super.onPrepareOptionsMenu(menu);
        Iterator it = x87.R(this).iterator();
        while (it.hasNext()) {
            ((f8) it.next()).x(menu);
        }
    }

    @Override // android.app.Fragment
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        x87.c0(this, i, strArr, iArr);
    }

    @Override // android.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        x87.d0(this, bundle);
    }

    @Override // android.app.Fragment
    public final boolean shouldShowRequestPermissionRationale(String str) {
        Boolean boolValueOf;
        pxa pxaVar = new pxa(this, 1, str);
        Iterator it = x87.R(this).iterator();
        while (it.hasNext()) {
            Iterator it2 = ((f8) it.next()).a.iterator();
            while (true) {
                u1 u1Var = (u1) it2;
                if (!u1Var.hasNext()) {
                    boolValueOf = null;
                    break;
                }
                vgc vgcVar = (vgc) u1Var.next();
                if (vgcVar.a.didRequestPermission(str)) {
                    boolValueOf = Boolean.valueOf(vgcVar.a.shouldShowRequestPermissionRationale(str));
                    break;
                }
            }
            if (boolValueOf != null) {
                return boolValueOf.booleanValue();
            }
        }
        return ((Boolean) pxaVar.invoke()).booleanValue();
    }

    @Override // defpackage.fc7
    public final f8 w(ViewGroup viewGroup, Bundle bundle) {
        return x87.Q(this, viewGroup, bundle, this);
    }

    @Override // android.app.Fragment
    public final void onAttach(Context context) {
        super.onAttach(context);
        x87.Y(this, context);
    }
}
