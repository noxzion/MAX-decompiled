package androidx.fragment.app;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.strictmode.GetTargetFragmentRequestCodeUsageViolation;
import androidx.fragment.app.strictmode.GetTargetFragmentUsageViolation;
import androidx.fragment.app.strictmode.SetRetainInstanceUsageViolation;
import androidx.fragment.app.strictmode.SetTargetFragmentUsageViolation;
import androidx.fragment.app.strictmode.SetUserVisibleHintViolation;
import defpackage.alc;
import defpackage.bbf;
import defpackage.by5;
import defpackage.cbf;
import defpackage.cx5;
import defpackage.cy5;
import defpackage.dx5;
import defpackage.ek8;
import defpackage.ete;
import defpackage.ex5;
import defpackage.frb;
import defpackage.fy5;
import defpackage.gp0;
import defpackage.hr1;
import defpackage.hx5;
import defpackage.le6;
import defpackage.me4;
import defpackage.mm;
import defpackage.nc7;
import defpackage.ob7;
import defpackage.oc4;
import defpackage.pb9;
import defpackage.pc7;
import defpackage.qx5;
import defpackage.re;
import defpackage.ud;
import defpackage.vb9;
import defpackage.vx5;
import defpackage.xie;
import defpackage.yaf;
import defpackage.zaf;
import defpackage.zkc;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public abstract class a implements ComponentCallbacks, View.OnCreateContextMenuListener, nc7, cbf, le6, zkc {
    public static final Object o1 = new Object();
    public boolean A0;
    public boolean B0;
    public boolean C0;
    public boolean D0;
    public boolean E0;
    public boolean F0;
    public boolean G0;
    public boolean H0;
    public int I0;
    public c J0;
    public hx5 K0;
    public a M0;
    public int N0;
    public int O0;
    public String P0;
    public boolean Q0;
    public boolean R0;
    public boolean S0;
    public boolean T0;
    public boolean U0;
    public boolean W0;
    public Boolean X;
    public ViewGroup X0;
    public View Y0;
    public Bundle Z;
    public boolean Z0;
    public Bundle b;
    public ex5 b1;
    public SparseArray c;
    public boolean c1;
    public LayoutInflater d1;
    public boolean e1;
    public String f1;
    public ob7 g1;
    public pc7 h1;
    public fy5 i1;
    public final vb9 j1;
    public alc k1;
    public ud l1;
    public final ArrayList m1;
    public final cx5 n1;
    public Bundle o;
    public a w0;
    public int y0;
    public int a = -1;
    public String Y = UUID.randomUUID().toString();
    public String x0 = null;
    public Boolean z0 = null;
    public vx5 L0 = new vx5();
    public boolean V0 = true;
    public boolean a1 = true;

    public a() {
        new re(24, this);
        this.g1 = ob7.X;
        this.j1 = new vb9();
        new AtomicInteger();
        this.m1 = new ArrayList();
        this.n1 = new cx5(this);
        n0();
    }

    public void A0() {
        this.W0 = true;
    }

    public void C0() {
        this.W0 = true;
    }

    public LayoutInflater D0(Bundle bundle) {
        hx5 hx5Var = this.K0;
        if (hx5Var == null) {
            throw new IllegalStateException("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
        }
        b bVar = hx5Var.E0;
        LayoutInflater layoutInflaterCloneInContext = bVar.getLayoutInflater().cloneInContext(bVar);
        layoutInflaterCloneInContext.setFactory2(this.L0.f);
        return layoutInflaterCloneInContext;
    }

    public void E0(boolean z) {
    }

    public void F0(Activity activity, AttributeSet attributeSet, Bundle bundle) {
        this.W0 = true;
    }

    public final void G0(AttributeSet attributeSet, Bundle bundle) {
        this.W0 = true;
        hx5 hx5Var = this.K0;
        Activity activity = hx5Var == null ? null : hx5Var.A0;
        if (activity != null) {
            this.W0 = false;
            F0(activity, attributeSet, bundle);
        }
    }

    public boolean H0(MenuItem menuItem) {
        return false;
    }

    public void I0() {
        this.W0 = true;
    }

    public void J0(Menu menu) {
    }

    public void K0(int i, String[] strArr, int[] iArr) {
    }

    public void L0() {
        this.W0 = true;
    }

    public void M0(Bundle bundle) {
    }

    public void N0() {
        this.W0 = true;
    }

    public void O0() {
        this.W0 = true;
    }

    public void P0(View view, Bundle bundle) {
    }

    public void Q0(Bundle bundle) {
        this.W0 = true;
    }

    @Override // defpackage.nc7
    public final pc7 R() {
        return this.h1;
    }

    public void R0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.L0.S();
        this.H0 = true;
        this.i1 = new fy5(this, v(), new oc4(23, this));
        View viewY0 = y0(layoutInflater, viewGroup, bundle);
        this.Y0 = viewY0;
        if (viewY0 == null) {
            if (this.i1.X != null) {
                throw new IllegalStateException("Called getViewLifecycleOwner() but onCreateView() returned null");
            }
            this.i1 = null;
            return;
        }
        this.i1.b();
        if (Log.isLoggable("FragmentManager", 3)) {
            Objects.toString(this.Y0);
            toString();
        }
        xie.G(this.Y0, this.i1);
        this.Y0.setTag(frb.view_tree_view_model_store_owner, this.i1);
        ete.X(this.Y0, this.i1);
        this.j1.k(this.i1);
    }

    public final LayoutInflater S0() {
        LayoutInflater layoutInflaterD0 = D0(null);
        this.d1 = layoutInflaterD0;
        return layoutInflaterD0;
    }

    public final b T0() {
        b bVarC0 = c0();
        if (bVarC0 != null) {
            return bVarC0;
        }
        throw new IllegalStateException(me4.h("Fragment ", this, " not attached to an activity."));
    }

    public final Bundle U0() {
        Bundle bundle = this.Z;
        if (bundle != null) {
            return bundle;
        }
        throw new IllegalStateException(me4.h("Fragment ", this, " does not have any arguments."));
    }

    public final Context V0() {
        Context contextE0 = e0();
        if (contextE0 != null) {
            return contextE0;
        }
        throw new IllegalStateException(me4.h("Fragment ", this, " not attached to a context."));
    }

    public final View W0() {
        View viewL0 = l0();
        if (viewL0 != null) {
            return viewL0;
        }
        throw new IllegalStateException(me4.h("Fragment ", this, " did not return a View from onCreateView() or this was called before onCreateView()."));
    }

    public final void X0(int i, int i2, int i3, int i4) {
        if (this.b1 == null && i == 0 && i2 == 0 && i3 == 0 && i4 == 0) {
            return;
        }
        b0().b = i;
        b0().c = i2;
        b0().d = i3;
        b0().e = i4;
    }

    public void Y0(Bundle bundle) {
        c cVar = this.J0;
        if (cVar != null) {
            if (cVar == null ? false : cVar.Q()) {
                throw new IllegalStateException("Fragment already added and state has been saved");
            }
        }
        this.Z = bundle;
    }

    public ek8 Z() {
        return new dx5(this);
    }

    public final void Z0(boolean z) {
        if (!this.U0) {
            this.U0 = true;
            if (!p0() || q0()) {
                return;
            }
            this.K0.E0.invalidateOptionsMenu();
        }
    }

    public void a0(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.print(str);
        printWriter.print("mFragmentId=#");
        printWriter.print(Integer.toHexString(this.N0));
        printWriter.print(" mContainerId=#");
        printWriter.print(Integer.toHexString(this.O0));
        printWriter.print(" mTag=");
        printWriter.println(this.P0);
        printWriter.print(str);
        printWriter.print("mState=");
        printWriter.print(this.a);
        printWriter.print(" mWho=");
        printWriter.print(this.Y);
        printWriter.print(" mBackStackNesting=");
        printWriter.println(this.I0);
        printWriter.print(str);
        printWriter.print("mAdded=");
        printWriter.print(this.A0);
        printWriter.print(" mRemoving=");
        printWriter.print(this.B0);
        printWriter.print(" mFromLayout=");
        printWriter.print(this.D0);
        printWriter.print(" mInLayout=");
        printWriter.println(this.E0);
        printWriter.print(str);
        printWriter.print("mHidden=");
        printWriter.print(this.Q0);
        printWriter.print(" mDetached=");
        printWriter.print(this.R0);
        printWriter.print(" mMenuVisible=");
        printWriter.print(this.V0);
        printWriter.print(" mHasMenu=");
        printWriter.println(this.U0);
        printWriter.print(str);
        printWriter.print("mRetainInstance=");
        printWriter.print(this.S0);
        printWriter.print(" mUserVisibleHint=");
        printWriter.println(this.a1);
        if (this.J0 != null) {
            printWriter.print(str);
            printWriter.print("mFragmentManager=");
            printWriter.println(this.J0);
        }
        if (this.K0 != null) {
            printWriter.print(str);
            printWriter.print("mHost=");
            printWriter.println(this.K0);
        }
        if (this.M0 != null) {
            printWriter.print(str);
            printWriter.print("mParentFragment=");
            printWriter.println(this.M0);
        }
        if (this.Z != null) {
            printWriter.print(str);
            printWriter.print("mArguments=");
            printWriter.println(this.Z);
        }
        if (this.b != null) {
            printWriter.print(str);
            printWriter.print("mSavedFragmentState=");
            printWriter.println(this.b);
        }
        if (this.c != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewState=");
            printWriter.println(this.c);
        }
        if (this.o != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewRegistryState=");
            printWriter.println(this.o);
        }
        a aVarJ0 = j0(false);
        if (aVarJ0 != null) {
            printWriter.print(str);
            printWriter.print("mTarget=");
            printWriter.print(aVarJ0);
            printWriter.print(" mTargetRequestCode=");
            printWriter.println(this.y0);
        }
        printWriter.print(str);
        printWriter.print("mPopDirection=");
        ex5 ex5Var = this.b1;
        printWriter.println(ex5Var == null ? false : ex5Var.a);
        ex5 ex5Var2 = this.b1;
        if ((ex5Var2 == null ? 0 : ex5Var2.b) != 0) {
            printWriter.print(str);
            printWriter.print("getEnterAnim=");
            ex5 ex5Var3 = this.b1;
            printWriter.println(ex5Var3 == null ? 0 : ex5Var3.b);
        }
        ex5 ex5Var4 = this.b1;
        if ((ex5Var4 == null ? 0 : ex5Var4.c) != 0) {
            printWriter.print(str);
            printWriter.print("getExitAnim=");
            ex5 ex5Var5 = this.b1;
            printWriter.println(ex5Var5 == null ? 0 : ex5Var5.c);
        }
        ex5 ex5Var6 = this.b1;
        if ((ex5Var6 == null ? 0 : ex5Var6.d) != 0) {
            printWriter.print(str);
            printWriter.print("getPopEnterAnim=");
            ex5 ex5Var7 = this.b1;
            printWriter.println(ex5Var7 == null ? 0 : ex5Var7.d);
        }
        ex5 ex5Var8 = this.b1;
        if ((ex5Var8 == null ? 0 : ex5Var8.e) != 0) {
            printWriter.print(str);
            printWriter.print("getPopExitAnim=");
            ex5 ex5Var9 = this.b1;
            printWriter.println(ex5Var9 != null ? ex5Var9.e : 0);
        }
        if (this.X0 != null) {
            printWriter.print(str);
            printWriter.print("mContainer=");
            printWriter.println(this.X0);
        }
        if (this.Y0 != null) {
            printWriter.print(str);
            printWriter.print("mView=");
            printWriter.println(this.Y0);
        }
        if (e0() != null) {
            new androidx.loader.app.b(this, v()).a(str, printWriter);
        }
        printWriter.print(str);
        printWriter.println("Child " + this.L0 + ":");
        this.L0.w(hr1.g(str, "  "), fileDescriptor, printWriter, strArr);
    }

    public final void a1(boolean z) {
        if (this.V0 != z) {
            this.V0 = z;
            if (this.U0 && p0() && !q0()) {
                this.K0.E0.invalidateOptionsMenu();
            }
        }
    }

    public final ex5 b0() {
        if (this.b1 == null) {
            ex5 ex5Var = new ex5();
            Object obj = o1;
            ex5Var.g = obj;
            ex5Var.h = obj;
            ex5Var.i = obj;
            ex5Var.j = 1.0f;
            ex5Var.k = null;
            this.b1 = ex5Var;
        }
        return this.b1;
    }

    public final void b1() {
        by5 by5Var = cy5.a;
        cy5.b(new SetRetainInstanceUsageViolation(this, "Attempting to set retain instance for fragment " + this));
        cy5.a(this).getClass();
        this.S0 = true;
        c cVar = this.J0;
        if (cVar != null) {
            cVar.O.e(this);
        } else {
            this.T0 = true;
        }
    }

    public final b c0() {
        hx5 hx5Var = this.K0;
        if (hx5Var == null) {
            return null;
        }
        return (b) hx5Var.A0;
    }

    public final void c1(int i, a aVar) {
        if (aVar != null) {
            by5 by5Var = cy5.a;
            cy5.b(new SetTargetFragmentUsageViolation(this, "Attempting to set target fragment " + aVar + " with request code " + i + " for fragment " + this));
            cy5.a(this).getClass();
        }
        c cVar = this.J0;
        c cVar2 = aVar != null ? aVar.J0 : null;
        if (cVar != null && cVar2 != null && cVar != cVar2) {
            throw new IllegalArgumentException(me4.h("Fragment ", aVar, " must share the same FragmentManager to be set as a target fragment"));
        }
        for (a aVarJ0 = aVar; aVarJ0 != null; aVarJ0 = aVarJ0.j0(false)) {
            if (super.equals(this)) {
                throw new IllegalArgumentException("Setting " + aVar + " as the target of " + this + " would create a target cycle");
            }
        }
        if (aVar == null) {
            this.x0 = null;
            this.w0 = null;
        } else if (this.J0 == null || aVar.J0 == null) {
            this.x0 = null;
            this.w0 = aVar;
        } else {
            this.x0 = aVar.Y;
            this.w0 = null;
        }
        this.y0 = i;
    }

    public final c d0() {
        if (this.K0 != null) {
            return this.L0;
        }
        throw new IllegalStateException(me4.h("Fragment ", this, " has not been attached yet."));
    }

    public void d1(boolean z) {
        by5 by5Var = cy5.a;
        cy5.b(new SetUserVisibleHintViolation(this, "Attempting to set user visible hint to " + z + " for fragment " + this));
        cy5.a(this).getClass();
        boolean z2 = false;
        if (!this.a1 && z && this.a < 5 && this.J0 != null && p0() && this.e1) {
            c cVar = this.J0;
            e eVarG = cVar.g(this);
            a aVar = eVarG.c;
            if (aVar.Z0) {
                if (cVar.b) {
                    cVar.K = true;
                } else {
                    aVar.Z0 = false;
                    eVarG.k();
                }
            }
        }
        this.a1 = z;
        if (this.a < 5 && !z) {
            z2 = true;
        }
        this.Z0 = z2;
        if (this.b != null) {
            this.X = Boolean.valueOf(z);
        }
    }

    public final Context e0() {
        hx5 hx5Var = this.K0;
        if (hx5Var == null) {
            return null;
        }
        return hx5Var.B0;
    }

    public final void e1(Intent intent, int i, Bundle bundle) {
        if (this.K0 == null) {
            throw new IllegalStateException(me4.h("Fragment ", this, " not attached to Activity"));
        }
        c cVarG0 = g0();
        if (cVarG0.C != null) {
            cVarG0.F.addLast(new qx5(this.Y, i));
            if (bundle != null) {
                intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
            }
            cVarG0.C.y(intent);
            return;
        }
        hx5 hx5Var = cVarG0.w;
        if (i == -1) {
            hx5Var.B0.startActivity(intent, bundle);
        } else {
            hx5Var.getClass();
            throw new IllegalStateException("Starting activity with a requestCode requires a FragmentActivity host".toString());
        }
    }

    public final int f0() {
        ob7 ob7Var = this.g1;
        return (ob7Var == ob7.b || this.M0 == null) ? ob7Var.ordinal() : Math.min(ob7Var.ordinal(), this.M0.f0());
    }

    public final c g0() {
        c cVar = this.J0;
        if (cVar != null) {
            return cVar;
        }
        throw new IllegalStateException(me4.h("Fragment ", this, " not associated with a fragment manager."));
    }

    public final Resources h0() {
        return V0().getResources();
    }

    public final String i0(int i) {
        return h0().getString(i);
    }

    public final a j0(boolean z) {
        String str;
        if (z) {
            by5 by5Var = cy5.a;
            cy5.b(new GetTargetFragmentUsageViolation(this, "Attempting to get target fragment from fragment " + this));
            cy5.a(this).getClass();
        }
        a aVar = this.w0;
        if (aVar != null) {
            return aVar;
        }
        c cVar = this.J0;
        if (cVar == null || (str = this.x0) == null) {
            return null;
        }
        return cVar.c.b(str);
    }

    public final int k0() {
        by5 by5Var = cy5.a;
        cy5.b(new GetTargetFragmentRequestCodeUsageViolation(this, "Attempting to get target request code from fragment " + this));
        cy5.a(this).getClass();
        return this.y0;
    }

    public View l0() {
        return this.Y0;
    }

    public final nc7 m0() {
        fy5 fy5Var = this.i1;
        if (fy5Var != null) {
            return fy5Var;
        }
        throw new IllegalStateException(me4.h("Can't access the Fragment View's LifecycleOwner for ", this, " when getView() is null i.e., before onCreateView() or after onDestroyView()"));
    }

    @Override // defpackage.le6
    public final zaf n() {
        Application application;
        if (this.J0 == null) {
            throw new IllegalStateException("Can't access ViewModels from detached fragment");
        }
        if (this.k1 == null) {
            Context applicationContext = V0().getApplicationContext();
            while (true) {
                if (!(applicationContext instanceof ContextWrapper)) {
                    application = null;
                    break;
                }
                if (applicationContext instanceof Application) {
                    application = (Application) applicationContext;
                    break;
                }
                applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
            }
            if (application == null && Log.isLoggable("FragmentManager", 3)) {
                Objects.toString(V0().getApplicationContext());
            }
            this.k1 = new alc(application, this, this.Z);
        }
        return this.k1;
    }

    public final void n0() {
        this.h1 = new pc7(this);
        this.l1 = new ud(this);
        this.k1 = null;
        ArrayList arrayList = this.m1;
        cx5 cx5Var = this.n1;
        if (arrayList.contains(cx5Var)) {
            return;
        }
        if (this.a < 0) {
            arrayList.add(cx5Var);
            return;
        }
        a aVar = cx5Var.a;
        aVar.l1.s();
        gp0.h(aVar);
        Bundle bundle = aVar.b;
        aVar.l1.t(bundle != null ? bundle.getBundle("registryState") : null);
    }

    @Override // defpackage.le6
    public final pb9 o() {
        Application application;
        Context applicationContext = V0().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        if (application == null && Log.isLoggable("FragmentManager", 3)) {
            Objects.toString(V0().getApplicationContext());
        }
        pb9 pb9Var = new pb9(0);
        if (application != null) {
            pb9Var.a(yaf.d, application);
        }
        pb9Var.a(gp0.h, this);
        pb9Var.a(gp0.i, this);
        Bundle bundle = this.Z;
        if (bundle != null) {
            pb9Var.a(gp0.j, bundle);
        }
        return pb9Var;
    }

    public final void o0() {
        n0();
        this.f1 = this.Y;
        this.Y = UUID.randomUUID().toString();
        this.A0 = false;
        this.B0 = false;
        this.D0 = false;
        this.E0 = false;
        this.G0 = false;
        this.I0 = 0;
        this.J0 = null;
        this.L0 = new vx5();
        this.K0 = null;
        this.N0 = 0;
        this.O0 = 0;
        this.P0 = null;
        this.Q0 = false;
        this.R0 = false;
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        this.W0 = true;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        T0().onCreateContextMenu(contextMenu, view, contextMenuInfo);
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        this.W0 = true;
    }

    public final boolean p0() {
        return this.K0 != null && this.A0;
    }

    public final boolean q0() {
        if (!this.Q0) {
            c cVar = this.J0;
            if (cVar == null) {
                return false;
            }
            a aVar = this.M0;
            cVar.getClass();
            if (!(aVar == null ? false : aVar.q0())) {
                return false;
            }
        }
        return true;
    }

    public final boolean r0() {
        return this.I0 > 0;
    }

    public final void requestPermissions(String[] strArr, int i) {
        if (this.K0 == null) {
            throw new IllegalStateException(me4.h("Fragment ", this, " not attached to Activity"));
        }
        c cVarG0 = g0();
        if (cVarG0.E == null) {
            cVarG0.w.getClass();
            return;
        }
        cVarG0.F.addLast(new qx5(this.Y, i));
        cVarG0.E.y(strArr);
    }

    public void s0(Bundle bundle) {
        this.W0 = true;
    }

    public final void startActivity(Intent intent) {
        hx5 hx5Var = this.K0;
        if (hx5Var == null) {
            throw new IllegalStateException(me4.h("Fragment ", this, " not attached to Activity"));
        }
        hx5Var.B0.startActivity(intent, null);
    }

    public void t0(int i, int i2, Intent intent) {
        if (Log.isLoggable("FragmentManager", 2)) {
            toString();
            Objects.toString(intent);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append(getClass().getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} (");
        sb.append(this.Y);
        if (this.N0 != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.N0));
        }
        if (this.P0 != null) {
            sb.append(" tag=");
            sb.append(this.P0);
        }
        sb.append(")");
        return sb.toString();
    }

    public void u0(Activity activity) {
        this.W0 = true;
    }

    @Override // defpackage.cbf
    public final bbf v() {
        if (this.J0 == null) {
            throw new IllegalStateException("Can't access ViewModels from detached fragment");
        }
        if (f0() == 1) {
            throw new IllegalStateException("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
        }
        HashMap map = this.J0.O.d;
        bbf bbfVar = (bbf) map.get(this.Y);
        if (bbfVar != null) {
            return bbfVar;
        }
        bbf bbfVar2 = new bbf();
        map.put(this.Y, bbfVar2);
        return bbfVar2;
    }

    public void v0(Context context) {
        this.W0 = true;
        hx5 hx5Var = this.K0;
        Activity activity = hx5Var == null ? null : hx5Var.A0;
        if (activity != null) {
            this.W0 = false;
            u0(activity);
        }
    }

    public void w0(Bundle bundle) {
        Bundle bundle2;
        this.W0 = true;
        Bundle bundle3 = this.b;
        if (bundle3 != null && (bundle2 = bundle3.getBundle("childFragmentManager")) != null) {
            this.L0.Z(bundle2);
            vx5 vx5Var = this.L0;
            vx5Var.H = false;
            vx5Var.I = false;
            vx5Var.O.g = false;
            vx5Var.u(1);
        }
        vx5 vx5Var2 = this.L0;
        if (vx5Var2.v >= 1) {
            return;
        }
        vx5Var2.H = false;
        vx5Var2.I = false;
        vx5Var2.O.g = false;
        vx5Var2.u(1);
    }

    public void x0(Menu menu, MenuInflater menuInflater) {
    }

    @Override // defpackage.zkc
    public final mm y() {
        return (mm) this.l1.o;
    }

    public View y0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return null;
    }

    public void z0() {
        this.W0 = true;
    }
}
