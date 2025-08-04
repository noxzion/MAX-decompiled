package one.me.calllist.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.appbar.AppBarLayout$ScrollingViewBehavior;
import defpackage.a24;
import defpackage.a71;
import defpackage.b20;
import defpackage.c71;
import defpackage.ck5;
import defpackage.ctb;
import defpackage.dh4;
import defpackage.dm;
import defpackage.e71;
import defpackage.ez3;
import defpackage.f71;
import defpackage.fea;
import defpackage.fm;
import defpackage.gq3;
import defpackage.grd;
import defpackage.h1a;
import defpackage.hda;
import defpackage.hw4;
import defpackage.hx0;
import defpackage.i1a;
import defpackage.j1a;
import defpackage.j9;
import defpackage.jrf;
import defpackage.k23;
import defpackage.k77;
import defpackage.khb;
import defpackage.lc3;
import defpackage.m7c;
import defpackage.mqc;
import defpackage.n0c;
import defpackage.n23;
import defpackage.n2a;
import defpackage.n7c;
import defpackage.nea;
import defpackage.nt3;
import defpackage.ob7;
import defpackage.p61;
import defpackage.phc;
import defpackage.qna;
import defpackage.rna;
import defpackage.s;
import defpackage.sob;
import defpackage.sp1;
import defpackage.swb;
import defpackage.sy6;
import defpackage.t97;
import defpackage.ur3;
import defpackage.we1;
import defpackage.wn6;
import defpackage.wx3;
import defpackage.y61;
import defpackage.z61;
import kotlin.Metadata;
import one.me.calllist.ui.CallHistoryScreen;
import one.me.sdk.arch.Widget;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lone/me/calllist/ui/CallHistoryScreen;", "Lone/me/sdk/arch/Widget;", "Llc3;", "<init>", "()V", "call-list_release"}, k = 1, mv = {2, 0, 0})
/* loaded from: classes.dex */
public final class CallHistoryScreen extends Widget implements lc3 {
    public static final /* synthetic */ k77[] G0;
    public static final int[] H0;
    public final n0c A0;
    public final f71 B0;
    public final p61 C0;
    public ur3 D0;
    public final sy6 E0;
    public final String F0;
    public final n0c X;
    public final n0c Y;
    public final n0c Z;
    public final t97 a;
    public final t97 b;
    public final t97 c;
    public final t97 o;
    public final n0c w0;
    public final n0c x0;
    public final n0c y0;
    public final n0c z0;

    static {
        khb khbVar = new khb(CallHistoryScreen.class, "container", "getContainer()Landroidx/coordinatorlayout/widget/CoordinatorLayout;", 0);
        n7c n7cVar = m7c.a;
        G0 = new k77[]{khbVar, wn6.e(n7cVar, CallHistoryScreen.class, "toolbar", "getToolbar()Lone/me/sdk/uikit/common/toolbar/OneMeToolbar;", 0), wn6.f(CallHistoryScreen.class, "callTabLayout", "getCallTabLayout()Lone/me/common/tablayout/OneMeTabLayout;", 0, n7cVar), wn6.f(CallHistoryScreen.class, "callHistoryPager", "getCallHistoryPager()Landroidx/viewpager2/widget/ViewPager2;", 0, n7cVar), wn6.f(CallHistoryScreen.class, "createGroupCallButton", "getCreateGroupCallButton()Lone/me/calllist/view/CallActionItemView;", 0, n7cVar), wn6.f(CallHistoryScreen.class, "callToContactButton", "getCallToContactButton()Lone/me/calllist/view/CallActionItemView;", 0, n7cVar), wn6.f(CallHistoryScreen.class, "micPermissionBanner", "getMicPermissionBanner()Lone/me/sdk/uikit/common/banner/OneMeCompactBannerView;", 0, n7cVar), wn6.f(CallHistoryScreen.class, "callEmptyHistoryView", "getCallEmptyHistoryView()Lone/me/sdk/uikit/common/emptyview/OneMeEmptyView;", 0, n7cVar)};
        H0 = new int[]{-11664148, -7436801};
    }

    public CallHistoryScreen() {
        super(null, 0, 3, null);
        this.a = mqc.l;
        this.b = rna.a.b();
        this.c = createViewModelLazy(e71.class, new s(10, new y61(this, 1)));
        this.o = ez3.O(3, new y61(this, 2));
        this.X = viewBinding(i1a.h);
        this.Y = viewBinding(i1a.j);
        this.Z = viewBinding(sob.call_history_tabs);
        this.w0 = viewBinding(sob.call_history_pager);
        this.x0 = viewBinding(i1a.i);
        this.y0 = viewBinding(i1a.g);
        this.z0 = viewBinding(i1a.f);
        this.A0 = viewBinding(sob.call_history_empty);
        f71 f71Var = new f71();
        f71Var.a = hw4.a;
        this.B0 = f71Var;
        this.C0 = new p61(this);
        this.E0 = sy6.d;
        this.F0 = "call_history_scope_id";
    }

