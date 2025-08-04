package one.me.chats.search;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import defpackage.aea;
import defpackage.at2;
import defpackage.ba6;
import defpackage.bm3;
import defpackage.bs2;
import defpackage.bt2;
import defpackage.c3d;
import defpackage.cic;
import defpackage.ck5;
import defpackage.cpf;
import defpackage.cs2;
import defpackage.cs8;
import defpackage.ds2;
import defpackage.e3;
import defpackage.es2;
import defpackage.ez3;
import defpackage.f2a;
import defpackage.fea;
import defpackage.fs2;
import defpackage.g37;
import defpackage.gba;
import defpackage.gea;
import defpackage.gy5;
import defpackage.h2a;
import defpackage.hc9;
import defpackage.hd1;
import defpackage.hj2;
import defpackage.hk2;
import defpackage.hr1;
import defpackage.hw4;
import defpackage.hwf;
import defpackage.i41;
import defpackage.iea;
import defpackage.jj2;
import defpackage.jj7;
import defpackage.jr;
import defpackage.jrf;
import defpackage.js2;
import defpackage.jw4;
import defpackage.k77;
import defpackage.ka;
import defpackage.khb;
import defpackage.l9a;
import defpackage.lc3;
import defpackage.m7c;
import defpackage.mb1;
import defpackage.mr5;
import defpackage.n0c;
import defpackage.n3a;
import defpackage.nea;
import defpackage.nrc;
import defpackage.nu7;
import defpackage.o;
import defpackage.ob7;
import defpackage.pz2;
import defpackage.qna;
import defpackage.qod;
import defpackage.raa;
import defpackage.rh2;
import defpackage.rn2;
import defpackage.rnc;
import defpackage.ru3;
import defpackage.ryd;
import defpackage.s16;
import defpackage.s93;
import defpackage.sn3;
import defpackage.sy6;
import defpackage.t0c;
import defpackage.t61;
import defpackage.t93;
import defpackage.t97;
import defpackage.taf;
import defpackage.tn3;
import defpackage.tp2;
import defpackage.tq3;
import defpackage.ur2;
import defpackage.urd;
import defpackage.us2;
import defpackage.v11;
import defpackage.vz0;
import defpackage.wr3;
import defpackage.wx3;
import defpackage.xf0;
import defpackage.xg9;
import defpackage.xob;
import defpackage.xr2;
import defpackage.xr3;
import defpackage.xs2;
import defpackage.xs7;
import defpackage.yqc;
import defpackage.yr2;
import defpackage.zi1;
import defpackage.zr2;
import defpackage.zs2;
import defpackage.zu2;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import one.me.sdk.arch.Widget;
import one.me.sdk.lists.widgets.EndlessRecyclerView2;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u0007B\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lone/me/chats/search/ChatsListSearchScreen;", "Lone/me/sdk/arch/Widget;", "Ltq3;", "Lpz2;", "Llc3;", "Lyqc;", "Lsn3;", "Lgy5;", "<init>", "()V", "chats-list_release"}, k = 1, mv = {2, 0, 0})
/* loaded from: classes.dex */
public final class ChatsListSearchScreen extends Widget implements tq3, pz2, lc3, yqc, sn3, gy5 {
    public static final /* synthetic */ k77[] N0 = {new hc9(ChatsListSearchScreen.class, "selectedChatIdForAction", "getSelectedChatIdForAction()Ljava/lang/Long;"), c3d.g(m7c.a, ChatsListSearchScreen.class, "shouldRestoreFocus", "getShouldRestoreFocus()Z"), new khb(ChatsListSearchScreen.class, "toolbar", "getToolbar()Lone/me/sdk/uikit/common/toolbar/OneMeToolbar;", 0), new khb(ChatsListSearchScreen.class, "recyclerView", "getRecyclerView()Lone/me/sdk/lists/widgets/EndlessRecyclerView2;", 0), new hc9(ChatsListSearchScreen.class, "contextMenuJob", "getContextMenuJob()Lkotlinx/coroutines/Job;")};
    public final cpf A0;
    public final tn3 B0;
    public final cpf C0;
    public final jw4 D0;
    public final tn3 E0;
    public final i41 F0;
    public final i41 G0;
    public final mr5 H0;
    public final i41 I0;
    public final t93 J0;
    public final n0c K0;
    public final e3 L0;
    public gba M0;
    public final jr X;
    public final n0c Y;
    public final t97 Z;
    public final jj7 a;
    public final t97 b;
    public final sy6 c;
    public final jr o;
    public final t97 w0;
    public final ExecutorService x0;
    public final t97 y0;
    public final tn3 z0;

