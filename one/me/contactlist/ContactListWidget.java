package one.me.contactlist;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import defpackage.ak3;
import defpackage.bk3;
import defpackage.bm3;
import defpackage.boa;
import defpackage.c3;
import defpackage.cic;
import defpackage.ck5;
import defpackage.co3;
import defpackage.cpf;
import defpackage.dk3;
import defpackage.e3;
import defpackage.ex9;
import defpackage.ez3;
import defpackage.f03;
import defpackage.fe2;
import defpackage.gq1;
import defpackage.hba;
import defpackage.hc9;
import defpackage.hge;
import defpackage.hj2;
import defpackage.hk3;
import defpackage.hr1;
import defpackage.hw4;
import defpackage.hwf;
import defpackage.i03;
import defpackage.iq1;
import defpackage.jj7;
import defpackage.jjd;
import defpackage.jo3;
import defpackage.jr;
import defpackage.jrf;
import defpackage.jw4;
import defpackage.k77;
import defpackage.ka;
import defpackage.khb;
import defpackage.kl3;
import defpackage.km4;
import defpackage.l05;
import defpackage.lc3;
import defpackage.lk3;
import defpackage.ll3;
import defpackage.lo3;
import defpackage.lqc;
import defpackage.m4b;
import defpackage.m7c;
import defpackage.ml3;
import defpackage.mnc;
import defpackage.mr5;
import defpackage.n0c;
import defpackage.nea;
import defpackage.nl0;
import defpackage.nl3;
import defpackage.noa;
import defpackage.ob7;
import defpackage.ol3;
import defpackage.p23;
import defpackage.p2a;
import defpackage.p4a;
import defpackage.pc7;
import defpackage.phc;
import defpackage.pl3;
import defpackage.pq3;
import defpackage.q2a;
import defpackage.ql3;
import defpackage.qna;
import defpackage.qod;
import defpackage.r7e;
import defpackage.re3;
import defpackage.rg9;
import defpackage.rh2;
import defpackage.rna;
import defpackage.rnc;
import defpackage.ru3;
import defpackage.ryd;
import defpackage.s16;
import defpackage.s93;
import defpackage.sl3;
import defpackage.sn3;
import defpackage.sy6;
import defpackage.t93;
import defpackage.t97;
import defpackage.tl3;
import defpackage.tq3;
import defpackage.u5a;
import defpackage.ul3;
import defpackage.urd;
import defpackage.v11;
import defpackage.v5a;
import defpackage.vl3;
import defpackage.we1;
import defpackage.wia;
import defpackage.wl3;
import defpackage.wx3;
import defpackage.x4a;
import defpackage.x54;
import defpackage.xd3;
import defpackage.xf0;
import defpackage.xg9;
import defpackage.xl3;
import defpackage.xs7;
import defpackage.xzc;
import defpackage.y96;
import defpackage.z96;
import defpackage.zi1;
import defpackage.zob;
import defpackage.zx1;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import one.me.sdk.arch.Widget;
import one.me.sdk.lists.widgets.EndlessRecyclerView2;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\bB\u0013\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fB\u0011\b\u0016\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000b\u0010\u000f¨\u0006\u0010"}, d2 = {"Lone/me/contactlist/ContactListWidget;", "Lone/me/sdk/arch/Widget;", "Lrg9;", "Ldk3;", "Ly96;", "Lsn3;", "Ljo3;", "Ltq3;", "Llc3;", "Landroid/os/Bundle;", "args", "<init>", "(Landroid/os/Bundle;)V", "Lql3;", "type", "(Lql3;)V", "contact-list_release"}, k = 1, mv = {2, 0, 0})
/* loaded from: classes.dex */
public final class ContactListWidget extends Widget implements rg9, dk3, y96, sn3, jo3, tq3, lc3 {
    public static final /* synthetic */ k77[] S0 = {new khb(ContactListWidget.class, "toolbar", "getToolbar()Lone/me/sdk/uikit/common/toolbar/OneMeToolbar;", 0), m4b.g(m7c.a, ContactListWidget.class, "snackBar", "getSnackBar()Lone/me/sdk/snackbar/OneMeSnackbar;", 0), new khb(ContactListWidget.class, "recyclerView", "getRecyclerView()Lone/me/sdk/lists/widgets/EndlessRecyclerView2;", 0), new hc9(ContactListWidget.class, "contextMenuJob", "getContextMenuJob()Lkotlinx/coroutines/Job;"), new hc9(ContactListWidget.class, "selectedContactIdForAction", "getSelectedContactIdForAction()Ljava/lang/Long;"), new hc9(ContactListWidget.class, "searchQuery", "getSearchQuery()Ljava/lang/CharSequence;"), new hc9(ContactListWidget.class, "isInSearch", "isInSearch()Z"), new hc9(ContactListWidget.class, "isNeedScrollToTop", "isNeedScrollToTop()Z"), new hc9(ContactListWidget.class, "isPermissionChecked", "isPermissionChecked()Z")};
    public final nl0 A0;
    public final t97 B0;
    public final t97 C0;
    public final t97 D0;
    public final nl0 E0;
    public final n0c F0;
    public final t97 G0;
    public final List H0;
    public final t97 I0;
    public final t97 J0;
    public final r7e K0;
    public final e3 L0;
    public final jr M0;
    public final jr N0;
    public final jr O0;
    public final jr P0;
    public final jr Q0;
    public final jj7 R0;
    public final cpf X;
    public final cpf Y;
    public final cpf Z;
    public final sy6 a;
    public final t97 b;
    public final t97 c;
    public final ExecutorService o;
    public final mr5 w0;
    public final mr5 x0;
    public final t93 y0;
    public final t97 z0;

