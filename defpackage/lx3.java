package defpackage;

import android.os.Bundle;
import android.os.Parcelable;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;

/* loaded from: classes2.dex */
public abstract class lx3 extends f6c implements lrd {
    public final rr3 X;
    public ArrayList Y;
    public int Z;
    public final /* synthetic */ int o;
    public final SparseArray w0;
    public int x0;
    public Cloneable y0;
    public qbf z0;

    public lx3(rr3 rr3Var, int i) {
        this.o = i;
        switch (i) {
            case 1:
                this.X = rr3Var;
                this.y0 = new LongSparseArray();
                this.Y = new ArrayList();
                this.Z = Integer.MAX_VALUE;
                this.w0 = new SparseArray();
                A(true);
                break;
            default:
                this.X = rr3Var;
                this.y0 = new uq7((Object) null);
                this.Y = new ArrayList();
                this.Z = Integer.MAX_VALUE;
                this.w0 = new SparseArray();
                A(true);
                break;
        }
    }

    public static ViewPager2 H(RecyclerView recyclerView) {
        ViewParent parent = recyclerView.getParent();
        ViewPager2 viewPager2 = parent instanceof ViewPager2 ? (ViewPager2) parent : null;
        if (viewPager2 != null) {
            return viewPager2;
        }
        throw new IllegalStateException(("Expected ViewPager2 instance. Got: " + recyclerView.getParent()).toString());
    }

    public static ViewPager2 I(RecyclerView recyclerView) {
        ViewParent parent = recyclerView.getParent();
        ViewPager2 viewPager2 = parent instanceof ViewPager2 ? (ViewPager2) parent : null;
        if (viewPager2 != null) {
            return viewPager2;
        }
        throw new IllegalStateException(("Expected ViewPager2 instance. Got: " + recyclerView.getParent()).toString());
    }

    public void C(wgc wgcVar, int i) throws SecurityException {
        rr3 rr3Var;
        Bundle bundle;
        sgc sgcVar;
        long jK = k(i);
        String strValueOf = String.valueOf(jK);
        rr3 rr3Var2 = this.X;
        boolean z = false;
        sgc childRouter = rr3Var2.getChildRouter(wgcVar.J0, strValueOf, true, false);
        childRouter.e = 1;
        if (!childRouter.equals(wgcVar.K0) && (sgcVar = wgcVar.K0) != null) {
            rr3Var2.removeChildRouter(sgcVar);
        }
        wgcVar.K0 = childRouter;
        wgcVar.L0 = jK;
        if (!childRouter.n() && (bundle = (Bundle) ((uq7) this.y0).c(jK)) != null) {
            childRouter.N(bundle);
            ((uq7) this.y0).g(jK);
            this.Y.remove(Long.valueOf(jK));
            z = true;
        }
        vgc vgcVar = (vgc) o23.f0(childRouter.e());
        if (((vgcVar == null || (rr3Var = vgcVar.a) == null) ? null : rr3Var.getTargetController()) != null) {
            udd.q(getClass().getName(), "Router adapter. Attach router, target exist | router restored:" + z);
        }
        childRouter.I();
        E(childRouter, i);
        if (i != this.x0) {
            Iterator it = childRouter.e().iterator();
            while (it.hasNext()) {
                ((vgc) it.next()).a.setOptionsMenuHidden(true);
            }
        }
        this.w0.put(i, childRouter);
        wgcVar.M0 = true;
    }

