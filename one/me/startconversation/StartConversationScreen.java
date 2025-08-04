package one.me.startconversation;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.aea;
import defpackage.ak3;
import defpackage.bm3;
import defpackage.c3d;
import defpackage.cic;
import defpackage.ck5;
import defpackage.cpf;
import defpackage.cqd;
import defpackage.d8;
import defpackage.dk3;
import defpackage.dqd;
import defpackage.es5;
import defpackage.ex9;
import defpackage.ez3;
import defpackage.f5c;
import defpackage.fea;
import defpackage.gk3;
import defpackage.hc9;
import defpackage.hj2;
import defpackage.hk3;
import defpackage.hr1;
import defpackage.iea;
import defpackage.ipd;
import defpackage.iq;
import defpackage.jj7;
import defpackage.jo3;
import defpackage.jr;
import defpackage.jrf;
import defpackage.jw4;
import defpackage.k77;
import defpackage.kca;
import defpackage.khb;
import defpackage.km4;
import defpackage.lca;
import defpackage.m7c;
import defpackage.mpd;
import defpackage.mr5;
import defpackage.n0c;
import defpackage.n3a;
import defpackage.nea;
import defpackage.opd;
import defpackage.or3;
import defpackage.pae;
import defpackage.q40;
import defpackage.qna;
import defpackage.qpd;
import defpackage.r7e;
import defpackage.raa;
import defpackage.rb;
import defpackage.re3;
import defpackage.rna;
import defpackage.rnc;
import defpackage.rpd;
import defpackage.ryd;
import defpackage.s07;
import defpackage.s16;
import defpackage.s59;
import defpackage.s93;
import defpackage.sn3;
import defpackage.spd;
import defpackage.sv3;
import defpackage.sy6;
import defpackage.t93;
import defpackage.t97;
import defpackage.taf;
import defpackage.tpd;
import defpackage.u16;
import defpackage.u5b;
import defpackage.upd;
import defpackage.urd;
import defpackage.v11;
import defpackage.vda;
import defpackage.vfc;
import defpackage.vpd;
import defpackage.w07;
import defpackage.wpd;
import defpackage.x4a;
import defpackage.xf0;
import defpackage.xs7;
import defpackage.y96;
import defpackage.ypd;
import defpackage.z96;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import one.me.sdk.arch.Widget;
import one.me.startconversation.StartConversationScreen;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u0007B\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lone/me/startconversation/StartConversationScreen;", "Lone/me/sdk/arch/Widget;", "Ldk3;", "Ly96;", "Lsn3;", "Ljo3;", "Lsv3;", "Lw07;", "<init>", "()V", "start-conversation_release"}, k = 1, mv = {2, 0, 0})
@SuppressLint({"ValidController"})
/* loaded from: classes2.dex */
public final class StartConversationScreen extends Widget implements dk3, y96, sn3, jo3, sv3, w07 {
    public static final /* synthetic */ k77[] L0 = {new hc9(StartConversationScreen.class, "isNeedScrollToTop", "isNeedScrollToTop()Z"), c3d.g(m7c.a, StartConversationScreen.class, "searchQuery", "getSearchQuery()Ljava/lang/CharSequence;"), new hc9(StartConversationScreen.class, "isInSearch", "isInSearch()Z"), new khb(StartConversationScreen.class, "recyclerView", "getRecyclerView()Landroidx/recyclerview/widget/RecyclerView;", 0), new khb(StartConversationScreen.class, "toolbar", "getToolbar()Lone/me/sdk/uikit/common/toolbar/OneMeToolbar;", 0)};
    public final ExecutorService A0;
    public final cpf B0;
    public final mr5 C0;
    public final cpf D0;
    public final cpf E0;
    public final cpf F0;
    public final cpf G0;
    public final mr5 H0;
    public final t93 I0;
    public final jw4 J0;
    public final or3 K0;
    public final jr X;
    public final r7e Y;
    public final t97 Z;
    public final jj7 a;
    public final sy6 b;
    public final jr c;
    public final jr o;
    public final t97 w0;
    public final n0c x0;
    public final n0c y0;
    public final t97 z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StartConversationScreen() {
        super(null, 0, 3, null);
        int i = 7;
        int i2 = 4;
        int i3 = 5;
        this.a = new jj7(new vfc(27), (s16) null, 6);
        this.b = sy6.d;
        Boolean bool = Boolean.FALSE;
        this.c = new jr(Boolean.class, bool, "start_conversations_widget_is_need_scroll_to_top");
        this.o = new jr(CharSequence.class, null, "start_conversations_widget_search_query");
        jr jrVar = new jr(Boolean.class, bool, "contact_list_widget_is_in_search");
        this.X = jrVar;
        this.Y = new r7e(new vfc(29));
        this.Z = createViewModelLazy(dqd.class, new ypd(0, new opd(0)));
        this.w0 = createViewModelLazy(xf0.class, new ypd(1, new opd(1)));
        this.x0 = viewBinding(kca.o);
        this.y0 = viewBinding(kca.q);
        this.z0 = rna.a.b();
        ExecutorService executorServiceA = ((x4a) ipd.a.getAccessor().c(x4a.class)).a();
        this.A0 = executorServiceA;
        cpf cpfVar = new cpf(this, executorServiceA, i3);
        this.B0 = cpfVar;
        mr5 mr5Var = new mr5(this, executorServiceA, 3);
        this.C0 = mr5Var;
        cpf cpfVar2 = new cpf(this, executorServiceA, i2);
        this.D0 = cpfVar2;
        cpf cpfVar3 = new cpf(this, executorServiceA, i);
        this.E0 = cpfVar3;
        cpf cpfVar4 = new cpf(this, executorServiceA, i2);
        this.F0 = cpfVar4;
        cpf cpfVar5 = new cpf(this, executorServiceA, 8);
        this.G0 = cpfVar5;
        mr5 mr5Var2 = new mr5(this, executorServiceA, i3);
        this.H0 = mr5Var2;
        this.I0 = new t93(new s93(false, 1), cpfVar, cpfVar5, mr5Var, cpfVar2, cpfVar3, cpfVar4, mr5Var2);
        this.J0 = new jw4(i, new u5b(23, this));
        k77 k77Var = L0[2];
        this.K0 = new or3(this, ((Boolean) jrVar.a(this)).booleanValue());
        ez3.N(new ck5(m0().x0.i, new rpd(this, null), 5), getLifecycleScope());
        ez3.N(new ck5(m0().z0, new spd(this, null), 5), getLifecycleScope());
    }

