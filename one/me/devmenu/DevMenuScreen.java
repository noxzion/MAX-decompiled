package one.me.devmenu;

import android.annotation.SuppressLint;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout$ScrollingViewBehavior;
import defpackage.a24;
import defpackage.b7d;
import defpackage.bk;
import defpackage.ck5;
import defpackage.cpb;
import defpackage.dh4;
import defpackage.dm;
import defpackage.ez3;
import defpackage.f7d;
import defpackage.fea;
import defpackage.ff4;
import defpackage.fm;
import defpackage.fzc;
import defpackage.g7d;
import defpackage.hhd;
import defpackage.hk7;
import defpackage.i41;
import defpackage.if4;
import defpackage.k23;
import defpackage.k77;
import defpackage.kf4;
import defpackage.l9a;
import defpackage.lf4;
import defpackage.n06;
import defpackage.nea;
import defpackage.nf4;
import defpackage.nt3;
import defpackage.o23;
import defpackage.o7d;
import defpackage.p23;
import defpackage.pf0;
import defpackage.pf4;
import defpackage.pj5;
import defpackage.q23;
import defpackage.rf0;
import defpackage.rr3;
import defpackage.rzc;
import defpackage.sgc;
import defpackage.sle;
import defpackage.sqc;
import defpackage.sy6;
import defpackage.t13;
import defpackage.urd;
import defpackage.vda;
import defpackage.vgc;
import defpackage.vq7;
import defpackage.w14;
import defpackage.w6d;
import defpackage.x14;
import defpackage.y14;
import defpackage.yb9;
import defpackage.ygc;
import defpackage.z14;
import defpackage.z6d;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ForkJoinPool;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import one.me.devmenu.utils.LongValueBottomSheet;
import one.me.sdk.bottomsheet.BottomSheetWidget;
import one.me.sdk.sections.SectionRecyclerWidget;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lone/me/devmenu/DevMenuScreen;", "Lone/me/sdk/sections/SectionRecyclerWidget;", "Lf7d;", "Lvq7;", "<init>", "()V", "dev-menu_playGoogleRelease"}, k = 1, mv = {2, 0, 0})
@SuppressLint({"ValidController"})
/* loaded from: classes.dex */
public final class DevMenuScreen extends SectionRecyclerWidget implements f7d, vq7 {
    public static final /* synthetic */ int x0 = 0;
    public final g7d X;
    public final i41 Y;
    public final List Z;
    public final sy6 o;
    public final yb9 w0;

    public DevMenuScreen() {
        ForkJoinPool forkJoinPoolCommonPool = ForkJoinPool.commonPool();
        this.o = sy6.d;
        this.X = new g7d(this, forkJoinPoolCommonPool);
        this.Y = new i41(forkJoinPoolCommonPool, 5);
        this.Z = ff4.a.getAccessor().a(pf4.class);
        this.w0 = new yb9();
    }

    public static o7d o0(DevMenuScreen devMenuScreen, z14 z14Var, int i, int i2, int i3) {
        int i4 = (i3 & 8) != 0 ? z14Var.c : i2;
        devMenuScreen.getClass();
        b7d z6dVar = null;
        Integer numValueOf = i4 != 0 ? Integer.valueOf(i4) : null;
        w14 w14Var = w14.f;
        n06 n06Var = z14Var.e;
        if (!hhd.f(n06Var, w14Var)) {
            if (hhd.f(n06Var, x14.f)) {
                z6dVar = w6d.a;
            } else {
                if (!(n06Var instanceof y14)) {
                    throw new NoWhenBranchMatchedException();
                }
                z6dVar = new z6d(((y14) n06Var).f, true);
            }
        }
        return new o7d(z14Var.a, i, z14Var.b, null, null, numValueOf, z6dVar, null, z14Var.d, 0, null, 1688);
    }

