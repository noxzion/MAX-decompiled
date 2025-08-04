package one.me.calls.ui.ui.call.panels;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import defpackage.aj1;
import defpackage.ck5;
import defpackage.ez3;
import defpackage.hr1;
import defpackage.ih1;
import defpackage.inc;
import defpackage.jh1;
import defpackage.jjd;
import defpackage.jl1;
import defpackage.jr;
import defpackage.k77;
import defpackage.khb;
import defpackage.kl1;
import defpackage.lhd;
import defpackage.m7c;
import defpackage.ml1;
import defpackage.n0c;
import defpackage.nl1;
import defpackage.o1a;
import defpackage.ob7;
import defpackage.ol1;
import defpackage.pl1;
import defpackage.s;
import defpackage.t97;
import defpackage.taf;
import defpackage.tq3;
import defpackage.uob;
import defpackage.wia;
import defpackage.wn6;
import defpackage.wx3;
import defpackage.x54;
import defpackage.yk1;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import one.me.sdk.arch.Widget;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\n¨\u0006\u000b"}, d2 = {"Lone/me/calls/ui/ui/call/panels/CallTopPanelWidget;", "Lone/me/sdk/arch/Widget;", "Ltq3;", "Lkl1;", "Landroid/os/Bundle;", "args", "<init>", "(Landroid/os/Bundle;)V", "Linc;", "scopeId", "(Ljava/lang/String;Lx54;)V", "calls-ui_release"}, k = 1, mv = {2, 0, 0})
@SuppressLint({"ValidController"})
/* loaded from: classes.dex */
public final class CallTopPanelWidget extends Widget implements tq3, kl1 {
    public static final /* synthetic */ k77[] o = {new khb(CallTopPanelWidget.class, "parentScopeId", "getParentScopeId-IluPPks()Ljava/lang/String;", 0), wn6.e(m7c.a, CallTopPanelWidget.class, "callTopPanel", "getCallTopPanel()Lone/me/calls/ui/view/controls/CallTopControlViewWrapper;", 0)};
    public final t97 a;
    public final t97 b;
    public final n0c c;

    public CallTopPanelWidget(String str, x54 x54Var) {
        this(jjd.j(new wia(Widget.ARG_SCOPE_ID, new inc(str))));
    }

    public final jl1 l0() {
        return (jl1) this.c.T0(this, o[1]);
    }

    public final ml1 m0() {
        return (ml1) this.b.getValue();
    }

    @Override // defpackage.rr3
    public final void onAttach(View view) {
        ez3.N(new ck5(wx3.e(m0().o, getViewLifecycleOwner().R(), ob7.o), new pl1(null, this), 5), getViewLifecycleScope());
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        jl1 jl1Var = new jl1(getContext());
        jl1Var.setId(uob.call_top_control);
        return jl1Var;
    }

    @Override // defpackage.rr3
    public final void onDestroyView(View view) {
        super.onDestroyView(view);
        l0().a();
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        l0().setClickListener(new lhd(6, this));
    }

    @Override // defpackage.zk1
    public final void x(yk1 yk1Var) {
        if (!((aj1) this.a.getValue()).u() || getView() == null) {
            return;
        }
        int i = yk1Var != null ? yk1Var.a : 0;
        int i2 = i == 0 ? -1 : ol1.$EnumSwitchMapping$0[hr1.t(i)];
        if (i2 != -1) {
            if (i2 == 1) {
                l0().setTitle(yk1Var.b);
                l0().setStatus(yk1Var.c);
            } else {
                if (i2 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                l0().setTitle(null);
                l0().setStatus(null);
            }
        }
    }

    @Override // defpackage.tq3
    public final void y(int i, Bundle bundle) {
        if (i == o1a.F) {
            taf.o(m0().b.Q0, ih1.C);
        } else if (i == o1a.q) {
            taf.o(m0().b.Q0, jh1.C);
        }
    }

    public CallTopPanelWidget(Bundle bundle) {
        super(bundle, 0, 2, null);
        jr jrVar = new jr(inc.class, new inc("default"), Widget.ARG_SCOPE_ID);
        k77 k77Var = o[0];
        this.a = m40getSharedViewModelcp94BC8(((inc) jrVar.a(this)).a, aj1.class, null);
        this.b = createViewModelLazy(ml1.class, new s(19, new nl1(0, this)));
        this.c = viewBinding(uob.call_top_control);
    }
}
