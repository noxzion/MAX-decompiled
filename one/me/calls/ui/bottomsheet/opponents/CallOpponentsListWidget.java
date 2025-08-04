package one.me.calls.ui.bottomsheet.opponents;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import defpackage.a01;
import defpackage.al1;
import defpackage.am7;
import defpackage.bh1;
import defpackage.bm3;
import defpackage.ck5;
import defpackage.cpf;
import defpackage.db1;
import defpackage.dk9;
import defpackage.ep1;
import defpackage.ez3;
import defpackage.fm;
import defpackage.g37;
import defpackage.jj7;
import defpackage.k77;
import defpackage.ka;
import defpackage.khb;
import defpackage.lv1;
import defpackage.m7c;
import defpackage.n0c;
import defpackage.n7c;
import defpackage.nea;
import defpackage.nl0;
import defpackage.o1a;
import defpackage.ob7;
import defpackage.p85;
import defpackage.r7e;
import defpackage.rnc;
import defpackage.s;
import defpackage.s16;
import defpackage.so1;
import defpackage.sy6;
import defpackage.t0c;
import defpackage.t97;
import defpackage.td1;
import defpackage.tq3;
import defpackage.ud1;
import defpackage.wn6;
import defpackage.wx3;
import defpackage.x4a;
import defpackage.xd1;
import defpackage.xk1;
import defpackage.yd1;
import defpackage.yk1;
import defpackage.yl1;
import defpackage.zd1;
import defpackage.zk1;
import kotlin.Metadata;
import one.me.sdk.arch.Widget;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lone/me/calls/ui/bottomsheet/opponents/CallOpponentsListWidget;", "Lone/me/sdk/arch/Widget;", "Ltq3;", "Lzk1;", "Ldk9;", "<init>", "()V", "calls-ui_release"}, k = 1, mv = {2, 0, 0})
/* loaded from: classes.dex */
public final class CallOpponentsListWidget extends Widget implements tq3, zk1, dk9 {
    public static final /* synthetic */ k77[] L0;
    public final nl0 A0;
    public final nl0 B0;
    public final nl0 C0;
    public final n0c D0;
    public final nl0 E0;
    public final nl0 F0;
    public final nl0 G0;
    public final r7e H0;
    public final cpf I0;
    public final nl0 J0;
    public final jj7 K0;
    public final t97 X;
    public final t97 Y;
    public final nl0 Z;
    public final t97 a;
    public final t97 b;
    public final t97 c;
    public final t97 o;
    public final t97 w0;
    public final nl0 x0;
    public final nl0 y0;
    public final nl0 z0;

    static {
        khb khbVar = new khb(CallOpponentsListWidget.class, "collapsibleHeaderContainer", "getCollapsibleHeaderContainer()Landroid/widget/LinearLayout;", 0);
        n7c n7cVar = m7c.a;
        L0 = new k77[]{khbVar, wn6.e(n7cVar, CallOpponentsListWidget.class, "toolbar", "getToolbar()Lone/me/sdk/uikit/common/toolbar/OneMeToolbar;", 0), wn6.f(CallOpponentsListWidget.class, "oneMeButtonToolStack", "getOneMeButtonToolStack()Lone/me/sdk/uikit/common/buttonstack/OneMeButtonToolStack;", 0, n7cVar), wn6.f(CallOpponentsListWidget.class, "opponentsListView", "getOpponentsListView()Landroidx/recyclerview/widget/RecyclerView;", 0, n7cVar), wn6.f(CallOpponentsListWidget.class, "titleView", "getTitleView()Landroid/widget/TextView;", 0, n7cVar), wn6.f(CallOpponentsListWidget.class, "subtitleView", "getSubtitleView()Landroid/widget/TextView;", 0, n7cVar), wn6.f(CallOpponentsListWidget.class, "titleOpponentListView", "getTitleOpponentListView()Landroid/widget/TextView;", 0, n7cVar), wn6.f(CallOpponentsListWidget.class, "titleWaitingListView", "getTitleWaitingListView()Landroid/widget/TextView;", 0, n7cVar), wn6.f(CallOpponentsListWidget.class, "searchView", "getSearchView()Landroid/widget/EditText;", 0, n7cVar), wn6.f(CallOpponentsListWidget.class, "emptyStateViewStub", "getEmptyStateViewStub()Landroid/view/ViewStub;", 0, n7cVar), wn6.f(CallOpponentsListWidget.class, "emptyStateView", "getEmptyStateView()Lone/me/sdk/uikit/common/emptyview/OneMeEmptyView;", 0, n7cVar), wn6.f(CallOpponentsListWidget.class, "appBarLayoutView", "getAppBarLayoutView()Lcom/google/android/material/appbar/AppBarLayout;", 0, n7cVar)};
    }