    public void D(xgc xgcVar, int i) throws SecurityException {
        Bundle bundle;
        sgc sgcVar;
        long jK = k(i);
        String strValueOf = String.valueOf(jK);
        rr3 rr3Var = this.X;
        sgc childRouter = rr3Var.getChildRouter(xgcVar.J0, strValueOf, true, false);
        childRouter.e = 1;
        if (!childRouter.equals(xgcVar.K0) && (sgcVar = xgcVar.K0) != null) {
            rr3Var.removeChildRouter(sgcVar);
        }
        xgcVar.K0 = childRouter;
        xgcVar.M0 = jK;
        if (!childRouter.n() && (bundle = (Bundle) ((LongSparseArray) this.y0).get(jK)) != null) {
            childRouter.N(bundle);
            ((LongSparseArray) this.y0).remove(jK);
            this.Y.remove(Long.valueOf(jK));
        }
        childRouter.I();
        E(childRouter, i);
        if (i != this.x0) {
            Iterator it = childRouter.e().iterator();
            while (it.hasNext()) {
                ((vgc) it.next()).a.setOptionsMenuHidden(true);
            }
        }
        this.w0.put(i, childRouter);
        xgcVar.N0 = true;
    }

    public abstract void E(sgc sgcVar, int i);

    public void F(wgc wgcVar) {
        if (wgcVar.M0) {
            sgc sgcVar = wgcVar.K0;
            if (sgcVar != null) {
                sgcVar.F();
                L(wgcVar.L0, sgcVar);
                SparseArray sparseArray = this.w0;
                if (hhd.f(sparseArray.get(wgcVar.g()), sgcVar)) {
                    sparseArray.remove(wgcVar.g());
                }
            }
            wgcVar.M0 = false;
        }
    }

    public void G(xgc xgcVar) {
        if (xgcVar.N0) {
            sgc sgcVar = xgcVar.K0;
            if (sgcVar != null) {
                sgcVar.F();
                K(xgcVar.M0, sgcVar);
                SparseArray sparseArray = this.w0;
                if (hhd.f(sparseArray.get(xgcVar.L0), sgcVar)) {
                    sparseArray.remove(xgcVar.L0);
                }
            }
            xgcVar.N0 = false;
        }
    }

    public void J(xgc xgcVar) {
        G(xgcVar);
        sgc sgcVar = xgcVar.K0;
        if (sgcVar != null) {
            this.X.removeChildRouter(sgcVar);
            xgcVar.K0 = null;
        }
    }

    public void K(long j, sgc sgcVar) {
        Bundle bundle = new Bundle();
        sgcVar.O(bundle);
        ((LongSparseArray) this.y0).put(j, bundle);
        this.Y.remove(Long.valueOf(j));
        this.Y.add(Long.valueOf(j));
        while (((LongSparseArray) this.y0).size() > this.Z) {
            ((LongSparseArray) this.y0).remove(((Number) this.Y.remove(0)).longValue());
        }
    }

    public void L(long j, sgc sgcVar) {
        Bundle bundle = new Bundle();
        sgcVar.O(bundle);
        ((uq7) this.y0).f(j, bundle);
        this.Y.remove(Long.valueOf(j));
        this.Y.add(Long.valueOf(j));
        while (((uq7) this.y0).h() > this.Z) {
            ((uq7) this.y0).g(((Number) this.Y.remove(0)).longValue());
        }
    }

