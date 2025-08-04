package one.me.chats.tab;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.b;
import androidx.viewpager2.widget.ViewPager2;
import defpackage.a24;
import defpackage.a30;
import defpackage.aea;
import defpackage.ck;
import defpackage.ck5;
import defpackage.cr5;
import defpackage.eja;
import defpackage.ez3;
import defpackage.f03;
import defpackage.f2a;
import defpackage.f6c;
import defpackage.fea;
import defpackage.fn6;
import defpackage.g37;
import defpackage.gw2;
import defpackage.h2a;
import defpackage.hd1;
import defpackage.hda;
import defpackage.hea;
import defpackage.hg0;
import defpackage.hhd;
import defpackage.hk2;
import defpackage.hw2;
import defpackage.iea;
import defpackage.iw2;
import defpackage.jjd;
import defpackage.jw2;
import defpackage.k77;
import defpackage.khb;
import defpackage.lma;
import defpackage.lu7;
import defpackage.m7c;
import defpackage.n06;
import defpackage.n0c;
import defpackage.n1g;
import defpackage.n7c;
import defpackage.nea;
import defpackage.nma;
import defpackage.o23;
import defpackage.ob7;
import defpackage.oma;
import defpackage.ox3;
import defpackage.phc;
import defpackage.qg9;
import defpackage.qna;
import defpackage.qp2;
import defpackage.qs5;
import defpackage.qt5;
import defpackage.raa;
import defpackage.re3;
import defpackage.rh2;
import defpackage.rr3;
import defpackage.sgc;
import defpackage.swb;
import defpackage.sy6;
import defpackage.t97;
import defpackage.th2;
import defpackage.tn7;
import defpackage.tp2;
import defpackage.u5a;
import defpackage.udd;
import defpackage.uld;
import defpackage.uq7;
import defpackage.us8;
import defpackage.vgc;
import defpackage.wia;
import defpackage.wn6;
import defpackage.wr7;
import defpackage.wx3;
import defpackage.x87;
import defpackage.xg9;
import defpackage.xr7;
import defpackage.xs7;
import defpackage.zf0;
import defpackage.zv;
import kotlin.Metadata;
import one.me.chats.list.ChatsListWidget;
import one.me.pinbars.PinBarsWidget;
import one.me.sdk.arch.Widget;
import one.me.sdk.lists.widgets.EndlessRecyclerView2;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u0013\b\u0016\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0005\u0010\t¨\u0006\n"}, d2 = {"Lone/me/chats/tab/ChatsTabWidget;", "Lone/me/sdk/arch/Widget;", "Lqg9;", "Landroid/os/Bundle;", "args", "<init>", "(Landroid/os/Bundle;)V", "", "folderId", "(Ljava/lang/String;)V", "chats-list_release"}, k = 1, mv = {2, 0, 0})
@SuppressLint({"ValidController"})
/* loaded from: classes.dex */
public final class ChatsTabWidget extends Widget implements qg9 {
    public static final /* synthetic */ k77[] F0;
    public ox3 A0;
    public final a30 B0;
    public final int C0;
    public final qs5 D0;
    public g37 E0;
    public final t97 X;
    public final n0c Y;
    public final n0c Z;
    public final sy6 a;
    public final String b;
    public cr5 c;
    public final t97 o;
    public final n0c w0;
    public final n0c x0;
    public final t97 y0;
    public final t97 z0;

    static {
        khb khbVar = new khb(ChatsTabWidget.class, "toolbar", "getToolbar()Lone/me/sdk/uikit/common/toolbar/OneMeToolbar;", 0);
        n7c n7cVar = m7c.a;
        F0 = new k77[]{khbVar, wn6.e(n7cVar, ChatsTabWidget.class, "foldersTabs", "getFoldersTabs()Lone/me/common/tablayout/OneMeTabLayout;", 0), wn6.f(ChatsTabWidget.class, "foldersViewPager", "getFoldersViewPager()Landroidx/viewpager2/widget/ViewPager2;", 0, n7cVar), wn6.f(ChatsTabWidget.class, "pinbarsContainer", "getPinbarsContainer()Landroid/view/ViewGroup;", 0, n7cVar)};
    }