    public ContactListWidget() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // defpackage.y96
    public final void J(z96 z96Var) {
        bm3.p(this);
        xs7.E(getViewLifecycleScope(), null, null, new tl3(this, z96Var, null), 3);
    }

    @Override // defpackage.y96
    public final void L(z96 z96Var, boolean z) {
        ((iq1) this.c.getValue()).e(gq1.CALL_CONTACT, z);
        xs7.E(getViewLifecycleScope(), null, null, new sl3(this, z96Var, z, null), 3);
    }

    @Override // defpackage.dk3
    public final void M() {
        k77 k77Var = S0[1];
        hba hbaVar = (hba) this.E0.getValue();
        hbaVar.i(getContext().getString(q2a.s));
        hbaVar.j();
    }

    @Override // defpackage.jo3
    public final void P() {
        q0();
    }

    @Override // defpackage.dk3
    public final void e(long j) {
        Object next;
        List list = ((bk3) o0().B0.a.getValue()).c;
        boa boaVar = null;
        if (list != null) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (((lk3) next).a == j) {
                        break;
                    }
                }
            }
            lk3 lk3Var = (lk3) next;
            if (lk3Var != null) {
                boaVar = lk3Var.A0;
            }
        }
        if (boaVar != null) {
            ((ak3) this.K0.getValue()).a(requireActivity());
        }
    }

    @Override // defpackage.dk3
    public final void g(long j, boolean z) {
        ((iq1) this.c.getValue()).e(gq1.CALL_CONTACT, z);
        bm3.p(this);
        ((we1) this.G0.getValue()).l(j, z, new nl3(j, z));
    }

    @Override // one.me.sdk.arch.Widget
    /* renamed from: getInsetsConfig, reason: from getter */
    public final sy6 getB() {
        return this.a;
    }

    @Override // one.me.sdk.arch.Widget
    public final rnc getScreenDelegate() {
        return this.R0;
    }

    @Override // defpackage.lc3
    public final void i(int i, Bundle bundle) {
        if (((we1) this.G0.getValue()).g(i) || bundle == null) {
            return;
        }
        o0().q(i, bundle.getLong("selected.contactId.Action"));
    }

    @Override // defpackage.dk3
    public final void k(long j, View view) {
        int iOrdinal = o0().b.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                throw new NoWhenBranchMatchedException();
            }
            qod qodVarE = xs7.E(getViewLifecycleScope(), null, ru3.b, new xl3(this, j, view, null), 1);
            this.L0.o1(this, S0[3], qodVarE);
        }
    }

    public final qna l0() {
        return (qna) this.I0.getValue();
    }

    public final CharSequence m0() {
        k77 k77Var = S0[5];
        return (CharSequence) this.N0.a(this);
    }

    public final nea n0() {
        k77 k77Var = S0[0];
        return (nea) this.A0.getValue();
    }

    @Override // defpackage.rg9
    public final mnc o() {
        return p0() ? mnc.CONTACTS_SEARCH : mnc.CONTACTS_TAB;
    }

    public final kl3 o0() {
        return (kl3) this.z0.getValue();
    }

    @Override // defpackage.rr3
    public final void onAttach(View view) {
        super.onAttach(view);
        k77[] k77VarArr = S0;
        k77 k77Var = k77VarArr[8];
        jr jrVar = this.Q0;
        if (((Boolean) jrVar.a(this)).booleanValue()) {
            return;
        }
        k77 k77Var2 = k77VarArr[8];
        jrVar.b(this, Boolean.TRUE);
        boolean zB = l0().b(qna.f);
        t97 t97Var = this.J0;
        if (!zB) {
            ((lqc) ((f03) t97Var.getValue())).i("app.writeConctatsRequested", true);
            l0().e(new jrf(this, 1));
            return;
        }
        qna qnaVarL0 = l0();
        String[] strArr = qna.g;
        if (qnaVarL0.b(strArr)) {
            return;
        }
        lqc lqcVar = (lqc) ((f03) t97Var.getValue());
        lqcVar.getClass();
        if (((i03) lqcVar).g.getBoolean("app.writeConctatsRequested", false)) {
            return;
        }
        ((lqc) ((f03) t97Var.getValue())).i("app.writeConctatsRequested", true);
        l0().f(new jrf(this, 1), strArr, 156);
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ConstraintLayout constraintLayout = new ConstraintLayout(layoutInflater.getContext());
        constraintLayout.setId(p2a.n);
        nea neaVarN0 = n0();
        re3 re3Var = new re3(-1, -2);
        re3Var.i = 0;
        re3Var.e = 0;
        re3Var.h = 0;
        constraintLayout.addView(neaVarN0, re3Var);
        p4a p4aVar = new p4a(constraintLayout.getContext(), null);
        p4aVar.setIcon(phc.l0);
        p4aVar.setTitle(new hge(q2a.n));
        p4aVar.setSubtitle(new hge(q2a.m));
        EndlessRecyclerView2 endlessRecyclerView2 = new EndlessRecyclerView2(constraintLayout.getContext(), null, 6);
        endlessRecyclerView2.setId(zob.oneme_contactlist_rv);
        endlessRecyclerView2.setItemAnimator(null);
        t93 t93Var = this.y0;
        endlessRecyclerView2.setAdapter(t93Var);
        endlessRecyclerView2.getContext();
        endlessRecyclerView2.setLayoutManager(new LinearLayoutManager(1, false));
        endlessRecyclerView2.setClipToPadding(false);
        endlessRecyclerView2.setEmptyView(p4aVar);
        hj2 hj2Var = new hj2(4, new ml3(this, 0));
        ryd rydVar = new ryd(endlessRecyclerView2, t93Var, hj2Var);
        endlessRecyclerView2.j(rydVar);
        endlessRecyclerView2.j(new hk3(hj2Var, km4.y0.r(endlessRecyclerView2), new zx1(20, this)));
        ryd rydVar2 = new ryd(endlessRecyclerView2, t93Var, new hj2(2, new ka(this, 12, endlessRecyclerView2)));
        endlessRecyclerView2.j(rydVar2);
        urd.B(new c3(rydVar, rydVar2, null, 8), endlessRecyclerView2);
        re3 re3Var2 = new re3(-1, 0);
        re3Var2.j = n0().getId();
        re3Var2.e = 0;
        re3Var2.h = 0;
        re3Var2.l = 0;
        constraintLayout.addView(endlessRecyclerView2, re3Var2);
        re3 re3Var3 = new re3(-1, 0);
        re3Var3.j = n0().getId();
        re3Var3.e = 0;
        re3Var3.h = 0;
        re3Var3.l = 0;
        constraintLayout.addView(p4aVar, re3Var3);
        return constraintLayout;
    }

    @Override // defpackage.rr3
    public final void onDestroyView(View view) {
        super.onDestroyView(view);
        ((EndlessRecyclerView2) this.F0.T0(this, S0[2])).setAdapter(null);
        ((ul3) this.B0.getValue()).e();
    }

    @Override // defpackage.rr3
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        if (((we1) this.G0.getValue()).b(i, strArr, iArr)) {
            return;
        }
        if (i == 156) {
            qna qnaVarL0 = l0();
            jrf jrfVar = new jrf(this, 1);
            String[] strArr2 = qna.e;
            int i2 = cic.O1;
            int i3 = cic.U1;
            qnaVarL0.getClass();
            qna.k(jrfVar, strArr, iArr, strArr2, i2, i3);
        }
        r0();
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        ex9 ex9VarH = getRouter().h();
        if (ex9VarH != null) {
            ex9VarH.b((ul3) this.B0.getValue());
        }
        ez3.N(new v11(o0().B0, ((xf0) this.D0.getValue()).w0, new c3(this, null, 9), 4), getViewLifecycleScope());
        ez3.N(new ck5(o0().G0, new vl3(this, null), 5), getViewLifecycleScope());
        ez3.N(new ck5(o0().C0.i, new wl3(this, null), 5), getViewLifecycleScope());
    }

    public final boolean p0() {
        k77 k77Var = S0[6];
        return ((Boolean) this.O0.a(this)).booleanValue();
    }

    public final void q0() {
        l0().f(new jrf(this, 1), qna.e, 156);
    }

    public final void r0() {
        boolean zB = ((bk3) o0().C0.i.a.getValue()).b();
        mr5 mr5Var = this.w0;
        mr5 mr5Var2 = this.x0;
        if (!zB || !p0()) {
            CharSequence charSequenceM0 = m0();
            mr5Var2.E((charSequenceM0 == null || charSequenceM0.length() == 0) ? (List) ((xf0) this.D0.getValue()).w0.a.getValue() : hw4.a);
            mr5Var.E(null);
        } else {
            boolean zB2 = l0().b(qna.f);
            lo3 lo3Var = new lo3(phc.J0, q2a.r, zB2 ? q2a.q : q2a.p, zB2 ? null : Integer.valueOf(q2a.o));
            mr5Var2.E(null);
            mr5Var.E(Collections.singletonList(lo3Var));
        }
    }

    @Override // defpackage.sn3
    public final void t() {
        q0();
    }

    @Override // defpackage.dk3
    public final void v(long j) {
        bm3.p(this);
        o0().q(p2a.i, j);
    }

    @Override // defpackage.sn3
    public final void w(int i) {
        int iT = hr1.t(i);
        if (iT == 5 || iT == 6) {
            l0().f(new jrf(this, 1), qna.h, 160);
        } else {
            q0();
        }
    }

    @Override // defpackage.tq3
    public final void y(int i, Bundle bundle) {
        k77[] k77VarArr = S0;
        k77 k77Var = k77VarArr[4];
        jr jrVar = this.M0;
        Long l = (Long) jrVar.a(this);
        long jLongValue = l != null ? l.longValue() : 0L;
        k77 k77Var2 = k77VarArr[4];
        jrVar.b(this, null);
        o0().q(i, jLongValue);
    }

    public /* synthetic */ ContactListWidget(Bundle bundle, int i, x54 x54Var) {
        this((i & 1) != 0 ? null : bundle);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContactListWidget(Bundle bundle) {
        super(bundle, 0, 2, null);
        int i = 3;
        int i2 = 5;
        int i3 = 4;
        this.a = sy6.d;
        co3 co3Var = co3.a;
        this.b = co3Var.getAccessor().d(xg9.class);
        this.c = co3Var.getAccessor().d(iq1.class);
        ExecutorService executorServiceA = ((x4a) co3Var.getAccessor().c(x4a.class)).a();
        this.o = executorServiceA;
        cpf cpfVar = new cpf(this, executorServiceA, i3);
        this.X = cpfVar;
        cpf cpfVar2 = new cpf(this, executorServiceA, 7);
        this.Y = cpfVar2;
        cpf cpfVar3 = new cpf(this, executorServiceA, i3);
        this.Z = cpfVar3;
        mr5 mr5Var = new mr5(this, executorServiceA, i2);
        this.w0 = mr5Var;
        mr5 mr5Var2 = new mr5(this, executorServiceA, i);
        this.x0 = mr5Var2;
        t93 t93Var = new t93(new s93(false, 1), mr5Var2, cpfVar, cpfVar2, cpfVar3, mr5Var);
        t93Var.z(new jw4(7, new ll3(this, 0)));
        this.y0 = t93Var;
        this.z0 = createViewModelLazy(kl3.class, new rh2(24, new fe2(bundle, 2)));
        this.A0 = binding(new ll3(this, i));
        this.B0 = ez3.O(3, new ll3(this, 4));
        this.C0 = ez3.O(3, new fe2(bundle, i));
        this.D0 = createViewModelLazy(xf0.class, new rh2(25, new ll3(this, i2)));
        this.E0 = binding(new ll3(this, 6));
        this.F0 = viewBinding(zob.oneme_contactlist_rv);
        this.G0 = ez3.O(3, new ll3(this, 7));
        this.H0 = p23.B(new pq3(p2a.q, new hge(q2a.i), Integer.valueOf(phc.M0), (Integer) null, 20), new pq3(p2a.r, new hge(cic.a), Integer.valueOf(phc.f2), (Integer) null, 20), new pq3(u5a.d, new hge(v5a.f), Integer.valueOf(phc.e1), (Integer) null, 20), new pq3(u5a.k, new hge(v5a.l), Integer.valueOf(phc.M1), (Integer) null, 20), new pq3(u5a.e, new hge(v5a.g), Integer.valueOf(phc.c0), (Integer) null, 20));
        this.I0 = rna.a.b();
        this.J0 = co3Var.getAccessor().d(f03.class);
        co3Var.getAccessor().d(xzc.class);
        co3Var.getAccessor().d(noa.class);
        this.K0 = new r7e(new xd3(4));
        this.L0 = hwf.t();
        this.M0 = new jr(Long.class, null, "selected.contactId.Action");
        this.N0 = new jr(CharSequence.class, null, "contact_list_widget_search_query");
        Boolean bool = Boolean.FALSE;
        this.O0 = new jr(Boolean.class, bool, "contact_list_widget_is_in_search");
        this.P0 = new jr(Boolean.class, bool, "contact_list_widget_is_need_scroll_to_top");
        this.Q0 = new jr(Boolean.class, bool, "contact_list_widget_permission_check");
        this.R0 = new jj7(new ll3(this, 8), (s16) null, 6);
        l05 l05Var = o0().D0;
        pc7 pc7VarR = this.lifecycleOwner.R();
        ob7 ob7Var = ob7.o;
        ez3.N(new ck5(wx3.e(l05Var, pc7VarR, ob7Var), new ol3(this, null), 5), getLifecycleScope());
        ez3.N(new ck5(new zi1(wx3.e(o0().E0, this.lifecycleOwner.R(), ob7Var), 25), new pl3(this, null), 5), getLifecycleScope());
    }

    public ContactListWidget(ql3 ql3Var) {
        this(jjd.j(new wia("contact_screen_open_mode", ql3Var.name())));
    }
}