    /* JADX WARN: Illegal instructions before constructor call */
    public ChatsListSearchScreen() {
        int i = 3;
        super(null, 0, i, 0 == true ? 1 : 0);
        this.a = new jj7(new vz0(0, this, ChatsListSearchScreen.class, "getCurrentScreen", "getCurrentScreen()Lone/me/sdk/statistics/screen/Screen;", 0, 9), (s16) null, 6);
        tp2 tp2Var = tp2.a;
        this.b = tp2Var.getAccessor().d(xg9.class);
        this.c = sy6.d;
        this.o = new jr(Long.class, null, "selected.chatId.Action");
        this.X = new jr(Boolean.class, Boolean.TRUE, "should.restore.focus");
        this.Y = viewBinding(xob.chats_list_search_toolbar);
        this.Z = createViewModelLazy(bt2.class, new rh2(14, new hk2(7)));
        this.w0 = createViewModelLazy(xf0.class, new rh2(15, new hk2(8)));
        ExecutorService executorServiceA = tp2Var.c().a();
        this.x0 = executorServiceA;
        this.y0 = tp2Var.getAccessor().d(qna.class);
        tn3 tn3Var = new tn3(new ur2(this), executorServiceA);
        this.z0 = tn3Var;
        cpf cpfVar = new cpf(new es2(this), executorServiceA, 12);
        this.A0 = cpfVar;
        tn3 tn3Var2 = new tn3(this, executorServiceA);
        this.B0 = tn3Var2;
        int i2 = 4;
        cpf cpfVar2 = new cpf(new mb1(i, this), executorServiceA, i2);
        this.C0 = cpfVar2;
        this.D0 = new jw4(1, this);
        tn3 tn3Var3 = new tn3(this, executorServiceA);
        this.E0 = tn3Var3;
        i41 i41Var = new i41(executorServiceA, i2);
        this.F0 = i41Var;
        i41 i41Var2 = new i41(executorServiceA, i);
        this.G0 = i41Var2;
        mr5 mr5Var = new mr5(this, executorServiceA, i);
        this.H0 = mr5Var;
        i41 i41Var3 = new i41(executorServiceA, 1);
        this.I0 = i41Var3;
        this.J0 = new t93(new s93(false, 1), tn3Var, mr5Var, cpfVar, tn3Var2, cpfVar2, tn3Var3, i41Var3, i41Var, i41Var2);
        this.K0 = viewBinding(f2a.g);
        this.L0 = hwf.t();
    }

    @Override // defpackage.gy5
    public final void Q(int i, int i2, Intent intent) {
        if (i == 101 && i2 == -1) {
            k77 k77Var = N0[1];
            this.X.b(this, Boolean.FALSE);
        }
    }

    @Override // one.me.sdk.arch.Widget
    /* renamed from: getInsetsConfig, reason: from getter */
    public final sy6 getB() {
        return this.c;
    }

    @Override // one.me.sdk.arch.Widget
    public final rnc getScreenDelegate() {
        return this.a;
    }

    @Override // defpackage.lc3
    public final void i(int i, Bundle bundle) {
        if (bundle != null) {
            long j = bundle.getLong("selected.chatId.Action");
            bt2 bt2VarM0 = m0();
            taf.n(bt2VarM0, ((n3a) bt2VarM0.Z).a(), null, new us2(i, bt2VarM0, j, null), 2);
        }
    }