    public ChatsTabWidget(String str) {
        this(jjd.j(new wia("folder_id", str)));
    }

    @Override // one.me.sdk.arch.Widget
    /* renamed from: getInsetsConfig, reason: from getter */
    public final sy6 getA() {
        return this.a;
    }

    public final hda l0() {
        return (hda) this.Z.T0(this, F0[1]);
    }

    public final ViewPager2 m0() {
        return (ViewPager2) this.w0.T0(this, F0[2]);
    }

    public final nea n0() {
        return (nea) this.Y.T0(this, F0[0]);
    }

    public final qt5 o0() {
        return (qt5) this.y0.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0091  */
    @Override // defpackage.rr3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onChangeEnded(defpackage.wr3 r12, defpackage.xr3 r13) {
        /*
            Method dump skipped, instructions count: 271
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: one.me.chats.tab.ChatsTabWidget.onChangeEnded(wr3, xr3):void");
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ConstraintLayout constraintLayout = new ConstraintLayout(layoutInflater.getContext());
        constraintLayout.setId(f2a.c);
        nea neaVar = new nea(constraintLayout.getContext(), 6);
        int i = f2a.j;
        neaVar.setId(i);
        neaVar.setTransitionName(neaVar.getContext().getString(h2a.q));
        neaVar.setForm(fea.b);
        re3 re3Var = new re3(-1, -2);
        re3Var.i = 0;
        int i2 = f2a.e;
        re3Var.k = i2;
        re3Var.e = 0;
        re3Var.h = 0;
        neaVar.setLayoutParams(re3Var);
        neaVar.setTitle(h2a.p);
        neaVar.setRightActions(new aea(new iea(new lu7()), new hea(phc.M0, 0, new hd1(28), 14)));
        raa searchView = neaVar.getSearchView();
        if (searchView != null) {
            searchView.setExpandable(false);
        }
        constraintLayout.addView(neaVar);
        hda hdaVar = new hda(constraintLayout.getContext(), null);
        hdaVar.setId(i2);
        hdaVar.setTabMode(0);
        re3 re3Var2 = new re3(0, -2);
        re3Var2.j = i;
        int i3 = f2a.f;
        re3Var2.k = i3;
        re3Var2.e = 0;
        re3Var2.h = 0;
        hdaVar.setLayoutParams(re3Var2);
        constraintLayout.addView(hdaVar);
        View viewB = x87.b(constraintLayout.getContext());
        viewB.setId(i3);
        re3 re3Var3 = new re3(0, -2);
        re3Var3.j = i2;
        int i4 = f2a.d;
        re3Var3.k = i4;
        re3Var3.e = 0;
        re3Var3.h = 0;
        constraintLayout.addView(viewB, re3Var3);
        ViewPager2 viewPager2 = new ViewPager2(constraintLayout.getContext());
        viewPager2.setId(i4);
        re3 re3Var4 = new re3(0, 0);
        re3Var4.I = 1.0f;
        re3Var4.j = i3;
        re3Var4.l = 0;
        re3Var4.e = 0;
        re3Var4.h = 0;
        viewPager2.setLayoutParams(re3Var4);
        swb.r(viewPager2);
        constraintLayout.addView(viewPager2);
        return constraintLayout;
    }

    @Override // defpackage.rr3
    public final void onDestroyView(View view) {
        String str = this.b;
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, str, us8.k("ONEME-6453|chats_list_lf | tabs view destroy. Scope isActive: ", n1g.A(getLifecycleScope())), null);
        }
        ox3 ox3Var = this.A0;
        if (ox3Var != null) {
            ox3Var.c();
        }
        this.A0 = null;
        this.c = null;
    }

    @Override // one.me.sdk.arch.Widget
    public final void onUpdateArgs(Bundle bundle, Bundle bundle2) {
        super.onUpdateArgs(bundle, bundle2);
        o0().q(bundle2.getString("folder_id"));
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        String str = this.b;
        fn6 fn6Var = udd.e;
        Bundle bundle = null;
        byte b = 0;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, str, us8.k("ONEME-6453|chats_list_lf | tabs view created. Scope isActive: ", n1g.A(getLifecycleScope())), null);
        }
        m0().setAdapter(this.D0);
        qs5 qs5Var = this.D0;
        qs5Var.Z = 0;
        while (((uq7) qs5Var.y0).h() > qs5Var.Z) {
            ((uq7) qs5Var.y0).g(((Number) qs5Var.Y.remove(0)).longValue());
        }
        m0().setOffscreenPageLimit(this.C0);
        ox3 ox3VarB = this.B0.b(l0(), m0(), new gw2(0, this), new zv(2, this, ChatsTabWidget.class, "handleLongClickOnFolderTab", "handleLongClickOnFolderTab(Landroid/view/View;Lone/me/common/tablayout/model/OneMeBaseTabItemModel;)V", 0, 12));
        ox3VarB.a();
        this.A0 = ox3VarB;
        ez3.N(new ck5(o0().x0, new jw2(null, this), 5), getViewLifecycleScope());
        ViewPager2 viewPager2M0 = m0();
        View childAt = viewPager2M0.getChildAt(0);
        RecyclerView recyclerView = childAt instanceof RecyclerView ? (RecyclerView) childAt : null;
        int i = 1;
        if (recyclerView != null) {
            recyclerView.setItemAnimator(null);
            recyclerView.setHasFixedSize(true);
        }
        viewPager2M0.b(new hg0(4, this));
        if (this.D0.D0.size() > 0) {
            viewPager2M0.measure(View.MeasureSpec.makeMeasureSpec(viewPager2M0.getContext().getResources().getDisplayMetrics().widthPixels, 1073741824), View.MeasureSpec.makeMeasureSpec(viewPager2M0.getContext().getResources().getDisplayMetrics().heightPixels, 1073741824));
            if (this.D0.D0.size() > 1) {
                p0(1);
            }
        }
        sgc childRouter = getChildRouter((ViewGroup) this.x0.T0(this, F0[3]));
        childRouter.e = 1;
        childRouter.Q(false);
        if (!childRouter.n()) {
            PinBarsWidget pinBarsWidget = new PinBarsWidget(bundle, i, b == true ? 1 : 0);
            pinBarsWidget.setRetainViewMode(getRetainViewMode());
            childRouter.R(n06.f(pinBarsWidget, null, null));
        }
        view.addOnAttachStateChangeListener(new ck(2, this));
        o0().q(getArgs().getString("folder_id"));
        ez3.N(new ck5(wx3.e(o0().z0, getViewLifecycleOwner().R(), ob7.X), new iw2(null, this), 5), getViewLifecycleScope());
    }

    public final void p0(int i) {
        vgc vgcVar;
        sgc sgcVar = (sgc) this.D0.w0.get(i);
        rr3 rr3Var = (sgcVar == null || (vgcVar = (vgc) o23.X(sgcVar.e())) == null) ? null : vgcVar.a;
        ChatsListWidget chatsListWidget = rr3Var instanceof ChatsListWidget ? (ChatsListWidget) rr3Var : null;
        if (chatsListWidget == null) {
            return;
        }
        String str = this.b;
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            tn7 tn7Var = tn7.X;
            View view = chatsListWidget.getView();
            Integer numValueOf = view != null ? Integer.valueOf(view.getMeasuredWidth()) : null;
            View view2 = chatsListWidget.getView();
            fn6Var.d(tn7Var, str, "ONEME-6873|chats_list_page_state | root width:" + numValueOf + ", root height:" + (view2 != null ? Integer.valueOf(view2.getMeasuredHeight()) : null), null);
        }
        if (chatsListWidget.getView() == null || hhd.f(chatsListWidget.b, "all.chat.folder")) {
            return;
        }
        int measuredWidth = chatsListWidget.n0().getMeasuredWidth();
        int measuredHeight = chatsListWidget.n0().getMeasuredHeight();
        f6c adapter = chatsListWidget.n0().getAdapter();
        Integer numValueOf2 = adapter != null ? Integer.valueOf(adapter.j()) : null;
        int childCount = chatsListWidget.n0().getChildCount();
        EndlessRecyclerView2 endlessRecyclerView2N0 = chatsListWidget.n0();
        boolean z = false;
        int i2 = 0;
        while (true) {
            if (i2 >= endlessRecyclerView2N0.getChildCount()) {
                break;
            }
            int i3 = i2 + 1;
            View childAt = endlessRecyclerView2N0.getChildAt(i2);
            if (childAt == null) {
                throw new IndexOutOfBoundsException();
            }
            if (childAt.isAttachedToWindow()) {
                z = true;
                break;
            }
            i2 = i3;
        }
        String str2 = chatsListWidget.a;
        fn6 fn6Var2 = udd.e;
        if (fn6Var2 != null && fn6Var2.c()) {
            tn7 tn7Var2 = tn7.X;
            String str3 = chatsListWidget.b;
            StringBuilder sb = new StringBuilder("ONEME-6873|chats_list_page_state | chats list state. folderId:");
            sb.append(str3);
            sb.append(" | width:");
            sb.append(measuredWidth);
            sb.append("|height:");
            th2.l(sb, measuredHeight, " | child:", childCount, "|childAttached:");
            sb.append(z);
            sb.append("|adapterCount:");
            sb.append(numValueOf2);
            fn6Var2.d(tn7Var2, str2, sb.toString(), null);
        }
    }

    public final eja q0() {
        return new eja(uld.Y, Long.valueOf(m0().getCurrentItem() == 0 ? 1L : 2L), 3);
    }

    public ChatsTabWidget(Bundle bundle) {
        super(bundle, 0, 2, null);
        this.a = sy6.d;
        String name = ChatsTabWidget.class.getName();
        this.b = name;
        this.o = zf0.a.getAccessor().d(qna.class);
        tp2 tp2Var = tp2.a;
        this.X = tp2Var.getAccessor().d(f03.class);
        this.Y = viewBinding(f2a.j);
        this.Z = viewBinding(f2a.e);
        this.w0 = viewBinding(f2a.d);
        this.x0 = viewBinding(f2a.f);
        this.y0 = createViewModelLazy(qt5.class, new rh2(19, new hk2(14)));
        this.z0 = tp2Var.getAccessor().d(xg9.class);
        this.B0 = new a30(tp2Var.c().a(), 5);
        this.C0 = 3;
        b bVar = new b();
        bVar.setMaxRecycledViews(qp2.a, 30);
        bVar.setMaxRecycledViews(qp2.b, 15);
        double d = 10 * 1.5d;
        bVar.setMaxRecycledViews(f2a.u, a24.W(d));
        bVar.setMaxRecycledViews(f2a.v, a24.W(d));
        bVar.setMaxRecycledViews(u5a.c, 3);
        this.D0 = new qs5(this, bVar, qs5.E0);
        xr7 xr7VarB = tp2Var.b();
        xr7VarB.getClass();
        oma omaVar = oma.FOLDERS_INIT_TO_RENDER;
        xr7VarB.e.k(omaVar, new nma(omaVar, SystemClock.elapsedRealtime()));
        xr7VarB.f.put(lma.EVENT_OPEN_CHATS, xs7.E(xr7VarB.d, null, null, new wr7(xr7VarB, null), 3));
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, name, us8.k("ONEME-6453|chats_list_lf | tabs subscribe on new data. Scope isActive: ", n1g.A(getLifecycleScope())), null);
        }
        ez3.N(new ck5(o0().x0, new hw2(null, this), 5), getLifecycleScope());
    }
}