    @Override // defpackage.f7d
    public final void W(long j, boolean z) {
        Object next;
        List<pf4> list = this.Z;
        if ((list instanceof Collection) && list.isEmpty()) {
            return;
        }
        for (pf4 pf4Var : list) {
            Iterator it = ((Iterable) pf4Var.c().getValue()).iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((z14) next).a == j) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            z14 z14Var = (z14) next;
            if (z14Var != null) {
                pf4Var.d(z14Var);
                return;
            }
        }
    }

    @Override // one.me.sdk.arch.Widget
    /* renamed from: getInsetsConfig, reason: from getter */
    public final sy6 getB() {
        return this.o;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.f7d
    public final void h(long j) {
        Object next;
        List<pf4> list = this.Z;
        if ((list instanceof Collection) && list.isEmpty()) {
            return;
        }
        for (pf4 pf4Var : list) {
            Iterator it = ((Iterable) pf4Var.c().getValue()).iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((z14) next).a == j) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            z14 z14Var = (z14) next;
            if (z14Var != null) {
                if (!(pf4Var instanceof rzc)) {
                    pf4Var.d(z14Var);
                    return;
                }
                k77[] k77VarArr = BottomSheetWidget.B0;
                rzc rzcVar = (rzc) pf4Var;
                LongValueBottomSheet longValueBottomSheet = new LongValueBottomSheet(((sqc) rzcVar.e.getValue()).n(rzcVar.a), z14Var.a, rzcVar.c);
                longValueBottomSheet.setTargetController(this);
                rr3 parentController = this;
                while (parentController.getParentController() != null) {
                    parentController = parentController.getParentController();
                }
                ygc ygcVar = parentController instanceof ygc ? (ygc) parentController : null;
                sgc sgcVarS = ygcVar != null ? ygcVar.S() : null;
                longValueBottomSheet.y0(this);
                if (sgcVarS != null) {
                    vgc vgcVar = new vgc(longValueBottomSheet, null, null, null, false, -1);
                    rf0.k(false, vgcVar, true, "BottomSheetWidget");
                    sgcVarS.G(vgcVar);
                    return;
                }
                return;
            }
        }
    }

    @Override // one.me.sdk.sections.SectionRecyclerWidget
    /* renamed from: l0, reason: from getter */
    public final i41 getY() {
        return this.Y;
    }

    @Override // one.me.sdk.sections.SectionRecyclerWidget
    /* renamed from: m0, reason: from getter */
    public final g7d getX() {
        return this.X;
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        CoordinatorLayout coordinatorLayout = new CoordinatorLayout(getContext(), null);
        coordinatorLayout.setId(cpb.oneme_devmenu_screen_view);
        fm fmVar = new fm(coordinatorLayout.getContext());
        fmVar.setId(cpb.oneme_devmenu_screen_view_appbar);
        fmVar.setElevation(0.0f);
        fmVar.setBackgroundColor(0);
        fmVar.setOutlineProvider(null);
        Toolbar toolbar = new Toolbar(fmVar.getContext(), null);
        toolbar.setElevation(0.0f);
        toolbar.setId(cpb.oneme_devmenu_screen_view_toolbar);
        toolbar.setLayoutParams(new k23(-1, -2));
        toolbar.setNavigationIcon((Drawable) null);
        toolbar.u(0, 0);
        nea neaVar = new nea(toolbar.getContext(), 6);
        neaVar.setForm(fea.a);
        neaVar.setTextShimmerEnabled(false);
        neaVar.setId(cpb.oneme_devmenu_screen_view_oneme_toolbar);
        neaVar.setTitle("Dev menu");
        neaVar.setLeftActions(new vda(new t13(12)));
        toolbar.addView(neaVar, new sle(-1));
        fmVar.addView(toolbar, new dm(-1, -2));
        coordinatorLayout.addView(fmVar, new nt3(-1, -2));
        coordinatorLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        View viewN0 = n0(16);
        nt3 nt3Var = new nt3(-1, -1);
        nt3Var.setMargins(((ViewGroup.MarginLayoutParams) nt3Var).leftMargin, a24.X(12 * dh4.c().getDisplayMetrics().density), ((ViewGroup.MarginLayoutParams) nt3Var).rightMargin, a24.X(64 * dh4.c().getDisplayMetrics().density));
        nt3Var.b(new AppBarLayout$ScrollingViewBehavior(coordinatorLayout.getContext(), null));
        coordinatorLayout.addView(viewN0, nt3Var);
        urd.B(new pf0(3, (Continuation) null, 4), coordinatorLayout);
        return coordinatorLayout;
    }

    @Override // defpackage.rr3
    public final void onDestroy() {
        super.onDestroy();
        Iterator it = this.Z.iterator();
        while (it.hasNext()) {
            ((pf4) it.next()).b();
        }
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        ArrayList arrayList = new ArrayList();
        List list = this.Z;
        for (Object obj : list) {
            pf4 pf4Var = (pf4) obj;
            if ((pf4Var instanceof hk7) || (pf4Var instanceof fzc) || (pf4Var instanceof rzc)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            z14 z14Var = (z14) o23.X((List) ((pf4) it.next()).c().getValue());
            if (z14Var != null) {
                arrayList2.add(z14Var);
            }
        }
        List<z14> listM0 = o23.m0(arrayList2, new if4(new bk(8, this), 0));
        ArrayList arrayList3 = new ArrayList(q23.H(listM0, 10));
        for (z14 z14Var2 : listM0) {
            this.w0.f(z14Var2.a, z14Var2);
            int i = z14Var2.c;
            if (i == 0) {
                i = l9a.t;
            }
            arrayList3.add(o0(this, z14Var2, 0, i, 6));
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj2 : list) {
            pf4 pf4Var2 = (pf4) obj2;
            if (!(pf4Var2 instanceof hk7) && !(pf4Var2 instanceof fzc) && !(pf4Var2 instanceof rzc)) {
                arrayList4.add(obj2);
            }
        }
        ArrayList arrayList5 = new ArrayList(q23.H(arrayList4, 10));
        Iterator it2 = arrayList4.iterator();
        int i2 = 0;
        while (it2.hasNext()) {
            Object next = it2.next();
            int i3 = i2 + 1;
            if (i2 < 0) {
                p23.G();
                throw null;
            }
            arrayList5.add(new nf4(((pf4) next).c(), this, i2));
            i2 = i3;
        }
        ez3.N(new ck5(new kf4((pj5[]) o23.s0(arrayList5).toArray(new pj5[0]), 0), new lf4(this, arrayList3, null), 5), getLifecycleScope());
    }
}
