package one.me.keyboardmedia.emoji;

import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.a24;
import defpackage.ck5;
import defpackage.dh4;
import defpackage.ek8;
import defpackage.ez3;
import defpackage.f;
import defpackage.fs5;
import defpackage.fv4;
import defpackage.gw2;
import defpackage.inc;
import defpackage.ix0;
import defpackage.jjd;
import defpackage.js5;
import defpackage.k77;
import defpackage.khb;
import defpackage.kx1;
import defpackage.m7c;
import defpackage.mr5;
import defpackage.n0c;
import defpackage.n51;
import defpackage.t77;
import defpackage.t97;
import defpackage.u5g;
import defpackage.u68;
import defpackage.u77;
import defpackage.urd;
import defpackage.uv4;
import defpackage.v77;
import defpackage.w77;
import defpackage.wia;
import defpackage.wn6;
import defpackage.x4a;
import defpackage.x54;
import defpackage.x5a;
import defpackage.x77;
import kotlin.Metadata;
import one.me.sdk.arch.Widget;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\b¨\u0006\t"}, d2 = {"Lone/me/keyboardmedia/emoji/KeyboardEmojiWidget;", "Lone/me/sdk/arch/Widget;", "Landroid/os/Bundle;", "args", "<init>", "(Landroid/os/Bundle;)V", "Linc;", "scopeId", "(Ljava/lang/String;Lx54;)V", "keyboard-media_release"}, k = 1, mv = {2, 0, 0})
/* loaded from: classes.dex */
public final class KeyboardEmojiWidget extends Widget {
    public static final /* synthetic */ k77[] w0 = {new khb(KeyboardEmojiWidget.class, "contentRecyclerView", "getContentRecyclerView()Landroidx/recyclerview/widget/RecyclerView;", 0), wn6.e(m7c.a, KeyboardEmojiWidget.class, "tabsRecyclerView", "getTabsRecyclerView()Landroidx/recyclerview/widget/RecyclerView;", 0)};
    public final mr5 X;
    public final fv4 Y;
    public final kx1 Z;
    public final t97 a;
    public final t97 b;
    public final n0c c;
    public final n0c o;

    public KeyboardEmojiWidget(String str, x54 x54Var) {
        this(jjd.j(new wia(Widget.ARG_SCOPE_ID, new inc(str))));
    }

    public final RecyclerView l0() {
        return (RecyclerView) this.c.T0(this, w0[0]);
    }

    public final RecyclerView m0() {
        return (RecyclerView) this.o.T0(this, w0[1]);
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        FrameLayout frameLayout = new FrameLayout(getContext());
        frameLayout.setId(x5a.b);
        int iX = a24.X(44 * dh4.c().getDisplayMetrics().density);
        RecyclerView recyclerView = new RecyclerView(frameLayout.getContext(), null);
        recyclerView.setId(x5a.d);
        recyclerView.setLayoutParams(new FrameLayout.LayoutParams(-1, iX));
        int iX2 = a24.X(4 * dh4.c().getDisplayMetrics().density);
        int iX3 = a24.X(8 * dh4.c().getDisplayMetrics().density);
        recyclerView.setPadding(iX3, iX2, iX3, iX2);
        recyclerView.setClipToPadding(false);
        recyclerView.getContext();
        recyclerView.setLayoutManager(new LinearLayoutManager(0, false));
        recyclerView.setNestedScrollingEnabled(false);
        urd.B(new w77(3, null, 0), recyclerView);
        frameLayout.addView(recyclerView);
        RecyclerView recyclerView2 = new RecyclerView(frameLayout.getContext(), null);
        recyclerView2.setId(x5a.c);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = iX;
        recyclerView2.setLayoutParams(layoutParams);
        urd.B(new w77(3, null, 1), recyclerView2);
        recyclerView2.setClipToPadding(false);
        recyclerView2.setClipChildren(false);
        recyclerView2.setItemAnimator(null);
        int iX4 = a24.X(12 * dh4.c().getDisplayMetrics().density);
        recyclerView2.setPadding(iX4, recyclerView2.getPaddingTop(), iX4, a24.X(48 * dh4.c().getDisplayMetrics().density));
        frameLayout.addView(recyclerView2);
        return frameLayout;
    }

    @Override // defpackage.rr3
    public final void onDestroyView(View view) {
        l0().setAdapter(null);
        l0().s0(this.Z);
        m0().setAdapter(null);
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        m0().setAdapter(this.Y);
        m0().j(new n51(a24.X(2 * dh4.c().getDisplayMetrics().density), 3));
        RecyclerView recyclerViewL0 = l0();
        int iX = a24.X(32 * dh4.c().getDisplayMetrics().density);
        int iX2 = a24.X(12 * dh4.c().getDisplayMetrics().density);
        int iX3 = a24.X(11 * dh4.c().getDisplayMetrics().density);
        int i = (recyclerViewL0.getContext().getResources().getDisplayMetrics().widthPixels - (iX2 * 2)) / (iX + iX3);
        if (i < 1) {
            i = 1;
        }
        v77 v77Var = new v77(this, recyclerViewL0);
        recyclerViewL0.getContext();
        GridLayoutManager gridLayoutManager = new GridLayoutManager(i);
        gridLayoutManager.K = v77Var;
        recyclerViewL0.setLayoutManager(gridLayoutManager);
        recyclerViewL0.m(this.Z);
        recyclerViewL0.j(new ix0(i, iX3, 1));
        recyclerViewL0.setAdapter(this.X);
        ez3.N(new ck5(((uv4) this.a.getValue()).Z, new x77(this, null), 5), getViewLifecycleScope());
    }

    public KeyboardEmojiWidget(Bundle bundle) {
        super(bundle, 0, 2, null);
        t97 t97VarCreateViewModelLazy = createViewModelLazy(uv4.class, new js5(8, new fs5(27)));
        this.a = t97VarCreateViewModelLazy;
        Object objE = ek8.E(bundle, Widget.ARG_SCOPE_ID, inc.class);
        if (objE != null) {
            this.b = m40getSharedViewModelcp94BC8(((inc) ((Parcelable) objE)).a, u68.class, null);
            this.c = viewBinding(x5a.c);
            this.o = viewBinding(x5a.d);
            t77 t77Var = t77.a;
            mr5 mr5Var = new mr5(((x4a) t77Var.getAccessor().c(x4a.class)).a(), new u5g(16, this), 6);
            this.X = mr5Var;
            this.Y = new fv4(((x4a) t77Var.getAccessor().c(x4a.class)).a(), new gw2(21, this));
            this.Z = new kx1(mr5Var, new f(1, (uv4) t97VarCreateViewModelLazy.getValue(), uv4.class, "onNewItemInFocus", "onNewItemInFocus(Lone/me/sdk/lists/adapter/ListItem;)V", 0, 29));
            ez3.N(new ck5(((uv4) t97VarCreateViewModelLazy.getValue()).y0, new u77(this, null), 5), getLifecycleScope());
            return;
        }
        throw new IllegalArgumentException(wn6.i("No value passed for key arg_key_scope_id of type ", inc.class.getSimpleName(), " in bundle").toString());
    }
}
