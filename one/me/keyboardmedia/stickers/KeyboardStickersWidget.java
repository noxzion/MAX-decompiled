package one.me.keyboardmedia.stickers;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.a24;
import defpackage.am7;
import defpackage.au9;
import defpackage.ck5;
import defpackage.dh4;
import defpackage.er7;
import defpackage.ez3;
import defpackage.fa5;
import defpackage.fe2;
import defpackage.fv4;
import defpackage.fyd;
import defpackage.g87;
import defpackage.g95;
import defpackage.gp0;
import defpackage.gw2;
import defpackage.gyd;
import defpackage.h87;
import defpackage.hyd;
import defpackage.i87;
import defpackage.it9;
import defpackage.ix0;
import defpackage.j87;
import defpackage.jjd;
import defpackage.jk0;
import defpackage.js5;
import defpackage.k77;
import defpackage.k87;
import defpackage.khb;
import defpackage.kx1;
import defpackage.l95;
import defpackage.lc3;
import defpackage.lwd;
import defpackage.lyd;
import defpackage.m7c;
import defpackage.my4;
import defpackage.n0c;
import defpackage.n3a;
import defpackage.n51;
import defpackage.pf0;
import defpackage.qod;
import defpackage.rn1;
import defpackage.ru3;
import defpackage.t77;
import defpackage.t97;
import defpackage.u68;
import defpackage.udd;
import defpackage.urd;
import defpackage.v11;
import defpackage.v77;
import defpackage.ved;
import defpackage.w09;
import defpackage.w77;
import defpackage.wed;
import defpackage.wia;
import defpackage.wn6;
import defpackage.x4a;
import defpackage.x54;
import defpackage.x5a;
import defpackage.xs7;
import defpackage.xud;
import defpackage.zsd;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import one.me.sdk.arch.Widget;
import one.me.sdk.lists.widgets.EndlessRecyclerView2;
import ru.ok.android.externcalls.sdk.api.ApiProtocol;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u0019\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0005\u0010\u000b¨\u0006\f"}, d2 = {"Lone/me/keyboardmedia/stickers/KeyboardStickersWidget;", "Lone/me/sdk/arch/Widget;", "Llc3;", "Landroid/os/Bundle;", "args", "<init>", "(Landroid/os/Bundle;)V", "", ApiProtocol.PARAM_CHAT_ID, "Linc;", "scopeId", "(JLjava/lang/String;Lx54;)V", "keyboard-media_release"}, k = 1, mv = {2, 0, 0})
/* loaded from: classes2.dex */
public final class KeyboardStickersWidget extends Widget implements lc3 {
    public static final /* synthetic */ k77[] x0 = {new khb(KeyboardStickersWidget.class, "contentRecyclerView", "getContentRecyclerView()Lone/me/sdk/lists/widgets/EndlessRecyclerView2;", 0), wn6.e(m7c.a, KeyboardStickersWidget.class, "stickersTabsRecyclerView", "getStickersTabsRecyclerView()Landroidx/recyclerview/widget/RecyclerView;", 0)};
    public final n0c X;
    public final fv4 Y;
    public final xud Z;
    public final t97 a;
    public final t97 b;
    public er7 c;
    public final n0c o;
    public final kx1 w0;

    public KeyboardStickersWidget(Bundle bundle) {
        super(bundle, 0, 2, null);
        this.a = createViewModelLazy(lyd.class, new js5(9, new fe2(bundle, 4)));
        this.b = m40getSharedViewModelcp94BC8(bundle.getString(Widget.ARG_SCOPE_ID), u68.class, null);
        this.o = viewBinding(x5a.n);
        this.X = viewBinding(x5a.o);
        t77 t77Var = t77.a;
        this.Y = new fv4(((x4a) t77Var.getAccessor().c(x4a.class)).a(), new gw2(22, this), (byte) 0);
        xud xudVar = new xud(((x4a) t77Var.getAccessor().c(x4a.class)).a(), new k87(this, bundle));
        this.Z = xudVar;
        lyd lydVarN0 = n0();
        lydVarN0.getClass();
        udd.q(lyd.class.getName(), "loadStickers");
        rn1 rn1VarC = am7.c(((zsd) lydVarN0.c.getValue()).a());
        rn1 rn1VarC2 = am7.c(((fa5) lydVarN0.X.getValue()).a());
        jk0 jk0Var = ((l95) lydVarN0.Y.getValue()).w0;
        jk0Var.getClass();
        rn1 rn1VarC3 = am7.c(new au9(new it9(jk0Var, 0), new g95(24), 3));
        wed wedVar = (wed) lydVarN0.Z.getValue();
        ez3.N(ez3.J(new ck5(ez3.r(rn1VarC, rn1VarC2, rn1VarC3, new v11(new w09(am7.c(((zsd) wedVar.a.getValue()).l), wedVar, 8), ((lwd) wedVar.b.getValue()).e, ved.w0, 4), new fyd(5, null)), new gyd(lydVarN0, null), 5), ((n3a) lydVarN0.b).b()), lydVarN0.a);
        ez3.N(new ck5(n0().y0, new g87(this, null), 5), getLifecycleScope());
        this.w0 = new kx1(xudVar, new h87(1, n0(), lyd.class, "onNewItemInFocus", "onNewItemInFocus(Lone/me/sdk/lists/adapter/ListItem;)V", 0, 0));
    }