    public final void l0() {
        this.z0.E(null);
        hw4 hw4Var = hw4.a;
        this.A0.E(hw4Var);
        this.B0.E(hw4Var);
        this.C0.E(hw4Var);
    }

    public final bt2 m0() {
        return (bt2) this.Z.getValue();
    }

    public final void n0(nrc nrcVar) {
        bm3.p(this);
        int iT = hr1.t(nrcVar.a);
        if (iT == 0) {
            bt2 bt2VarM0 = m0();
            taf.n(bt2VarM0, ((n3a) bt2VarM0.Z).b(), null, new at2(bt2VarM0, nrcVar.getItemId(), null), 2);
            zu2.b2(zu2.c, nrcVar.getItemId(), "local", null, null, null, null, 124);
            return;
        }
        if (iT == 1) {
            zu2.b2(zu2.c, nrcVar.getItemId(), "server", null, null, null, null, 124);
            return;
        }
        if (iT == 2) {
            bt2 bt2VarM02 = m0();
            xs7.E(bt2VarM02.a, ((n3a) bt2VarM02.Z).a(), null, new xs2(bt2VarM02, nrcVar.getItemId(), null), 2);
        } else if (iT == 3) {
            bt2 bt2VarM03 = m0();
            xs7.E(bt2VarM03.a, ((n3a) bt2VarM03.Z).a(), null, new zs2(bt2VarM03, (ba6) nrcVar, null), 2);
        } else {
            if (iT != 4) {
                throw new NoWhenBranchMatchedException();
            }
            cs8 cs8Var = (cs8) nrcVar;
            if (cs8Var.Y == null) {
                return;
            }
            xs7.E(getViewLifecycleScope(), null, null, new xr2(this, cs8Var, null), 3);
        }
    }

    public final void o0(nrc nrcVar, View view) {
        if (nrcVar instanceof rn2) {
            bm3.p(this);
            qod qodVarE = xs7.E(getViewLifecycleScope(), null, ru3.b, new fs2(this, ((rn2) nrcVar).L0, view, null), 1);
            this.L0.o1(this, N0[4], qodVarE);
        }
    }

    @Override // defpackage.rr3
    public final void onChangeEnded(wr3 wr3Var, xr3 xr3Var) {
        super.onChangeEnded(wr3Var, xr3Var);
        if (xr3Var == xr3.POP_ENTER) {
            bt2 bt2VarM0 = m0();
            bt2VarM0.o.h = bt2VarM0;
        }
        k77[] k77VarArr = N0;
        k77 k77Var = k77VarArr[1];
        jr jrVar = this.X;
        boolean zBooleanValue = ((Boolean) jrVar.a(this)).booleanValue();
        k77 k77Var2 = k77VarArr[1];
        jrVar.b(this, Boolean.TRUE);
        if (xr3Var.b && zBooleanValue) {
            raa searchView = ((nea) this.Y.T0(this, k77VarArr[2])).getSearchView();
            if (searchView != null) {
                bm3.H((View) searchView.G0.getValue());
            }
        }
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setId(f2a.h);
        linearLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        linearLayout.setOrientation(1);
        Continuation continuation = null;
        urd.B(new o(3, continuation, 2), linearLayout);
        nea neaVar = new nea(getContext(), 6);
        neaVar.setId(f2a.i);
        neaVar.setTransitionName(neaVar.getContext().getString(h2a.q));
        neaVar.setForm(fea.b);
        neaVar.setRightActions(new aea(new iea(new nu7(this, neaVar)), new gea(l9a.j, new hd1(24))));
        neaVar.setTitle(h2a.p);
        raa searchView = neaVar.getSearchView();
        if (searchView != null) {
            searchView.setSearchHint(searchView.getResources().getString(h2a.y));
            searchView.setCollapsible(false);
            searchView.setSearchText(((js2) m0().J0.a.getValue()).b);
            if (bundle != null) {
                searchView.setExpandWithAnimation(false);
                searchView.c(false);
            }
        }
        linearLayout.addView(neaVar);
        EndlessRecyclerView2 endlessRecyclerView2 = new EndlessRecyclerView2(getContext(), null, 6);
        endlessRecyclerView2.setId(f2a.g);
        endlessRecyclerView2.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        endlessRecyclerView2.getContext();
        endlessRecyclerView2.setLayoutManager(new LinearLayoutManager());
        endlessRecyclerView2.setItemAnimator(null);
        t93 t93Var = this.J0;
        endlessRecyclerView2.setAdapter(t93Var);
        endlessRecyclerView2.setHasFixedSize(true);
        endlessRecyclerView2.setIgnoreRefreshingFlagsForScrollEvent(true);
        endlessRecyclerView2.setPager(new t61(this, 1));
        endlessRecyclerView2.setDelegate(this.I0);
        ryd rydVar = new ryd(endlessRecyclerView2, t93Var, new hj2(1, new ka(this, 6, endlessRecyclerView2)));
        endlessRecyclerView2.j(rydVar);
        urd.B(new jj2(rydVar, continuation, 1), endlessRecyclerView2);
        linearLayout.addView(endlessRecyclerView2);
        return linearLayout;
    }