    public CallOpponentsListWidget() {
        super(null, 0, 3, null);
        this.a = ez3.O(3, new a01(20));
        bh1 bh1Var = bh1.a;
        this.b = bh1Var.getAccessor().d(xk1.class);
        this.c = ez3.O(3, new ud1(this, 1));
        this.o = ez3.O(3, new a01(19));
        this.X = ez3.O(3, new ud1(this, 2));
        this.Y = createViewModelLazy(td1.class, new s(16, new ud1(this, 3)));
        this.Z = binding(new ud1(this, 4));
        this.w0 = ez3.O(3, new ud1(this, 5));
        this.x0 = binding(new ud1(this, 6));
        this.y0 = binding(new ud1(this, 7));
        this.z0 = binding(new ud1(this, 8));
        this.A0 = binding(new ud1(this, 10));
        this.B0 = binding(new ud1(this, 11));
        this.C0 = binding(new ud1(this, 12));
        this.D0 = viewBinding(o1a.J0);
        this.E0 = binding(new ud1(this, 13));
        this.F0 = binding(new ud1(this, 14));
        this.G0 = binding(new ud1(this, 15));
        this.H0 = new r7e(new ud1(this, 16));
        this.I0 = new cpf(new lv1(6, this), ((x4a) bh1Var.getAccessor().c(x4a.class)).a(), 1);
        this.J0 = binding(new ud1(this, 0));
        this.K0 = new jj7(new a01(18), (s16) null, 6);
    }

    @Override // one.me.sdk.arch.Widget
    /* renamed from: getInsetsConfig */
    public final sy6 getB() {
        sy6 sy6Var = sy6.c;
        return sy6.d;
    }

    @Override // one.me.sdk.arch.Widget
    /* renamed from: getScreenDelegate */
    public final rnc getJ0() {
        return this.K0;
    }

    public final fm l0() {
        k77 k77Var = L0[11];
        return (fm) this.J0.getValue();
    }

    public final LinearLayout m0() {
        k77 k77Var = L0[0];
        return (LinearLayout) this.Z.getValue();
    }

    public final EditText n0() {
        k77 k77Var = L0[8];
        return (EditText) this.E0.getValue();
    }

    public final nea o0() {
        k77 k77Var = L0[1];
        return (nea) this.x0.getValue();
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ka kaVar = new ka(this, 2, layoutInflater);
        CoordinatorLayout coordinatorLayout = new CoordinatorLayout(getContext(), null);
        coordinatorLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        coordinatorLayout.setBackgroundColor(-15263716);
        kaVar.invoke(coordinatorLayout);
        return coordinatorLayout;
    }

    @Override // defpackage.rr3
    public final void onDestroyView(View view) {
        super.onDestroyView(view);
        bm3.r(n0());
        n0().clearFocus();
        p0().D0.a.remove(this);
        td1 td1VarP0 = p0();
        yl1 yl1Var = td1VarP0.b;
        yl1Var.getClass();
        g37 g37Var = (g37) yl1Var.h.T0(yl1Var, yl1.k[0]);
        if (g37Var != null) {
            g37Var.cancel(null);
        }
        ((ep1) ((so1) td1VarP0.x0.getValue())).G.remove(td1VarP0);
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        n0().clearFocus();
        l0().requestFocus();
        al1 al1Var = p0().D0;
        al1Var.a.add(this);
        x(al1Var.b);
        l0().a(am7.F(new db1(new p85(), this, 1), l0(), getViewLifecycleOwner()));
        t0c t0cVar = p0().F0;
        ob7 ob7Var = ob7.o;
        ez3.N(new ck5(wx3.e(t0cVar, getViewLifecycleOwner().R(), ob7Var), new xd1(null, this), 5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(p0().C0, getViewLifecycleOwner().R(), ob7Var), new yd1(null, this), 5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(p0().G0, getViewLifecycleOwner().R(), ob7Var), new zd1(null, this), 5), getViewLifecycleScope());
    }

    public final td1 p0() {
        return (td1) this.Y.getValue();
    }

    @Override // defpackage.zk1
    public final void x(yk1 yk1Var) {
        k77 k77Var = L0[5];
        ((TextView) this.B0.getValue()).setText(yk1Var != null ? yk1Var.c : null);
    }

    @Override // defpackage.tq3
    public final void y(int i, Bundle bundle) {
        p0().b.b(i, bundle);
    }
}
