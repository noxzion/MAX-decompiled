package one.me.chats.list;

import android.content.Intent;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.b;
import defpackage.a24;
import defpackage.aic;
import defpackage.ak3;
import defpackage.b85;
import defpackage.c3d;
import defpackage.cic;
import defpackage.ck5;
import defpackage.cpf;
import defpackage.dh4;
import defpackage.e3;
import defpackage.e52;
import defpackage.e7c;
import defpackage.es5;
import defpackage.ete;
import defpackage.ez3;
import defpackage.f0d;
import defpackage.f2a;
import defpackage.f6c;
import defpackage.fn6;
import defpackage.fu2;
import defpackage.fv4;
import defpackage.g37;
import defpackage.gk3;
import defpackage.gp0;
import defpackage.gu2;
import defpackage.hc9;
import defpackage.hhd;
import defpackage.hj2;
import defpackage.hk2;
import defpackage.hk3;
import defpackage.hq2;
import defpackage.hr1;
import defpackage.ht2;
import defpackage.hwf;
import defpackage.i22;
import defpackage.i41;
import defpackage.iq;
import defpackage.iu2;
import defpackage.jj7;
import defpackage.jjd;
import defpackage.jr;
import defpackage.jrf;
import defpackage.jt2;
import defpackage.ju2;
import defpackage.k6c;
import defpackage.k77;
import defpackage.ka;
import defpackage.khb;
import defpackage.kl3;
import defpackage.km4;
import defpackage.kme;
import defpackage.ku2;
import defpackage.l;
import defpackage.l05;
import defpackage.lc3;
import defpackage.lk3;
import defpackage.lu2;
import defpackage.luf;
import defpackage.m7c;
import defpackage.mq3;
import defpackage.mr5;
import defpackage.mu2;
import defpackage.n0c;
import defpackage.n1g;
import defpackage.n3a;
import defpackage.nl0;
import defpackage.nma;
import defpackage.nu2;
import defpackage.ob7;
import defpackage.oi8;
import defpackage.oma;
import defpackage.ou2;
import defpackage.p4a;
import defpackage.pu2;
import defpackage.ql2;
import defpackage.qna;
import defpackage.qod;
import defpackage.qu2;
import defpackage.r7e;
import defpackage.rh2;
import defpackage.ru2;
import defpackage.ru3;
import defpackage.s07;
import defpackage.s59;
import defpackage.s93;
import defpackage.sn3;
import defpackage.sr2;
import defpackage.t52;
import defpackage.t61;
import defpackage.t93;
import defpackage.t97;
import defpackage.taf;
import defpackage.tj5;
import defpackage.tn7;
import defpackage.tp2;
import defpackage.tq3;
import defpackage.udd;
import defpackage.ur5;
import defpackage.urd;
import defpackage.us8;
import defpackage.v9a;
import defpackage.w07;
import defpackage.w84;
import defpackage.wia;
import defpackage.wx3;
import defpackage.xf0;
import defpackage.xob;
import defpackage.xr7;
import defpackage.xs7;
import defpackage.yqd;
import defpackage.zf0;
import defpackage.zi1;
import defpackage.zu2;
import defpackage.zx1;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import one.me.sdk.arch.Widget;
import one.me.sdk.lists.widgets.EndlessRecyclerView2;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006B\u000f\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nB\u0011\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\t\u0010\r¨\u0006\u000e"}, d2 = {"Lone/me/chats/list/ChatsListWidget;", "Lone/me/sdk/arch/Widget;", "Ltq3;", "Llc3;", "Lsn3;", "Lb85;", "Lw07;", "Landroid/os/Bundle;", "args", "<init>", "(Landroid/os/Bundle;)V", "", "folderId", "(Ljava/lang/String;)V", "chats-list_release"}, k = 1, mv = {2, 0, 0})
/* loaded from: classes.dex */
public final class ChatsListWidget extends Widget implements tq3, lc3, sn3, b85, w07 {
    public static final /* synthetic */ k77[] O0 = {new hc9(ChatsListWidget.class, "selectedChatIdForAction", "getSelectedChatIdForAction()Ljava/lang/Long;"), c3d.g(m7c.a, ChatsListWidget.class, "selectedContactIdForAction", "getSelectedContactIdForAction()Ljava/lang/Long;"), new khb(ChatsListWidget.class, "recyclerView", "getRecyclerView()Lone/me/sdk/lists/widgets/EndlessRecyclerView2;", 0), new khb(ChatsListWidget.class, "emptyView", "getEmptyView()Lone/me/sdk/uikit/common/emptyview/OneMeEmptyView;", 0), new hc9(ChatsListWidget.class, "contextMenuJob", "getContextMenuJob()Lkotlinx/coroutines/Job;"), new khb(ChatsListWidget.class, "chatsListRecyclerViewAnalyticsListener", "getChatsListRecyclerViewAnalyticsListener()Lone/me/chats/list/ChatsListRecyclerViewAnalyticsListener;", 0)};
    public final nl0 A0;
    public final r7e B0;
    public b C0;
    public final fv4 D0;
    public final mr5 E0;
    public final cpf F0;
    public final cpf G0;
    public final i41 H0;
    public final ur5 I0;
    public final t93 J0;
    public final e3 K0;
    public final t97 L0;
    public final nl0 M0;
    public final xr7 N0;
    public final r7e X;
    public final t97 Y;
    public final t97 Z;
    public final String a;
    public final String b;
    public final jr c;
    public final jr o;
    public final t97 w0;
    public kme x0;
    public final ExecutorService y0;
    public final n0c z0;