    @Override // defpackage.rr3
    public final void onDestroyView(View view) {
        this.M0 = null;
        this.E0.B(this.D0);
        super.onDestroyView(view);
    }

    @Override // defpackage.tq3
    public final void onDismiss() {
        k77[] k77VarArr = N0;
        k77 k77Var = k77VarArr[0];
        this.o.b(this, null);
        g37 g37Var = (g37) this.L0.T0(this, k77VarArr[4]);
        if (g37Var != null) {
            g37Var.cancel(null);
        }
    }

    @Override // defpackage.rr3
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        if (i == 156) {
            qna qnaVar = (qna) this.y0.getValue();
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
        this.E0.z(this.D0);
        t0c t0cVar = m0().J0;
        ob7 ob7Var = ob7.o;
        ez3.N(new ck5(wx3.e(t0cVar, getViewLifecycleOwner().R(), ob7Var), new yr2(null, this), 5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(new v11(((xf0) this.w0.getValue()).w0, m0().J0, new bs2(3, 4, ChatsListSearchScreen.class, this, "combineSearchAndBanners", "combineSearchAndBanners(Ljava/util/List;Lone/me/chats/search/ChatsListSearchState;)Ljava/util/List;"), 4), getViewLifecycleOwner().R(), ob7Var), new zr2(null, this), 5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(m0().L0, getViewLifecycleOwner().R(), ob7Var), new cs2(null, this), 5), getViewLifecycleScope());
        ez3.N(new ck5(new zi1(wx3.e(m0().M0, getViewLifecycleOwner().R(), ob7Var), 16), new ds2(null, this), 5), getViewLifecycleScope());
    }

    public final void p0() {
        if (getView() != null) {
            ((EndlessRecyclerView2) this.K0.T0(this, N0[3])).x0(0);
        }
    }

    @Override // defpackage.sn3
    public final void w(int i) {
        ((qna) this.y0.getValue()).f(new jrf(this, 1), qna.e, 156);
    }

    @Override // defpackage.tq3
    public final void y(int i, Bundle bundle) {
        k77[] k77VarArr = N0;
        k77 k77Var = k77VarArr[0];
        jr jrVar = this.o;
        Long l = (Long) jrVar.a(this);
        if (l != null) {
            long jLongValue = l.longValue();
            k77 k77Var2 = k77VarArr[0];
            jrVar.b(this, null);
            bt2 bt2VarM0 = m0();
            taf.n(bt2VarM0, ((n3a) bt2VarM0.Z).a(), null, new us2(i, bt2VarM0, jLongValue, null), 2);
        }
    }
}
