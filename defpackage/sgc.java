package defpackage;

import android.app.Activity;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.ViewGroup;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public abstract class sgc {
    public final ie0 a;
    public final ArrayList b;
    public final ArrayList c;
    public final ArrayList d;
    public int e;
    public boolean f;
    public boolean g;
    public boolean h;
    public ViewGroup i;

    public sgc() {
        ie0 ie0Var = new ie0();
        this.a = ie0Var;
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.g = false;
        this.h = false;
        ie0Var.b = new rgc(0, this);
    }

    public static void b(sgc sgcVar, ArrayList arrayList) {
        sgcVar.getClass();
        ie0 ie0Var = sgcVar.a;
        ArrayList arrayList2 = new ArrayList(ie0Var.a.size());
        Iterator itC = ie0Var.c();
        while (itC.hasNext()) {
            arrayList2.add(((vgc) itC.next()).a);
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            rr3 rr3Var = (rr3) it.next();
            if (rr3Var.getView() != null) {
                arrayList.add(rr3Var.getView());
            }
            Iterator<sgc> it2 = rr3Var.getChildRouters().iterator();
            while (it2.hasNext()) {
                b(it2.next(), arrayList);
            }
        }
    }

    public static ArrayList l(Iterator it, boolean z) {
        ArrayList arrayList = new ArrayList();
        boolean z2 = true;
        while (it.hasNext()) {
            vgc vgcVar = (vgc) it.next();
            if (z2) {
                arrayList.add(vgcVar);
            }
            z2 = (vgcVar.b() == null || vgcVar.b().d()) ? false : true;
            if (z && !z2) {
                break;
            }
        }
        Collections.reverse(arrayList);
        return arrayList;
    }

    public final void A() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.c;
            if (i >= arrayList.size()) {
                arrayList.clear();
                return;
            } else {
                wr3.c((tr3) arrayList.get(i));
                i++;
            }
        }
    }

    public final boolean B(rr3 rr3Var) {
        ct0.i();
        ie0 ie0Var = this.a;
        vgc vgcVarA = ie0Var.a();
        ArrayDeque arrayDeque = ie0Var.a;
        if (vgcVarA == null || vgcVarA.a != rr3Var) {
            Iterator it = ie0Var.iterator();
            vgc vgcVar = null;
            wr3 wr3VarB = vgcVarA != null ? vgcVarA.b() : null;
            boolean z = (wr3VarB == null || wr3VarB.d()) ? false : true;
            vgc vgcVar2 = null;
            while (true) {
                u1 u1Var = (u1) it;
                if (!u1Var.hasNext()) {
                    break;
                }
                vgc vgcVar3 = (vgc) u1Var.next();
                rr3 rr3Var2 = vgcVar3.a;
                if (rr3Var2 == rr3Var) {
                    X(vgcVar3);
                    arrayDeque.remove(vgcVar3);
                    vgcVar2 = vgcVar3;
                } else if (vgcVar2 != null) {
                    if (z && !rr3Var2.isAttached()) {
                        vgcVar = vgcVar3;
                    }
                }
            }
            if (vgcVar2 != null) {
                y(vgcVar, vgcVar2, false);
            }
        } else {
            X(ie0Var.b());
            y(ie0Var.a(), vgcVarA, false);
        }
        return this.e == 3 ? vgcVarA != null : !arrayDeque.isEmpty();
    }

    public final boolean C() {
        ct0.i();
        vgc vgcVarA = this.a.a();
        if (vgcVarA != null) {
            return B(vgcVarA.a);
        }
        throw new IllegalStateException("Trying to pop the current controller when there are none on the backstack.");
    }

    public final void D(String str) {
        vgc vgcVar;
        ct0.i();
        ct0.i();
        Iterator it = this.a.iterator();
        do {
            u1 u1Var = (u1) it;
            if (!u1Var.hasNext()) {
                return;
            } else {
                vgcVar = (vgc) u1Var.next();
            }
        } while (!str.equals(vgcVar.b));
        E(vgcVar);
    }

    public final void E(vgc vgcVar) {
        ie0 ie0Var = this.a;
        if (ie0Var.a.size() > 0) {
            vgc vgcVarA = ie0Var.a();
            ArrayList arrayList = new ArrayList();
            Iterator itC = ie0Var.c();
            while (itC.hasNext()) {
                vgc vgcVar2 = (vgc) itC.next();
                arrayList.add(vgcVar2);
                if (vgcVar2 == vgcVar) {
                    break;
                }
            }
            wr3 overriddenPopHandler = vgcVarA.a.getOverriddenPopHandler();
            if (overriddenPopHandler == null) {
                overriddenPopHandler = vgcVarA.d;
            }
            P(arrayList, overriddenPopHandler);
        }
    }

    public final void F() {
        this.c.clear();
        Iterator it = this.a.iterator();
        while (true) {
            u1 u1Var = (u1) it;
            if (!u1Var.hasNext()) {
                return;
            }
            vgc vgcVar = (vgc) u1Var.next();
            String instanceId = vgcVar.a.getInstanceId();
            HashMap map = wr3.c;
            boolean zJ = swb.j(instanceId);
            rr3 rr3Var = vgcVar.a;
            if (zJ) {
                rr3Var.setNeedsAttach(true);
            }
            rr3Var.prepareForHostDetach();
        }
    }

    public final void G(vgc vgcVar) {
        ct0.i();
        vgc vgcVarA = this.a.a();
        H(vgcVar);
        y(vgcVar, vgcVarA, true);
    }

    public void H(vgc vgcVar) {
        ie0 ie0Var = this.a;
        ArrayDeque arrayDeque = ie0Var.a;
        if (!(arrayDeque instanceof Collection) || !arrayDeque.isEmpty()) {
            Iterator it = arrayDeque.iterator();
            while (it.hasNext()) {
                if (hhd.f(((vgc) it.next()).a, vgcVar.a)) {
                    throw new IllegalStateException("Trying to push a controller that already exists on the backstack.");
                }
            }
        }
        ie0Var.a.push(vgcVar);
        rgc rgcVar = ie0Var.b;
        if (rgcVar != null) {
            rgcVar.d();
        }
    }

    public final void I() {
        ct0.i();
        ie0 ie0Var = this.a;
        ArrayList arrayList = new ArrayList(ie0Var.a.size());
        Iterator itC = ie0Var.c();
        while (itC.hasNext()) {
            arrayList.add((vgc) itC.next());
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            vgc vgcVar = (vgc) it.next();
            if (vgcVar.a.getNeedsAttach()) {
                z(vgcVar, null, true, new bhd(false));
            } else {
                S(vgcVar.a);
            }
        }
    }

    public abstract void J(int i, String str);

    public final void K(vr3 vr3Var) {
        this.b.remove(vr3Var);
    }

    public final void L(vgc vgcVar) {
        ct0.i();
        ie0 ie0Var = this.a;
        vgc vgcVarA = ie0Var.a();
        if (!ie0Var.a.isEmpty()) {
            X(ie0Var.b());
        }
        wr3 wr3VarB = vgcVar.b();
        if (vgcVarA != null) {
            boolean z = vgcVarA.b() == null || vgcVarA.b().d();
            boolean z2 = wr3VarB == null || wr3VarB.d();
            if (!z && z2) {
                Iterator it = l(ie0Var.iterator(), true).iterator();
                while (it.hasNext()) {
                    z(null, (vgc) it.next(), true, wr3VarB);
                }
            }
        }
        H(vgcVar);
        if (wr3VarB != null) {
            wr3VarB.a = true;
        }
        vgcVar.c(wr3VarB);
        y(vgcVar, vgcVarA, true);
    }

    public abstract void M(String str, String[] strArr, int i);

    public void N(Bundle bundle) throws SecurityException {
        Bundle bundle2 = (Bundle) bundle.getParcelable("Router.backstack");
        this.e = hr1.w(3)[bundle.getInt("Router.popRootControllerMode")];
        this.f = bundle.getBoolean("Router.onBackPressedDispatcherEnabled");
        ie0 ie0Var = this.a;
        ie0Var.getClass();
        ArrayList parcelableArrayList = bundle2.getParcelableArrayList("Backstack.entries");
        if (parcelableArrayList != null) {
            Collections.reverse(parcelableArrayList);
            Iterator it = parcelableArrayList.iterator();
            while (it.hasNext()) {
                Bundle bundle3 = (Bundle) it.next();
                ArrayDeque arrayDeque = ie0Var.a;
                rr3 rr3VarNewInstance = rr3.newInstance(bundle3.getBundle("RouterTransaction.controller.bundle"));
                HashMap map = wr3.c;
                wr3 wr3VarS = swb.s(bundle3.getBundle("RouterTransaction.pushControllerChangeHandler"));
                wr3 wr3VarS2 = swb.s(bundle3.getBundle("RouterTransaction.popControllerChangeHandler"));
                arrayDeque.push(new vgc(rr3VarNewInstance, bundle3.getString("RouterTransaction.tag"), wr3VarS, wr3VarS2, bundle3.getBoolean("RouterTransaction.attachedToRouter"), bundle3.getInt("RouterTransaction.transactionIndex")));
            }
        }
        rgc rgcVar = ie0Var.b;
        if (rgcVar != null) {
            rgcVar.d();
        }
        Iterator itC = ie0Var.c();
        while (itC.hasNext()) {
            S(((vgc) itC.next()).a);
        }
    }

    public void O(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        ie0 ie0Var = this.a;
        ie0Var.getClass();
        ArrayDeque arrayDeque = ie0Var.a;
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(arrayDeque.size());
        Iterator it = arrayDeque.iterator();
        while (it.hasNext()) {
            vgc vgcVar = (vgc) it.next();
            vgcVar.getClass();
            Bundle bundle3 = new Bundle();
            bundle3.putBundle("RouterTransaction.controller.bundle", vgcVar.a.saveInstanceState());
            wr3 wr3Var = vgcVar.c;
            if (wr3Var != null) {
                bundle3.putBundle("RouterTransaction.pushControllerChangeHandler", wr3Var.j());
            }
            wr3 wr3Var2 = vgcVar.d;
            if (wr3Var2 != null) {
                bundle3.putBundle("RouterTransaction.popControllerChangeHandler", wr3Var2.j());
            }
            bundle3.putString("RouterTransaction.tag", vgcVar.b);
            bundle3.putInt("RouterTransaction.transactionIndex", vgcVar.f);
            bundle3.putBoolean("RouterTransaction.attachedToRouter", vgcVar.e);
            arrayList.add(bundle3);
        }
        bundle2.putParcelableArrayList("Backstack.entries", arrayList);
        bundle.putInt("Router.popRootControllerMode", hr1.t(this.e));
        bundle.putBoolean("Router.onBackPressedDispatcherEnabled", this.f);
        bundle.putParcelable("Router.backstack", bundle2);
    }

    /* JADX WARN: Removed duplicated region for block: B:85:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01d7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void P(java.util.List r13, defpackage.wr3 r14) {
        /*
            Method dump skipped, instructions count: 669
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sgc.P(java.util.List, wr3):void");
    }

    public final void Q(boolean z) {
        this.a.getSize();
        this.f = z;
    }

    public final void R(vgc vgcVar) {
        ct0.i();
        P(Collections.singletonList(vgcVar), vgcVar.b());
    }

    public void S(rr3 rr3Var) {
        rr3Var.setRouter(this);
        rr3Var.onContextAvailable();
    }

    public abstract void T(Intent intent);

    public abstract void U(String str, Intent intent, int i);

    public abstract void V(String str, Intent intent, int i, Bundle bundle);

    public abstract void W(String str, IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle);

    public final void X(vgc vgcVar) {
        if (vgcVar.a.isDestroyed()) {
            return;
        }
        ArrayList arrayList = this.d;
        rr3 rr3Var = vgcVar.a;
        arrayList.add(rr3Var);
        rr3Var.addLifecycleListener(new o63(4, this));
    }

    public abstract void Y(String str);

    public final void a(vr3 vr3Var) {
        ArrayList arrayList = this.b;
        if (arrayList.contains(vr3Var)) {
            return;
        }
        arrayList.add(vr3Var);
    }

    public void c(boolean z) {
        this.e = 3;
        ie0 ie0Var = this.a;
        ie0Var.getClass();
        ArrayList arrayList = new ArrayList();
        while (!ie0Var.a.isEmpty()) {
            arrayList.add(ie0Var.b());
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            X((vgc) it.next());
        }
        vgc vgcVar = null;
        if (z && arrayList.size() > 0) {
            vgc vgcVar2 = (vgc) arrayList.get(0);
            vgcVar2.a.addLifecycleListener(new vha((as3) this, arrayList));
            wr3 overriddenPopHandler = vgcVar2.a.getOverriddenPopHandler();
            if (overriddenPopHandler == null) {
                overriddenPopHandler = vgcVar2.d;
            }
            z(null, vgcVar2, false, overriddenPopHandler);
            vgcVar = vgcVar2;
        }
        if (arrayList.size() > 0) {
            ik9 ik9Var = new ik9();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                vgc vgcVar3 = (vgc) it2.next();
                if (vgcVar3 != vgcVar) {
                    rr3 rr3Var = vgcVar3.a;
                    xr3 xr3Var = xr3.POP_EXIT;
                    rr3Var.changeStarted(ik9Var, xr3Var);
                    vgcVar3.a.changeEnded(ik9Var, xr3Var);
                }
            }
        }
    }

    public abstract Activity d();

    public final ArrayList e() {
        ie0 ie0Var = this.a;
        ArrayList arrayList = new ArrayList(ie0Var.a.size());
        Iterator itC = ie0Var.c();
        while (itC.hasNext()) {
            arrayList.add((vgc) itC.next());
        }
        return arrayList;
    }

    public final rr3 f(String str) {
        rr3 rr3VarFindController;
        Iterator it = this.a.iterator();
        do {
            u1 u1Var = (u1) it;
            if (!u1Var.hasNext()) {
                return null;
            }
            rr3VarFindController = ((vgc) u1Var.next()).a.findController(str);
        } while (rr3VarFindController == null);
        return rr3VarFindController;
    }

    public final rr3 g(String str) {
        vgc vgcVar;
        Iterator it = this.a.iterator();
        do {
            u1 u1Var = (u1) it;
            if (!u1Var.hasNext()) {
                return null;
            }
            vgcVar = (vgc) u1Var.next();
        } while (!str.equals(vgcVar.b));
        return vgcVar.a;
    }

    public final ex9 h() {
        Activity activityD = d();
        if (activityD instanceof e83) {
            return ((e83) activityD).E();
        }
        return null;
    }

    public abstract sgc i();

    public abstract List j();

    public abstract ii5 k();

    public final boolean m() {
        ie0 ie0Var = this.a;
        if (ie0Var.a.isEmpty()) {
            return false;
        }
        if (ie0Var.a().a.handleBack()) {
            return true;
        }
        return (ie0Var.a.size() > 1 || this.e != 1) && C();
    }

    public final boolean n() {
        return this.a.getSize() > 0;
    }

    public abstract void o();

    public void p(Activity activity, boolean z) {
        this.g = false;
        ViewGroup viewGroup = this.i;
        if (viewGroup != null) {
            viewGroup.setOnHierarchyChangeListener(null);
        }
        this.b.clear();
        Iterator it = this.a.iterator();
        while (true) {
            u1 u1Var = (u1) it;
            if (!u1Var.hasNext()) {
                break;
            }
            vgc vgcVar = (vgc) u1Var.next();
            vgcVar.a.activityDestroyed(activity);
            Iterator<sgc> it2 = vgcVar.a.getChildRouters().iterator();
            while (it2.hasNext()) {
                it2.next().p(activity, z);
            }
        }
        ArrayList arrayList = this.d;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            rr3 rr3Var = (rr3) arrayList.get(size);
            rr3Var.activityDestroyed(activity);
            Iterator<sgc> it3 = rr3Var.getChildRouters().iterator();
            while (it3.hasNext()) {
                it3.next().p(activity, z);
            }
        }
        this.i = null;
    }

    public final void q(Activity activity) {
        Iterator it = this.a.iterator();
        while (true) {
            u1 u1Var = (u1) it;
            if (!u1Var.hasNext()) {
                return;
            }
            vgc vgcVar = (vgc) u1Var.next();
            vgcVar.a.activityPaused(activity);
            Iterator<sgc> it2 = vgcVar.a.getChildRouters().iterator();
            while (it2.hasNext()) {
                it2.next().q(activity);
            }
        }
    }

    public final void r(Activity activity) {
        Iterator it = this.a.iterator();
        while (true) {
            u1 u1Var = (u1) it;
            if (!u1Var.hasNext()) {
                return;
            }
            vgc vgcVar = (vgc) u1Var.next();
            vgcVar.a.activityResumed(activity);
            Iterator<sgc> it2 = vgcVar.a.getChildRouters().iterator();
            while (it2.hasNext()) {
                it2.next().r(activity);
            }
        }
    }

    public final void s(Activity activity) {
        this.h = false;
        Iterator it = this.a.iterator();
        while (true) {
            u1 u1Var = (u1) it;
            if (!u1Var.hasNext()) {
                return;
            }
            vgc vgcVar = (vgc) u1Var.next();
            vgcVar.a.activityStarted(activity);
            Iterator<sgc> it2 = vgcVar.a.getChildRouters().iterator();
            while (it2.hasNext()) {
                it2.next().s(activity);
            }
        }
    }

    public final void t(Activity activity) {
        Iterator it = this.a.iterator();
        while (true) {
            u1 u1Var = (u1) it;
            if (!u1Var.hasNext()) {
                this.h = true;
                return;
            }
            vgc vgcVar = (vgc) u1Var.next();
            vgcVar.a.activityStopped(activity);
            Iterator<sgc> it2 = vgcVar.a.getChildRouters().iterator();
            while (it2.hasNext()) {
                it2.next().t(activity);
            }
        }
    }

    public void u() {
        Iterator it = this.a.iterator();
        while (true) {
            u1 u1Var = (u1) it;
            if (!u1Var.hasNext()) {
                return;
            } else {
                ((vgc) u1Var.next()).a.onContextAvailable();
            }
        }
    }

    public final void v(Menu menu, MenuInflater menuInflater) {
        Iterator it = this.a.iterator();
        while (true) {
            u1 u1Var = (u1) it;
            if (!u1Var.hasNext()) {
                return;
            }
            vgc vgcVar = (vgc) u1Var.next();
            vgcVar.a.createOptionsMenu(menu, menuInflater);
            Iterator<sgc> it2 = vgcVar.a.getChildRouters().iterator();
            while (it2.hasNext()) {
                it2.next().v(menu, menuInflater);
            }
        }
    }

    public final boolean w(MenuItem menuItem) {
        Iterator it = this.a.iterator();
        while (true) {
            u1 u1Var = (u1) it;
            if (!u1Var.hasNext()) {
                return false;
            }
            vgc vgcVar = (vgc) u1Var.next();
            if (vgcVar.a.optionsItemSelected(menuItem)) {
                return true;
            }
            Iterator<sgc> it2 = vgcVar.a.getChildRouters().iterator();
            while (it2.hasNext()) {
                if (it2.next().w(menuItem)) {
                    return true;
                }
            }
        }
    }

    public final void x(Menu menu) {
        Iterator it = this.a.iterator();
        while (true) {
            u1 u1Var = (u1) it;
            if (!u1Var.hasNext()) {
                return;
            }
            vgc vgcVar = (vgc) u1Var.next();
            vgcVar.a.prepareOptionsMenu(menu);
            Iterator<sgc> it2 = vgcVar.a.getChildRouters().iterator();
            while (it2.hasNext()) {
                it2.next().x(menu);
            }
        }
    }

    public void y(vgc vgcVar, vgc vgcVar2, boolean z) {
        wr3 overriddenPopHandler;
        if (z && vgcVar != null) {
            vgcVar.e = true;
        }
        if (z) {
            overriddenPopHandler = vgcVar.b();
        } else if (vgcVar2 != null) {
            overriddenPopHandler = vgcVar2.a.getOverriddenPopHandler();
            if (overriddenPopHandler == null) {
                overriddenPopHandler = vgcVar2.d;
            }
        } else {
            overriddenPopHandler = null;
        }
        z(vgcVar, vgcVar2, z, overriddenPopHandler);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0047 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00be A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:57:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void z(defpackage.vgc r12, defpackage.vgc r13, boolean r14, defpackage.wr3 r15) {
        /*
            r11 = this;
            r0 = 0
            if (r12 == 0) goto L6
            rr3 r1 = r12.a
            goto L7
        L6:
            r1 = r0
        L7:
            if (r13 == 0) goto Lb
            rr3 r0 = r13.a
        Lb:
            r13 = 1
            r9 = 0
            if (r12 == 0) goto L23
            ii5 r2 = r11.k()
            int r3 = r12.f
            r4 = -1
            if (r3 != r4) goto L1f
            int r3 = r2.b
            int r3 = r3 + r13
            r2.b = r3
            r12.f = r3
        L1f:
            r11.S(r1)
            goto L44
        L23:
            ie0 r12 = r11.a
            java.util.ArrayDeque r12 = r12.a
            int r12 = r12.size()
            if (r12 != 0) goto L39
            int r12 = r11.e
            r2 = 2
            if (r12 != r2) goto L39
            ik9 r15 = new ik9
            r15.<init>()
        L37:
            r12 = r13
            goto L45
        L39:
            if (r14 != 0) goto L44
            if (r0 == 0) goto L44
            boolean r12 = r0.isAttached()
            if (r12 != 0) goto L44
            goto L37
        L44:
            r12 = r9
        L45:
            if (r14 == 0) goto L71
            if (r1 == 0) goto L71
            boolean r2 = r1.isDestroyed()
            if (r2 != 0) goto L50
            goto L71
        L50:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r13 = "Trying to push a controller that has already been destroyed. ("
            r12.<init>(r13)
            java.lang.Class r13 = r1.getClass()
            java.lang.String r13 = r13.getSimpleName()
            r12.append(r13)
            java.lang.String r13 = ")"
            r12.append(r13)
            java.lang.String r12 = r12.toString()
            r11.<init>(r12)
            throw r11
        L71:
            tr3 r10 = new tr3
            android.view.ViewGroup r6 = r11.i
            java.util.ArrayList r8 = new java.util.ArrayList
            java.util.ArrayList r2 = r11.b
            r8.<init>(r2)
            r2 = r10
            r3 = r1
            r4 = r0
            r5 = r14
            r7 = r15
            r2.<init>(r3, r4, r5, r6, r7, r8)
            java.util.ArrayList r14 = r11.c
            int r2 = r14.size()
            if (r2 <= 0) goto L95
            if (r1 == 0) goto L91
            r1.setNeedsAttach(r13)
        L91:
            r14.add(r10)
            goto Lbc
        L95:
            if (r0 == 0) goto Lb9
            if (r15 == 0) goto L9f
            boolean r15 = r15.d()
            if (r15 == 0) goto Lb9
        L9f:
            boolean r15 = r11.g
            if (r15 != 0) goto Lb9
            if (r1 == 0) goto La8
            r1.setNeedsAttach(r13)
        La8:
            r14.add(r10)
            android.view.ViewGroup r14 = r11.i
            if (r14 == 0) goto Lbc
            pzb r15 = new pzb
            r1 = 5
            r15.<init>(r1, r11)
            r14.post(r15)
            goto Lbc
        Lb9:
            defpackage.wr3.c(r10)
        Lbc:
            if (r12 == 0) goto Ld1
            if (r0 == 0) goto Ld1
            android.view.View r11 = r0.getView()
            if (r11 == 0) goto Lce
            android.view.View r11 = r0.getView()
            r0.detach(r11, r13, r9)
            goto Ld1
        Lce:
            r0.destroy()
        Ld1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sgc.z(vgc, vgc, boolean, wr3):void");
    }
}