    @Override // defpackage.w07
    public final void A(s07 s07Var) {
        int iOrdinal = s07Var.ordinal();
        if (iOrdinal == 0) {
            mpd.c.P1().b(":invite/phone", null);
        } else if (iOrdinal == 1) {
            mpd.c.P1().b(":invite/qr", null);
        } else {
            if (iOrdinal != 2) {
                throw new NoWhenBranchMatchedException();
            }
            ((ak3) this.Y.getValue()).a(getContext());
        }
    }

    @Override // defpackage.y96
    public final void J(z96 z96Var) {
        bm3.p(this);
        xs7.E(getViewLifecycleScope(), null, null, new vpd(this, z96Var, null), 3);
    }

    @Override // defpackage.jo3
    public final void P() {
        t();
    }

    @Override // defpackage.dk3
    public final void e(long j) {
        ((ak3) this.Y.getValue()).a(getContext());
    }

    @Override // one.me.sdk.arch.Widget
    /* renamed from: getInsetsConfig, reason: from getter */
    public final sy6 getA() {
        return this.b;
    }

    @Override // one.me.sdk.arch.Widget
    public final rnc getScreenDelegate() {
        return this.a;
    }

    public final CharSequence l0() {
        k77 k77Var = L0[1];
        return (CharSequence) this.o.a(this);
    }

    public final dqd m0() {
        return (dqd) this.Z.getValue();
    }

    @Override // defpackage.rr3
    public final void onContextAvailable(Context context) {
        super.onContextAvailable(context);
        ex9 onBackPressedDispatcher = getOnBackPressedDispatcher();
        if (onBackPressedDispatcher != null) {
            onBackPressedDispatcher.a(this.lifecycleOwner, this.K0);
        }
    }