    @Override // defpackage.lrd
    public final Parcelable a() {
        switch (this.o) {
            case 0:
                SparseArray sparseArray = this.w0;
                fz6 fz6VarS = gwf.S(0, sparseArray.size());
                ArrayList arrayList = new ArrayList(q23.H(fz6VarS, 10));
                Iterator it = fz6VarS.iterator();
                while (((ez6) it).c) {
                    arrayList.add(Integer.valueOf(sparseArray.keyAt(((ez6) it).a())));
                }
                ArrayList arrayList2 = new ArrayList(arrayList);
                while (!arrayList2.isEmpty()) {
                    int iIntValue = ((Number) arrayList2.remove(p23.A(arrayList2))).intValue();
                    L(k(iIntValue), (sgc) sparseArray.get(iIntValue));
                    if (!arrayList2.isEmpty()) {
                        int iIntValue2 = ((Number) arrayList2.remove(0)).intValue();
                        L(k(iIntValue2), (sgc) sparseArray.get(iIntValue2));
                    }
                }
                fz6 fz6VarS2 = gwf.S(0, ((uq7) this.y0).h());
                ArrayList arrayList3 = new ArrayList(q23.H(fz6VarS2, 10));
                Iterator it2 = fz6VarS2.iterator();
                while (((ez6) it2).c) {
                    arrayList3.add(Long.valueOf(((uq7) this.y0).e(((ez6) it2).a())));
                }
                fz6 fz6VarS3 = gwf.S(0, ((uq7) this.y0).h());
                ArrayList arrayList4 = new ArrayList(q23.H(fz6VarS3, 10));
                Iterator it3 = fz6VarS3.iterator();
                while (((ez6) it3).c) {
                    arrayList4.add((Bundle) ((uq7) this.y0).i(((ez6) it3).a()));
                }
                return new kx3(arrayList3, arrayList4, this.Y, this.Z);
            default:
                SparseArray sparseArray2 = this.w0;
                fz6 fz6VarS4 = gwf.S(0, sparseArray2.size());
                ArrayList arrayList5 = new ArrayList(q23.H(fz6VarS4, 10));
                Iterator it4 = fz6VarS4.iterator();
                while (((ez6) it4).c) {
                    arrayList5.add(Integer.valueOf(sparseArray2.keyAt(((ez6) it4).a())));
                }
                ArrayList arrayList6 = new ArrayList(arrayList5);
                while (!arrayList6.isEmpty()) {
                    int iIntValue3 = ((Number) arrayList6.remove(p23.A(arrayList6))).intValue();
                    K(k(iIntValue3), (sgc) sparseArray2.get(iIntValue3));
                    if (!arrayList6.isEmpty()) {
                        int iIntValue4 = ((Number) arrayList6.remove(0)).intValue();
                        K(k(iIntValue4), (sgc) sparseArray2.get(iIntValue4));
                    }
                }
                fz6 fz6VarS5 = gwf.S(0, ((LongSparseArray) this.y0).size());
                ArrayList arrayList7 = new ArrayList(q23.H(fz6VarS5, 10));
                Iterator it5 = fz6VarS5.iterator();
                while (((ez6) it5).c) {
                    arrayList7.add(Long.valueOf(((LongSparseArray) this.y0).keyAt(((ez6) it5).a())));
                }
                fz6 fz6VarS6 = gwf.S(0, ((LongSparseArray) this.y0).size());
                ArrayList arrayList8 = new ArrayList(q23.H(fz6VarS6, 10));
                Iterator it6 = fz6VarS6.iterator();
                while (((ez6) it6).c) {
                    arrayList8.add((Bundle) ((LongSparseArray) this.y0).valueAt(((ez6) it6).a()));
                }
                return new ugc(arrayList7, arrayList8, this.Y, this.Z);
        }
    }

    @Override // defpackage.lrd
    public final void c(Parcelable parcelable) {
        switch (this.o) {
            case 0:
                if (parcelable instanceof kx3) {
                    this.y0 = new uq7((Object) null);
                    kx3 kx3Var = (kx3) parcelable;
                    List list = kx3Var.a;
                    Iterator it = new fz6(0, list.size() - 1, 1).iterator();
                    while (((ez6) it).c) {
                        int iA = ((ez6) it).a();
                        ((uq7) this.y0).f(((Number) list.get(iA)).longValue(), kx3Var.b.get(iA));
                    }
                    this.Y = new ArrayList(kx3Var.c);
                    this.Z = kx3Var.o;
                    break;
                }
                break;
            default:
                if (parcelable instanceof ugc) {
                    this.y0 = new LongSparseArray();
                    ugc ugcVar = (ugc) parcelable;
                    List list2 = ugcVar.a;
                    Iterator it2 = new fz6(0, list2.size() - 1, 1).iterator();
                    while (((ez6) it2).c) {
                        int iA2 = ((ez6) it2).a();
                        ((LongSparseArray) this.y0).put(((Number) list2.get(iA2)).longValue(), ugcVar.b.get(iA2));
                    }
                    this.Y = new ArrayList(ugcVar.c);
                    this.Z = ugcVar.o;
                    break;
                }
                break;
        }
    }