    public ChatsListWidget(String str) {
        this(jjd.j(new wia("folder.id.key", str)));
    }

    public static final void l0(ChatsListWidget chatsListWidget, mq3 mq3Var) {
        chatsListWidget.getClass();
        float f = -6;
        mq3Var.c(new Rect(a24.X(dh4.c().getDisplayMetrics().density * f), 0, a24.X(f * dh4.c().getDisplayMetrics().density), 0), 0.0f);
    }

    @Override // defpackage.w07
    public final void A(s07 s07Var) {
        int iOrdinal = s07Var.ordinal();
        if (iOrdinal == 0) {
            zu2.c.P1().b(":invite/phone", null);
        } else if (iOrdinal == 1) {
            zu2.c.P1().b(":invite/qr", null);
        } else {
            if (iOrdinal != 2) {
                throw new NoWhenBranchMatchedException();
            }
            ((ak3) this.B0.getValue()).a(requireActivity());
        }
    }

    @Override // defpackage.lc3
    public final void i(int i, Bundle bundle) {
        boolean z = false;
        if (i == xob.oneme_saved_messages_clear_history) {
            fu2 fu2VarO0 = o0();
            t52 t52VarT = fu2VarO0.t();
            t52VarT.getClass();
            i22 i22Var = (i22) t52VarT.e0(null, new e52(t52VarT, 1));
            if (i22Var == null) {
                return;
            }
            ((luf) fu2VarO0.I0.getValue()).a(new f0d(i22Var.a, false));
            return;
        }
        if (i == aic.a) {
            return;
        }
        Long lValueOf = bundle != null ? Long.valueOf(bundle.getLong("selected.chatId.Action")) : null;
        boolean z2 = (lValueOf == null || lValueOf.longValue() != 0) && lValueOf != null;
        Long lValueOf2 = bundle != null ? Long.valueOf(bundle.getLong("selected.contactId.Action")) : null;
        if ((lValueOf2 == null || lValueOf2.longValue() != 0) && lValueOf2 != null) {
            z = true;
        }
        if (z2) {
            fu2 fu2VarO02 = o0();
            if (lValueOf == null) {
                throw new IllegalArgumentException("Required value was null.".toString());
            }
            taf.n(fu2VarO02, ((n3a) fu2VarO02.Y).a(), null, new ht2(i, fu2VarO02, lValueOf.longValue(), null), 2);
            return;
        }
        if (z) {
            kl3 kl3Var = (kl3) this.Y.getValue();
            if (lValueOf2 == null) {
                throw new IllegalArgumentException("Required value was null.".toString());
            }
            kl3Var.q(i, lValueOf2.longValue());
        }
    }

    public final p4a m0() {
        k77 k77Var = O0[3];
        return (p4a) this.A0.getValue();
    }

    public final EndlessRecyclerView2 n0() {
        return (EndlessRecyclerView2) this.z0.T0(this, O0[2]);
    }

    public final fu2 o0() {
        return (fu2) this.Z.getValue();
    }