    @Override // one.me.sdk.arch.Widget
    /* renamed from: getInsetsConfig, reason: from getter */
    public final sy6 getA() {
        return this.E0;
    }

    @Override // one.me.sdk.arch.Widget
    /* renamed from: getScopeId-IluPPks, reason: not valid java name and from getter */
    public final String getO0() {
        return this.F0;
    }

    @Override // defpackage.lc3
    public final void i(int i, Bundle bundle) {
        ((we1) this.o.getValue()).g(i);
    }

    public final ViewPager2 l0() {
        return (ViewPager2) this.w0.T0(this, G0[3]);
    }

    public final e71 m0() {
        return (e71) this.c.getValue();
    }

    @Override // defpackage.rr3
    public final void onAttach(View view) {
        Object value;
        super.onAttach(view);
        grd grdVar = m0().x0;
        do {
            value = grdVar.getValue();
        } while (!grdVar.b(value, sp1.a((sp1) value, null, false, !((qna) r6.X.getValue()).b(qna.h), 3)));
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        LinearLayout linearLayout = new LinearLayout(layoutInflater.getContext());
        final int i = 1;
        linearLayout.setOrientation(1);
        nea neaVar = new nea(linearLayout.getContext(), 6);
        neaVar.setId(i1a.j);
        neaVar.setForm(fea.b);
        neaVar.setTitle(ctb.call_history_call_title);
        neaVar.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        linearLayout.addView(neaVar);
        CoordinatorLayout coordinatorLayout = new CoordinatorLayout(linearLayout.getContext(), null);
        coordinatorLayout.setId(i1a.h);
        coordinatorLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        fm fmVar = new fm(coordinatorLayout.getContext());
        fmVar.setElevation(dh4.c().getDisplayMetrics().density * 0.0f);
        fmVar.setLayoutParams(new nt3(-1, -2));
        fmVar.setBackground(null);
        n23 n23Var = new n23(fmVar.getContext());
        n23Var.setTitleEnabled(false);
        dm dmVar = new dm(-1, -2);
        dmVar.a = 3;
        n23Var.setLayoutParams(dmVar);
        LinearLayout linearLayout2 = new LinearLayout(n23Var.getContext());
        linearLayout2.setOrientation(1);
        n2a n2aVar = new n2a(linearLayout2.getContext(), null);
        n2aVar.setId(i1a.f);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        float f = 12;
        layoutParams.setMarginStart(a24.X(dh4.c().getDisplayMetrics().density * f));
        layoutParams.setMarginEnd(a24.X(dh4.c().getDisplayMetrics().density * f));
        layoutParams.bottomMargin = a24.X(f * dh4.c().getDisplayMetrics().density);
        n2aVar.setLayoutParams(layoutParams);
        n2aVar.setTitle(n2aVar.getContext().getString(j1a.d));
        n2aVar.setSubtitle(n2aVar.getContext().getString(j1a.c));
        float f2 = 24;
        n2aVar.x(gq3.b(n2aVar.getContext(), phc.W0), a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(f2 * dh4.c().getDisplayMetrics().density));
        n2aVar.V0.setColors(H0, new float[]{0.0f, 1.0f});
        a24.Z(n2aVar, 300L, new View.OnClickListener(this) { // from class: x61
            public final /* synthetic */ CallHistoryScreen b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CallHistoryScreen callHistoryScreen = this.b;
                switch (i) {
                    case 0:
                        k77[] k77VarArr = CallHistoryScreen.G0;
                        e71 e71VarM0 = callHistoryScreen.m0();
                        a01 a01Var = new a01(10);
                        we1 we1Var = e71VarM0.o;
                        we1Var.c();
                        we1Var.j = true;
                        qna qnaVarE = we1Var.e();
                        jrf jrfVar = we1Var.a;
                        if (!qnaVarE.a(false, jrfVar)) {
                            we1Var.l = a01Var;
                            we1Var.h = null;
                            we1Var.i = false;
                            break;
                        } else if (!((ed3) we1Var.d.getValue()).f()) {
                            jrfVar.b();
                            break;
                        } else {
                            a01Var.invoke();
                            break;
                        }
                    default:
                        ((qna) callHistoryScreen.b.getValue()).f(new jrf(callHistoryScreen, 0), qna.h, 160);
                        break;
                }
            }
        });
        linearLayout2.addView(n2aVar);
        hx0 hx0Var = new hx0(linearLayout2.getContext(), null);
        float f3 = 16;
        float f4 = 0;
        hx0Var.setPadding(a24.X(dh4.c().getDisplayMetrics().density * f3), a24.X(dh4.c().getDisplayMetrics().density * f4), a24.X(dh4.c().getDisplayMetrics().density * f3), a24.X(dh4.c().getDisplayMetrics().density * f4));
        hx0Var.setId(i1a.g);
        hx0Var.setActionIcon(h1a.b);
        hx0Var.setActionText(ctb.call_history_call_contact_action);
        a24.Z(hx0Var, 300L, new b20(2));
        float f5 = 52;
        hx0Var.setLayoutParams(new LinearLayout.LayoutParams(-1, a24.X(dh4.c().getDisplayMetrics().density * f5)));
        linearLayout2.addView(hx0Var);
        hx0 hx0Var2 = new hx0(linearLayout2.getContext(), null);
        hx0Var2.setPadding(a24.X(dh4.c().getDisplayMetrics().density * f3), a24.X(dh4.c().getDisplayMetrics().density * f4), a24.X(f3 * dh4.c().getDisplayMetrics().density), a24.X(f4 * dh4.c().getDisplayMetrics().density));
        hx0Var2.setId(i1a.i);
        hx0Var2.setActionIcon(h1a.f);
        hx0Var2.setActionText(ctb.call_history_call_create_group_call_by_link);
        final int i2 = 0;
        a24.Z(hx0Var2, 300L, new View.OnClickListener(this) { // from class: x61
            public final /* synthetic */ CallHistoryScreen b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CallHistoryScreen callHistoryScreen = this.b;
                switch (i2) {
                    case 0:
                        k77[] k77VarArr = CallHistoryScreen.G0;
                        e71 e71VarM0 = callHistoryScreen.m0();
                        a01 a01Var = new a01(10);
                        we1 we1Var = e71VarM0.o;
                        we1Var.c();
                        we1Var.j = true;
                        qna qnaVarE = we1Var.e();
                        jrf jrfVar = we1Var.a;
                        if (!qnaVarE.a(false, jrfVar)) {
                            we1Var.l = a01Var;
                            we1Var.h = null;
                            we1Var.i = false;
                            break;
                        } else if (!((ed3) we1Var.d.getValue()).f()) {
                            jrfVar.b();
                            break;
                        } else {
                            a01Var.invoke();
                            break;
                        }
                    default:
                        ((qna) callHistoryScreen.b.getValue()).f(new jrf(callHistoryScreen, 0), qna.h, 160);
                        break;
                }
            }
        });
        hx0Var2.setVisibility(8);
        hx0Var2.setLayoutParams(new LinearLayout.LayoutParams(-1, a24.X(f5 * dh4.c().getDisplayMetrics().density)));
        linearLayout2.addView(hx0Var2);
        linearLayout2.setLayoutParams(new k23(-1, -2));
        n23Var.addView(linearLayout2);
        fmVar.addView(n23Var);
        hda hdaVar = new hda(fmVar.getContext(), null);
        hdaVar.setId(sob.call_history_tabs);
        hdaVar.setTabMode(0);
        hdaVar.setLayoutParams(new dm(-1, -2));
        fmVar.addView(hdaVar);
        fmVar.setStateListAnimator(null);
        coordinatorLayout.addView(fmVar);
        ViewPager2 viewPager2 = new ViewPager2(coordinatorLayout.getContext());
        viewPager2.setId(sob.call_history_pager);
        nt3 nt3Var = new nt3(-1, -1);
        nt3Var.b(new AppBarLayout$ScrollingViewBehavior());
        viewPager2.setLayoutParams(nt3Var);
        swb.r(viewPager2);
        coordinatorLayout.addView(viewPager2);
        linearLayout.addView(coordinatorLayout);
        return linearLayout;
    }

    @Override // defpackage.rr3
    public final void onDestroyView(View view) {
        grd grdVar;
        Object value;
        super.onDestroyView(view);
        if (!requireActivity().isChangingConfigurations()) {
            l0().setAdapter(null);
            e71 e71VarM0 = m0();
            do {
                grdVar = e71VarM0.Z;
                value = grdVar.getValue();
            } while (!grdVar.b(value, new c71()));
        }
        ur3 ur3Var = this.D0;
        if (ur3Var != null) {
            ur3Var.c();
        }
        this.D0 = null;
    }

    @Override // defpackage.rr3
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (((we1) this.o.getValue()).b(i, strArr, iArr)) {
            return;
        }
        if (i == 160 && ((qna) this.b.getValue()).b(strArr)) {
            ((n2a) this.z0.T0(this, G0[6])).setVisibility(8);
            return;
        }
        for (int i2 : iArr) {
            if (i2 == -1) {
                new jrf(this, 0).g(j1a.b, j1a.a);
                return;
            }
        }
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        grd grdVar = m0().y0;
        ob7 ob7Var = ob7.o;
        ez3.N(new ck5(wx3.e(grdVar, getViewLifecycleOwner().R(), ob7Var), new z61(null, this), 5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(m0().w0, getViewLifecycleOwner().R(), ob7Var), new a71(null, this), 5), getViewLifecycleScope());
        l0().setAdapter(this.C0);
        l0().setOffscreenPageLimit(1);
        hda hdaVar = (hda) this.Z.T0(this, G0[2]);
        ViewPager2 viewPager2L0 = l0();
        f71 f71Var = this.B0;
        f71Var.getClass();
        ur3 ur3Var = new ur3(hdaVar, viewPager2L0, new j9(f71Var, 7, hdaVar));
        ur3Var.a();
        this.D0 = ur3Var;
    }
}