    @Override // defpackage.f6c
    public long k(int i) {
        return i;
    }

    @Override // defpackage.f6c
    public final void q(RecyclerView recyclerView) {
        switch (this.o) {
            case 0:
                ViewPager2 viewPager2I = I(recyclerView);
                hg0 hg0Var = new hg0(7, this);
                viewPager2I.b(hg0Var);
                this.z0 = hg0Var;
                break;
            default:
                ViewPager2 viewPager2H = H(recyclerView);
                hg0 hg0Var2 = new hg0(10, this);
                viewPager2H.b(hg0Var2);
                this.z0 = hg0Var2;
                break;
        }
    }

    @Override // defpackage.f6c
    public final void r(b7c b7cVar, int i) throws SecurityException {
        switch (this.o) {
            case 0:
                C((wgc) b7cVar, i);
                break;
            default:
                xgc xgcVar = (xgc) b7cVar;
                xgcVar.L0 = i;
                D(xgcVar, i);
                break;
        }
    }

    @Override // defpackage.f6c
    public final b7c t(ViewGroup viewGroup, int i) {
        switch (this.o) {
            case 0:
                int i2 = wgc.N0;
                az1 az1Var = new az1(viewGroup.getContext());
                WeakHashMap weakHashMap = eaf.a;
                az1Var.setId(View.generateViewId());
                az1Var.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                az1Var.setSaveEnabled(false);
                return new wgc(az1Var);
            default:
                int i3 = xgc.O0;
                az1 az1Var2 = new az1(viewGroup.getContext());
                WeakHashMap weakHashMap2 = eaf.a;
                az1Var2.setId(View.generateViewId());
                az1Var2.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                az1Var2.setSaveEnabled(false);
                return new xgc(az1Var2);
        }
    }

    @Override // defpackage.f6c
    public final void u(RecyclerView recyclerView) {
        switch (this.o) {
            case 0:
                ViewPager2 viewPager2I = I(recyclerView);
                hg0 hg0Var = (hg0) this.z0;
                if (hg0Var != null) {
                    viewPager2I.g(hg0Var);
                }
                this.z0 = null;
                break;
            default:
                ViewPager2 viewPager2H = H(recyclerView);
                hg0 hg0Var2 = (hg0) this.z0;
                if (hg0Var2 != null) {
                    viewPager2H.g(hg0Var2);
                }
                this.z0 = null;
                break;
        }
    }

    @Override // defpackage.f6c
    public final /* bridge */ /* synthetic */ boolean v(b7c b7cVar) {
        switch (this.o) {
            case 0:
                break;
            default:
                break;
        }
        return true;
    }

    @Override // defpackage.f6c
    public final void w(b7c b7cVar) throws SecurityException {
        switch (this.o) {
            case 0:
                wgc wgcVar = (wgc) b7cVar;
                if (!wgcVar.M0) {
                    C(wgcVar, wgcVar.g());
                    break;
                }
                break;
            default:
                xgc xgcVar = (xgc) b7cVar;
                if (!xgcVar.N0) {
                    D(xgcVar, xgcVar.L0);
                    break;
                }
                break;
        }
    }

    @Override // defpackage.f6c
    public final void x(b7c b7cVar) {
        switch (this.o) {
            case 0:
                wgc wgcVar = (wgc) b7cVar;
                F(wgcVar);
                wgcVar.J0.removeAllViews();
                break;
            default:
                xgc xgcVar = (xgc) b7cVar;
                G(xgcVar);
                xgcVar.J0.removeAllViews();
                break;
        }
    }

    @Override // defpackage.f6c
    public void y(b7c b7cVar) {
        switch (this.o) {
            case 0:
                wgc wgcVar = (wgc) b7cVar;
                F(wgcVar);
                sgc sgcVar = wgcVar.K0;
                if (sgcVar != null) {
                    this.X.removeChildRouter(sgcVar);
                    wgcVar.K0 = null;
                    break;
                }
                break;
            default:
                J((xgc) b7cVar);
                break;
        }
    }
}