    @Override // defpackage.lc3
    public final void i(int i, Bundle bundle) {
        if (i == x5a.g) {
            lyd lydVarN0 = n0();
            qod qodVarD = xs7.D(lydVarN0.a, ((n3a) lydVarN0.b).b(), ru3.b, new hyd(lydVarN0, null));
            lydVarN0.E0.o1(lydVarN0, lyd.F0[2], qodVarD);
        }
    }

    public final EndlessRecyclerView2 l0() {
        return (EndlessRecyclerView2) this.o.T0(this, x0[0]);
    }

    public final RecyclerView m0() {
        return (RecyclerView) this.X.T0(this, x0[1]);
    }

    public final lyd n0() {
        return (lyd) this.a.getValue();
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        FrameLayout frameLayout = new FrameLayout(getContext());
        frameLayout.setId(x5a.l);
        int iX = a24.X(44 * dh4.c().getDisplayMetrics().density);
        Continuation continuation = null;
        RecyclerView recyclerView = new RecyclerView(frameLayout.getContext(), null);
        recyclerView.setId(x5a.o);
        recyclerView.setLayoutParams(new FrameLayout.LayoutParams(-1, iX));
        int iX2 = a24.X(4 * dh4.c().getDisplayMetrics().density);
        int iX3 = a24.X(8 * dh4.c().getDisplayMetrics().density);
        recyclerView.setPadding(iX3, iX2, iX3, iX2);
        recyclerView.setClipToPadding(false);
        recyclerView.getContext();
        recyclerView.setLayoutManager(new LinearLayoutManager(0, false));
        recyclerView.setNestedScrollingEnabled(false);
        recyclerView.setItemAnimator(null);
        int i = 3;
        urd.B(new w77(i, continuation, 2), recyclerView);
        frameLayout.addView(recyclerView);
        EndlessRecyclerView2 endlessRecyclerView2 = new EndlessRecyclerView2(frameLayout.getContext(), null, 6);
        endlessRecyclerView2.setId(x5a.n);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = iX;
        endlessRecyclerView2.setLayoutParams(layoutParams);
        urd.B(new pf0(i, continuation, 7), endlessRecyclerView2);
        endlessRecyclerView2.setClipToPadding(false);
        endlessRecyclerView2.setClipChildren(false);
        int iX4 = a24.X(12 * dh4.c().getDisplayMetrics().density);
        endlessRecyclerView2.setPadding(iX4, endlessRecyclerView2.getPaddingTop(), iX4, a24.X(48 * dh4.c().getDisplayMetrics().density));
        frameLayout.addView(endlessRecyclerView2);
        return frameLayout;
    }

    @Override // defpackage.rr3
    public final void onDestroyView(View view) {
        l0().setAdapter(null);
        l0().s0(this.w0);
        m0().setAdapter(null);
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        m0().setAdapter(this.Y);
        m0().j(new n51(a24.X(2 * dh4.c().getDisplayMetrics().density), 3));
        EndlessRecyclerView2 endlessRecyclerView2L0 = l0();
        er7 er7Var = this.c;
        xud xudVar = this.Z;
        xudVar.Z = er7Var;
        int iT = gp0.t(endlessRecyclerView2L0.getContext());
        endlessRecyclerView2L0.getContext();
        GridLayoutManager gridLayoutManager = new GridLayoutManager(iT);
        gridLayoutManager.K = new v77(gridLayoutManager, xudVar);
        endlessRecyclerView2L0.setLayoutManager(gridLayoutManager);
        endlessRecyclerView2L0.j(new ix0(iT, a24.X(4 * dh4.c().getDisplayMetrics().density), 7));
        endlessRecyclerView2L0.m(this.w0);
        endlessRecyclerView2L0.m(new my4(2, this));
        endlessRecyclerView2L0.k(new i87(0, this));
        endlessRecyclerView2L0.setAdapter(xudVar);
        ez3.N(new ck5(n0().B0, new j87(this, null), 5), getViewLifecycleScope());
    }

    public KeyboardStickersWidget(long j, String str, x54 x54Var) {
        this(jjd.j(new wia("arg_key_chat_id", Long.valueOf(j)), new wia(Widget.ARG_SCOPE_ID, str)));
    }
}