    /* JADX WARN: Type inference failed for: r7v1, types: [qpd] */
    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ConstraintLayout constraintLayout = new ConstraintLayout(layoutInflater.getContext());
        constraintLayout.setId(kca.m);
        nea neaVar = new nea(constraintLayout.getContext(), 6);
        neaVar.setId(kca.q);
        neaVar.setForm(fea.a);
        neaVar.setTitle(lca.f);
        final int i = 0;
        neaVar.setLeftActions(new vda(new u16(this) { // from class: ppd
            public final /* synthetic */ StartConversationScreen b;

            {
                this.b = this;
            }

            @Override // defpackage.u16
            public final Object invoke(Object obj) {
                StartConversationScreen startConversationScreen = this.b;
                switch (i) {
                    case 0:
                        k77[] k77VarArr = StartConversationScreen.L0;
                        ex9 onBackPressedDispatcher = startConversationScreen.getOnBackPressedDispatcher();
                        if (onBackPressedDispatcher != null) {
                            onBackPressedDispatcher.d();
                        }
                        return jue.a;
                    default:
                        int iIntValue = ((Integer) obj).intValue();
                        int iJ = startConversationScreen.G0.j() + startConversationScreen.B0.j();
                        int iJ2 = startConversationScreen.C0.j() + iJ;
                        cpf cpfVar = startConversationScreen.D0;
                        int iJ3 = cpfVar.j() + iJ2;
                        int iJ4 = startConversationScreen.H0.j();
                        CharSequence charSequenceL0 = startConversationScreen.l0();
                        if (!(!(charSequenceL0 == null || charSequenceL0.length() == 0)) && iIntValue >= iJ && iIntValue >= iJ2 && iIntValue >= iJ4 && iIntValue < iJ3) {
                            return ((lk3) ((pg7) cpfVar.C(iIntValue - iJ2))).b;
                        }
                        return null;
                }
            }
        }));
        Continuation continuation = null;
        neaVar.setRightActions(new aea(null, new iea(new upd(this))));
        raa searchView = neaVar.getSearchView();
        if (searchView != null) {
            searchView.setSearchHint(d8.u(neaVar.getContext(), lca.y));
            k77 k77Var = L0[2];
            if (((Boolean) this.X.a(this)).booleanValue()) {
                searchView.setExpandWithAnimation(false);
                searchView.d();
                searchView.setExpandWithAnimation(true);
                searchView.setSearchText(l0());
            }
        }
        re3 re3Var = new re3(-1, -2);
        re3Var.i = 0;
        re3Var.e = 0;
        re3Var.h = 0;
        constraintLayout.addView(neaVar, re3Var);
        final RecyclerView recyclerView = new RecyclerView(constraintLayout.getContext(), null);
        recyclerView.setId(kca.o);
        recyclerView.setItemAnimator(null);
        t93 t93Var = this.I0;
        recyclerView.setAdapter(t93Var);
        recyclerView.getContext();
        recyclerView.setLayoutManager(new LinearLayoutManager(1, false));
        recyclerView.setClipToPadding(false);
        recyclerView.addOnAttachStateChangeListener(new q40(10, recyclerView));
        final int i2 = 1;
        hj2 hj2Var = new hj2(4, new u16(this) { // from class: ppd
            public final /* synthetic */ StartConversationScreen b;

            {
                this.b = this;
            }

            @Override // defpackage.u16
            public final Object invoke(Object obj) {
                StartConversationScreen startConversationScreen = this.b;
                switch (i2) {
                    case 0:
                        k77[] k77VarArr = StartConversationScreen.L0;
                        ex9 onBackPressedDispatcher = startConversationScreen.getOnBackPressedDispatcher();
                        if (onBackPressedDispatcher != null) {
                            onBackPressedDispatcher.d();
                        }
                        return jue.a;
                    default:
                        int iIntValue = ((Integer) obj).intValue();
                        int iJ = startConversationScreen.G0.j() + startConversationScreen.B0.j();
                        int iJ2 = startConversationScreen.C0.j() + iJ;
                        cpf cpfVar = startConversationScreen.D0;
                        int iJ3 = cpfVar.j() + iJ2;
                        int iJ4 = startConversationScreen.H0.j();
                        CharSequence charSequenceL0 = startConversationScreen.l0();
                        if (!(!(charSequenceL0 == null || charSequenceL0.length() == 0)) && iIntValue >= iJ && iIntValue >= iJ2 && iIntValue >= iJ4 && iIntValue < iJ3) {
                            return ((lk3) ((pg7) cpfVar.C(iIntValue - iJ2))).b;
                        }
                        return null;
                }
            }
        });
        ryd rydVar = new ryd(recyclerView, t93Var, hj2Var);
        recyclerView.j(rydVar);
        s59 s59Var = km4.y0;
        final int i3 = 0;
        recyclerView.j(new hk3(hj2Var, s59Var.r(recyclerView), new gk3(this) { // from class: qpd
            public final /* synthetic */ StartConversationScreen b;

            {
                this.b = this;
            }

            @Override // defpackage.gk3
            public final boolean c(int i4) {
                StartConversationScreen startConversationScreen = this.b;
                switch (i3) {
                    case 0:
                        if (i4 != startConversationScreen.C0.j() + startConversationScreen.G0.j() + startConversationScreen.B0.j()) {
                            if (i4 != startConversationScreen.I0.j()) {
                                return false;
                            }
                            CharSequence charSequenceL0 = startConversationScreen.l0();
                            if (charSequenceL0 != null && charSequenceL0.length() != 0) {
                                return false;
                            }
                        }
                        return true;
                    default:
                        k77[] k77VarArr = StartConversationScreen.L0;
                        CharSequence charSequenceL02 = startConversationScreen.l0();
                        return !(charSequenceL02 == null || charSequenceL02.length() == 0);
                }
            }
        }));
        recyclerView.j(new iq(5));
        final int i4 = 1;
        recyclerView.j(new ryd(recyclerView, t93Var, new hj2(3, new u16(this) { // from class: npd
            public final /* synthetic */ StartConversationScreen b;

            {
                this.b = this;
            }

            @Override // defpackage.u16
            public final Object invoke(Object obj) {
                RecyclerView recyclerView2 = recyclerView;
                StartConversationScreen startConversationScreen = this.b;
                Integer num = (Integer) obj;
                switch (i4) {
                    case 0:
                        int iIntValue = num.intValue();
                        k77[] k77VarArr = StartConversationScreen.L0;
                        CharSequence charSequenceL0 = startConversationScreen.l0();
                        if (charSequenceL0 == null || charSequenceL0.length() == 0) {
                            return null;
                        }
                        int iL = startConversationScreen.I0.l(iIntValue);
                        if (iL == p2a.m) {
                            return recyclerView2.getResources().getString(rhc.x0);
                        }
                        if (iL == p2a.p) {
                            return recyclerView2.getResources().getString(rhc.z0);
                        }
                        if (iL == p2a.s) {
                            return recyclerView2.getResources().getString(rhc.A0);
                        }
                        return null;
                    default:
                        int iIntValue2 = num.intValue();
                        k77[] k77VarArr2 = StartConversationScreen.L0;
                        CharSequence charSequenceL02 = startConversationScreen.l0();
                        if (!(!(charSequenceL02 == null || charSequenceL02.length() == 0)) && startConversationScreen.I0.l(iIntValue2) == p2a.s) {
                            return recyclerView2.getResources().getString(lca.x);
                        }
                        return null;
                }
            }
        })));
        final int i5 = 1;
        recyclerView.j(new es5(s59Var.r(recyclerView), (qpd) new gk3(this) { // from class: qpd
            public final /* synthetic */ StartConversationScreen b;

            {
                this.b = this;
            }

            @Override // defpackage.gk3
            public final boolean c(int i42) {
                StartConversationScreen startConversationScreen = this.b;
                switch (i5) {
                    case 0:
                        if (i42 != startConversationScreen.C0.j() + startConversationScreen.G0.j() + startConversationScreen.B0.j()) {
                            if (i42 != startConversationScreen.I0.j()) {
                                return false;
                            }
                            CharSequence charSequenceL0 = startConversationScreen.l0();
                            if (charSequenceL0 != null && charSequenceL0.length() != 0) {
                                return false;
                            }
                        }
                        return true;
                    default:
                        k77[] k77VarArr = StartConversationScreen.L0;
                        CharSequence charSequenceL02 = startConversationScreen.l0();
                        return !(charSequenceL02 == null || charSequenceL02.length() == 0);
                }
            }
        }));
        final int i6 = 0;
        recyclerView.j(new ryd(recyclerView, t93Var, new hj2(2, new u16(this) { // from class: npd
            public final /* synthetic */ StartConversationScreen b;

            {
                this.b = this;
            }

            @Override // defpackage.u16
            public final Object invoke(Object obj) {
                RecyclerView recyclerView2 = recyclerView;
                StartConversationScreen startConversationScreen = this.b;
                Integer num = (Integer) obj;
                switch (i6) {
                    case 0:
                        int iIntValue = num.intValue();
                        k77[] k77VarArr = StartConversationScreen.L0;
                        CharSequence charSequenceL0 = startConversationScreen.l0();
                        if (charSequenceL0 == null || charSequenceL0.length() == 0) {
                            return null;
                        }
                        int iL = startConversationScreen.I0.l(iIntValue);
                        if (iL == p2a.m) {
                            return recyclerView2.getResources().getString(rhc.x0);
                        }
                        if (iL == p2a.p) {
                            return recyclerView2.getResources().getString(rhc.z0);
                        }
                        if (iL == p2a.s) {
                            return recyclerView2.getResources().getString(rhc.A0);
                        }
                        return null;
                    default:
                        int iIntValue2 = num.intValue();
                        k77[] k77VarArr2 = StartConversationScreen.L0;
                        CharSequence charSequenceL02 = startConversationScreen.l0();
                        if (!(!(charSequenceL02 == null || charSequenceL02.length() == 0)) && startConversationScreen.I0.l(iIntValue2) == p2a.s) {
                            return recyclerView2.getResources().getString(lca.x);
                        }
                        return null;
                }
            }
        })));
        urd.B(new rb(rydVar, continuation, 4), recyclerView);
        re3 re3Var2 = new re3(-1, 0);
        re3Var2.j = neaVar.getId();
        re3Var2.e = 0;
        re3Var2.h = 0;
        re3Var2.l = 0;
        constraintLayout.addView(recyclerView, re3Var2);
        return constraintLayout;
    }

    @Override // defpackage.rr3
    public final void onDestroyView(View view) {
        this.I0.B(this.J0);
    }

    @Override // defpackage.rr3
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        if (i == 156) {
            qna qnaVar = (qna) this.z0.getValue();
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
        super.onViewCreated(view);
        ez3.N(new ck5(m0().A0, new wpd(this, null), 5), getViewLifecycleScope());
        ez3.N(new v11(m0().w0, ((xf0) this.w0.getValue()).w0, new f5c(this, (Continuation) null, 5), 4), getViewLifecycleScope());
        this.I0.z(this.J0);
    }

    @Override // defpackage.sn3
    public final void t() {
        ((qna) this.z0.getValue()).f(new jrf(this, 1), qna.e, 156);
    }

    @Override // defpackage.dk3
    public final void v(long j) {
        dqd dqdVarM0 = m0();
        taf.n(dqdVarM0, ((n3a) ((pae) dqdVarM0.o.getValue())).a(), null, new cqd(dqdVarM0, j, null), 2);
        bm3.q(requireActivity());
    }

    @Override // defpackage.sn3
    public final void w(int i) {
        if (tpd.$EnumSwitchMapping$0[hr1.t(i)] != 1) {
            t();
        } else if (Build.VERSION.SDK_INT >= 33) {
            ((qna) this.z0.getValue()).f(new jrf(this, 1), qna.k, 177);
        }
    }
}
