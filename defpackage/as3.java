package defpackage;

import android.app.Activity;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* loaded from: classes.dex */
public final class as3 extends sgc {
    public rr3 j;
    public int k;
    public String l;
    public boolean m;
    public boolean n;

    public as3() {
        this.e = 2;
    }

    @Override // defpackage.sgc
    public final void H(vgc vgcVar) {
        if (this.m) {
            vgcVar.a.setDetachFrozen(true);
        }
        super.H(vgcVar);
    }

    @Override // defpackage.sgc
    public final void J(int i, String str) {
        rr3 rr3Var = this.j;
        if (rr3Var == null || rr3Var.getRouter() == null) {
            return;
        }
        this.j.getRouter().J(i, str);
    }

    @Override // defpackage.sgc
    public final void M(String str, String[] strArr, int i) {
        rr3 rr3Var = this.j;
        if (rr3Var == null || rr3Var.getRouter() == null) {
            return;
        }
        this.j.getRouter().M(str, strArr, i);
    }

    @Override // defpackage.sgc
    public final void N(Bundle bundle) {
        super.N(bundle);
        this.k = bundle.getInt("ControllerHostedRouter.hostId");
        this.n = bundle.getBoolean("ControllerHostedRouter.boundToContainer");
        this.l = bundle.getString("ControllerHostedRouter.tag");
    }

    @Override // defpackage.sgc
    public final void O(Bundle bundle) {
        super.O(bundle);
        bundle.putInt("ControllerHostedRouter.hostId", this.k);
        bundle.putBoolean("ControllerHostedRouter.boundToContainer", this.n);
        bundle.putString("ControllerHostedRouter.tag", this.l);
    }

    @Override // defpackage.sgc
    public final void P(List list, wr3 wr3Var) {
        if (this.m) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((vgc) it.next()).a.setDetachFrozen(true);
            }
        }
        super.P(list, wr3Var);
    }

    @Override // defpackage.sgc
    public final void S(rr3 rr3Var) {
        rr3Var.setParentController(this.j);
        rr3Var.setRouter(this);
        rr3Var.onContextAvailable();
    }

    @Override // defpackage.sgc
    public final void T(Intent intent) {
        rr3 rr3Var = this.j;
        if (rr3Var == null || rr3Var.getRouter() == null) {
            return;
        }
        this.j.getRouter().T(intent);
    }

    @Override // defpackage.sgc
    public final void U(String str, Intent intent, int i) {
        rr3 rr3Var = this.j;
        if (rr3Var == null || rr3Var.getRouter() == null) {
            return;
        }
        this.j.getRouter().U(str, intent, i);
    }

    @Override // defpackage.sgc
    public final void V(String str, Intent intent, int i, Bundle bundle) {
        rr3 rr3Var = this.j;
        if (rr3Var == null || rr3Var.getRouter() == null) {
            return;
        }
        this.j.getRouter().V(str, intent, i, bundle);
    }

    @Override // defpackage.sgc
    public final void W(String str, IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) {
        rr3 rr3Var = this.j;
        if (rr3Var == null || rr3Var.getRouter() == null) {
            return;
        }
        this.j.getRouter().W(str, intentSender, i, intent, i2, i3, i4, bundle);
    }

    @Override // defpackage.sgc
    public final void Y(String str) {
        rr3 rr3Var = this.j;
        if (rr3Var == null || rr3Var.getRouter() == null) {
            return;
        }
        this.j.getRouter().Y(str);
    }

    public final void Z() {
        ViewParent viewParent = this.i;
        if (viewParent != null && (viewParent instanceof vr3)) {
            K((vr3) viewParent);
        }
        Iterator it = new ArrayList(this.d).iterator();
        while (it.hasNext()) {
            rr3 rr3Var = (rr3) it.next();
            if (rr3Var.getView() != null) {
                rr3Var.detach(rr3Var.getView(), true, false);
            }
        }
        Iterator it2 = this.a.iterator();
        while (true) {
            u1 u1Var = (u1) it2;
            if (!u1Var.hasNext()) {
                break;
            }
            vgc vgcVar = (vgc) u1Var.next();
            if (vgcVar.a.getView() != null) {
                rr3 rr3Var2 = vgcVar.a;
                rr3Var2.detach(rr3Var2.getView(), true, false);
            }
        }
        this.g = false;
        ViewGroup viewGroup = this.i;
        if (viewGroup != null) {
            viewGroup.setOnHierarchyChangeListener(null);
        }
        this.i = null;
    }

    public final void a0(boolean z) {
        this.m = z;
        Iterator it = this.a.iterator();
        while (true) {
            u1 u1Var = (u1) it;
            if (!u1Var.hasNext()) {
                return;
            } else {
                ((vgc) u1Var.next()).a.setDetachFrozen(z);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b0(rr3 rr3Var, ViewGroup viewGroup) {
        if (this.j == rr3Var && this.i == viewGroup) {
            return;
        }
        Z();
        if (viewGroup instanceof vr3) {
            a((vr3) viewGroup);
        }
        this.j = rr3Var;
        this.i = viewGroup;
        Q(rr3Var.onBackPressedDispatcherEnabled);
        Iterator it = this.a.iterator();
        while (true) {
            u1 u1Var = (u1) it;
            if (!u1Var.hasNext()) {
                this.i.post(new vp6(24, this));
                return;
            }
            ((vgc) u1Var.next()).a.setParentController(rr3Var);
        }
    }

    @Override // defpackage.sgc
    public final void c(boolean z) {
        a0(false);
        super.c(z);
    }

    @Override // defpackage.sgc
    public final Activity d() {
        rr3 rr3Var = this.j;
        if (rr3Var != null) {
            return rr3Var.getActivity();
        }
        return null;
    }

    @Override // defpackage.sgc
    public final sgc i() {
        rr3 rr3Var = this.j;
        return (rr3Var == null || rr3Var.getRouter() == null) ? this : this.j.getRouter().i();
    }

    @Override // defpackage.sgc
    public final List j() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.j.getChildRouters());
        arrayList.addAll(this.j.getRouter().j());
        return arrayList;
    }

    @Override // defpackage.sgc
    public final ii5 k() {
        if (i() != this) {
            return i().k();
        }
        rr3 rr3Var = this.j;
        throw new IllegalStateException("Unable to retrieve TransactionIndexer from ".concat(rr3Var != null ? String.format(Locale.ENGLISH, "%s (attached? %b, destroyed? %b, parent: %s)", rr3Var.getClass().getSimpleName(), Boolean.valueOf(this.j.isAttached()), Boolean.valueOf(this.j.isBeingDestroyed), this.j.getParentController()) : "null host controller"));
    }

    @Override // defpackage.sgc
    public final void o() {
        rr3 rr3Var = this.j;
        if (rr3Var == null || rr3Var.getRouter() == null) {
            return;
        }
        this.j.getRouter().o();
    }

    @Override // defpackage.sgc
    public final void p(Activity activity, boolean z) {
        super.p(activity, z);
        Z();
    }

    @Override // defpackage.sgc
    public final void y(vgc vgcVar, vgc vgcVar2, boolean z) {
        super.y(vgcVar, vgcVar2, z);
        if (vgcVar == null || this.j.isAttached()) {
            return;
        }
        if (vgcVar.b() != null && !vgcVar.b().d()) {
            return;
        }
        Iterator it = this.a.iterator();
        while (true) {
            u1 u1Var = (u1) it;
            if (!u1Var.hasNext()) {
                return;
            } else {
                ((vgc) u1Var.next()).a.setNeedsAttach(false);
            }
        }
    }
}