    @Override // defpackage.rr3
    public final void onAttach(View view) {
        super.onAttach(view);
        o0().u();
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        FrameLayout frameLayout = new FrameLayout(viewGroup.getContext());
        EndlessRecyclerView2 endlessRecyclerView2 = new EndlessRecyclerView2(layoutInflater.getContext(), null, 6);
        endlessRecyclerView2.setId(f2a.k);
        endlessRecyclerView2.setTag(xob.oneme_folder_tag, this.b);
        endlessRecyclerView2.setHasFixedSize(true);
        frameLayout.addView(endlessRecyclerView2);
        frameLayout.addView(m0(), -1, -1);
        urd.B(new ql2(3, null, 2), frameLayout);
        return frameLayout;
    }

    @Override // defpackage.rr3
    public final void onDestroyView(View view) {
        String str = this.a;
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, str, us8.k("ONEME-6453|chats_list_lf | list view destroy. Scope isActive: ", n1g.A(getLifecycleScope())), null);
        }
        EndlessRecyclerView2 endlessRecyclerView2N0 = n0();
        k77 k77Var = O0[5];
        endlessRecyclerView2N0.q0((sr2) this.M0.getValue());
        kme kmeVar = this.x0;
        if (kmeVar != null) {
            kmeVar.B(endlessRecyclerView2N0);
        }
        endlessRecyclerView2N0.setDelegate(null);
        endlessRecyclerView2N0.setPager(null);
        endlessRecyclerView2N0.setAdapter(null);
    }

    @Override // defpackage.tq3
    public final void onDismiss() {
        k77[] k77VarArr = O0;
        k77 k77Var = k77VarArr[0];
        this.c.b(this, null);
        k77 k77Var2 = k77VarArr[1];
        this.o.b(this, null);
        g37 g37Var = (g37) this.K0.T0(this, k77VarArr[4]);
        if (g37Var != null) {
            g37Var.cancel(null);
        }
    }

    @Override // defpackage.rr3
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        if (i == 156) {
            qna qnaVar = (qna) this.w0.getValue();
            jrf jrfVar = new jrf(this, 1);
            String[] strArr2 = qna.e;
            int i2 = cic.O1;
            int i3 = cic.U1;
            qnaVar.getClass();
            qna.k(jrfVar, strArr, iArr, strArr2, i2, i3);
        }
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        String str = this.a;
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, str, us8.k("ONEME-6453|chats_list_lf | list view created. Scope isActive: ", n1g.A(getLifecycleScope())), null);
        }
        EndlessRecyclerView2 endlessRecyclerView2N0 = n0();
        f6c f6cVar = this.J0;
        k77 k77Var = O0[5];
        endlessRecyclerView2N0.k((sr2) this.M0.getValue());
        endlessRecyclerView2N0.getContext();
        endlessRecyclerView2N0.setLayoutManager(new LinearLayoutManager());
        if (endlessRecyclerView2N0.getAdapter() == null || f6cVar != endlessRecyclerView2N0.getAdapter()) {
            if (Looper.myLooper() != Looper.getMainLooper()) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            yqd yqdVarS = gp0.s(endlessRecyclerView2N0);
            int i = v9a.a;
            endlessRecyclerView2N0.setTag(i, null);
            if (yqdVarS != null) {
                endlessRecyclerView2N0.removeOnAttachStateChangeListener(yqdVarS.d);
            }
            if (f6cVar == null) {
                b recycledViewPool = endlessRecyclerView2N0.getRecycledViewPool();
                endlessRecyclerView2N0.setRecycledViewPool(null);
                endlessRecyclerView2N0.setAdapter(null);
                endlessRecyclerView2N0.setRecycledViewPool(recycledViewPool);
            } else {
                e7c e7cVar = new e7c(0);
                endlessRecyclerView2N0.setTag(i, new yqd(f6cVar, e7cVar));
                endlessRecyclerView2N0.addOnAttachStateChangeListener(e7cVar);
                e7cVar.onViewAttachedToWindow(endlessRecyclerView2N0);
            }
        }
        this.x0 = gp0.l(endlessRecyclerView2N0);
        endlessRecyclerView2N0.setHasFixedSize(true);
        endlessRecyclerView2N0.setPager(new t61(this, 2));
        if (hhd.f(this.b, "all.chat.folder")) {
            endlessRecyclerView2N0.setDelegate(this.H0);
        }
        endlessRecyclerView2N0.setEmptyView(m0());
        endlessRecyclerView2N0.setClipToPadding(false);
        endlessRecyclerView2N0.setClipChildren(false);
        endlessRecyclerView2N0.setClipToOutline(false);
        endlessRecyclerView2N0.setThreshold(10);
        endlessRecyclerView2N0.setIgnoreRefreshingFlagsForScrollEvent(true);
        b bVar = this.C0;
        if (bVar != null) {
            endlessRecyclerView2N0.setRecycledViewPool(bVar);
        }
        k6c itemAnimator = endlessRecyclerView2N0.getItemAnimator();
        w84 w84Var = itemAnimator instanceof w84 ? (w84) itemAnimator : null;
        if (w84Var != null) {
            w84Var.g = false;
        }
        endlessRecyclerView2N0.j(new iq(3));
        s59 s59Var = km4.y0;
        endlessRecyclerView2N0.j(new oi8(1, s59Var.r(endlessRecyclerView2N0)));
        endlessRecyclerView2N0.j(new es5(new jj7(this, getContext().getString(cic.O), endlessRecyclerView2N0)));
        endlessRecyclerView2N0.j(new hk3(new hj2(4, new ka(this, 8, new lk3(0L, "", null, null, null, null, null, false, false, "", false, null, 0, false, 31744))), s59Var.r(endlessRecyclerView2N0), (gk3) null));
        if (f6cVar.j() > 0) {
            endlessRecyclerView2N0.measure(View.MeasureSpec.makeMeasureSpec(endlessRecyclerView2N0.getContext().getResources().getDisplayMetrics().widthPixels, 1073741824), View.MeasureSpec.makeMeasureSpec(endlessRecyclerView2N0.getContext().getResources().getDisplayMetrics().heightPixels, 1073741824));
        }
        n0().setRefreshingNext(((hq2) o0().K0.a.getValue()).b);
        l05 l05Var = o0().Q0;
        ob7 ob7Var = ob7.o;
        ez3.N(new ck5(wx3.e(l05Var, getViewLifecycleOwner().R(), ob7Var), new mu2(null, this), 5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(new zi1(o0().R0, 20), getViewLifecycleOwner().R(), ob7Var), new nu2(null, this), 5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(o0().P0, getViewLifecycleOwner().R(), ob7Var), new ou2(null, this), 5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(((kl3) this.Y.getValue()).D0, getViewLifecycleOwner().R(), ob7Var), new pu2(null, this), 5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(new zi1(((kl3) this.Y.getValue()).E0, 21), getViewLifecycleOwner().R(), ob7Var), new qu2(null, this), 5), getViewLifecycleScope());
        this.D0.Y = new l(26, this);
        ez3.N(new ck5(wx3.e(o0().X0, getViewLifecycleOwner().R(), ob7Var), new ru2(null, this), 5), getViewLifecycleScope());
    }

    public final void p0() {
        fu2 fu2VarO0 = o0();
        qod qodVar = fu2VarO0.Y0;
        if (qodVar == null || !qodVar.isActive()) {
            fu2VarO0.Y0 = taf.n(fu2VarO0, ((n3a) fu2VarO0.Y).c(), null, new jt2(fu2VarO0, null), 2);
        }
    }

    public final void q0(long j, View view) {
        k77[] k77VarArr = O0;
        k77 k77Var = k77VarArr[1];
        if (((Long) this.o.a(this)) == null) {
            k77 k77Var2 = k77VarArr[4];
            e3 e3Var = this.K0;
            g37 g37Var = (g37) e3Var.T0(this, k77Var2);
            if (g37Var == null || !g37Var.isActive()) {
                e3Var.o1(this, k77VarArr[4], xs7.E(getViewLifecycleScope(), null, ru3.b, new lu2(this, j, view, null), 1));
            }
        }
    }

    @Override // defpackage.sn3
    public final void t() {
        ((qna) this.w0.getValue()).f(new jrf(this, 1), qna.e, 156);
    }

    @Override // defpackage.sn3
    public final void w(int i) {
        if (ju2.$EnumSwitchMapping$0[hr1.t(i)] != 1) {
            t();
            return;
        }
        if (Build.VERSION.SDK_INT >= 33) {
            jrf jrfVar = new jrf(this, 1);
            t97 t97Var = this.w0;
            qna qnaVar = (qna) t97Var.getValue();
            String[] strArr = qna.k;
            qnaVar.getClass();
            if (qna.i(jrfVar, strArr)) {
                ((qna) t97Var.getValue()).f(jrfVar, strArr, 177);
            } else {
                startActivity(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.fromParts("package", getContext().getPackageName(), null)));
            }
        }
    }

    @Override // defpackage.tq3
    public final void y(int i, Bundle bundle) {
        k77[] k77VarArr = O0;
        k77 k77Var = k77VarArr[0];
        jr jrVar = this.c;
        Long l = (Long) jrVar.a(this);
        if (l != null) {
            long jLongValue = l.longValue();
            k77 k77Var2 = k77VarArr[0];
            jrVar.b(this, null);
            fu2 fu2VarO0 = o0();
            taf.n(fu2VarO0, ((n3a) fu2VarO0.Y).a(), null, new ht2(i, fu2VarO0, jLongValue, null), 2);
            return;
        }
        k77 k77Var3 = k77VarArr[1];
        Long l2 = (Long) this.o.a(this);
        if (l2 != null) {
            ((kl3) this.Y.getValue()).q(i, l2.longValue());
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ChatsListWidget(Bundle bundle) {
        int i = 1;
        int i2 = 8;
        int i3 = 5;
        int i4 = 4;
        int i5 = 6;
        int i6 = 3;
        int i7 = 0;
        super(bundle, i7, 2, null);
        String name = ChatsListWidget.class.getName();
        this.a = name;
        String string = bundle.getString("folder.id.key");
        if (string != null) {
            this.b = string;
            this.c = new jr(Long.class, null, "selected.chatId.Action");
            this.o = new jr(Long.class, null, "selected.contactId.Action");
            this.X = new r7e(new gu2(this, i7));
            this.Y = createViewModelLazy(kl3.class, new rh2(16, new hk2(10)));
            this.Z = createViewModelLazy(fu2.class, new rh2(17, new gu2(this, i4)));
            t97 t97VarCreateViewModelLazy = createViewModelLazy(xf0.class, new rh2(18, new gu2(this, i3)));
            this.w0 = zf0.a.getAccessor().d(qna.class);
            tp2 tp2Var = tp2.a;
            ExecutorService executorServiceA = tp2Var.c().a();
            this.y0 = executorServiceA;
            this.z0 = viewBinding(f2a.k);
            this.A0 = binding(new gu2(this, i5));
            this.B0 = new r7e(new hk2(11));
            fv4 fv4Var = new fv4(new ku2(this), executorServiceA);
            this.D0 = fv4Var;
            mr5 mr5Var = new mr5(this, executorServiceA, i6);
            this.E0 = mr5Var;
            cpf cpfVar = new cpf(this, executorServiceA, i5);
            this.F0 = cpfVar;
            cpf cpfVar2 = new cpf(this, executorServiceA, i2);
            this.G0 = cpfVar2;
            i41 i41Var = new i41(executorServiceA, i);
            this.H0 = i41Var;
            ur5 ur5Var = new ur5(executorServiceA, new zx1(14, this), new gu2(this, 7));
            this.I0 = ur5Var;
            this.J0 = new t93(new s93(false, 2), mr5Var, ur5Var, fv4Var, i41Var, cpfVar, cpfVar2);
            this.K0 = hwf.t();
            this.L0 = ez3.O(3, new gu2(this, 8));
            this.M0 = binding(new gu2(this, 9));
            xr7 xr7VarB = tp2Var.b();
            this.N0 = xr7VarB;
            xr7VarB.getClass();
            oma omaVar = oma.CHATS_INIT_TO_RENDER;
            xr7VarB.e.k(omaVar, new nma(omaVar, SystemClock.elapsedRealtime()));
            o0().X.e();
            fn6 fn6Var = udd.e;
            if (fn6Var != null && fn6Var.c()) {
                fn6Var.d(tn7.X, name, us8.k("ONEME-6453|chats_list_lf | list subscribe on new data. Scope isActive: ", n1g.A(getLifecycleScope())), null);
            }
            ez3.N(ez3.r(o0().K0, ((xf0) t97VarCreateViewModelLazy.getValue()).w0, o0().N0, new tj5(3, ete.t()), new iu2(null, this)), getLifecycleScope());
            return;
        }
        throw new IllegalArgumentException("Required value was null.".toString());
    }
}
