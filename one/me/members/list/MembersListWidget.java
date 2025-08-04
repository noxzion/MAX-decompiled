package one.me.members.list;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import defpackage.ai8;
import defpackage.aj8;
import defpackage.bc;
import defpackage.c3d;
import defpackage.ch2;
import defpackage.ck5;
import defpackage.ck8;
import defpackage.cpf;
import defpackage.e3;
import defpackage.ej8;
import defpackage.ek8;
import defpackage.ez3;
import defpackage.fj8;
import defpackage.g37;
import defpackage.gp0;
import defpackage.hc9;
import defpackage.hp0;
import defpackage.hwf;
import defpackage.i41;
import defpackage.inc;
import defpackage.jjd;
import defpackage.jr;
import defpackage.js5;
import defpackage.k77;
import defpackage.khb;
import defpackage.lj8;
import defpackage.m7c;
import defpackage.mr5;
import defpackage.n0c;
import defpackage.ob7;
import defpackage.s6a;
import defpackage.s93;
import defpackage.sy6;
import defpackage.t61;
import defpackage.t93;
import defpackage.t97;
import defpackage.taf;
import defpackage.tq3;
import defpackage.tw2;
import defpackage.u24;
import defpackage.uj8;
import defpackage.vj8;
import defpackage.wia;
import defpackage.wj8;
import defpackage.wn6;
import defpackage.wx3;
import defpackage.x54;
import defpackage.xj8;
import defpackage.xp0;
import defpackage.yj8;
import defpackage.zi8;
import defpackage.zj8;
import kotlin.Metadata;
import one.me.sdk.arch.Widget;
import one.me.sdk.lists.widgets.EndlessRecyclerView2;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bB\u0019\b\u0016\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u0006\u001a\u00020\u000b¢\u0006\u0004\b\u0007\u0010\f¨\u0006\r"}, d2 = {"Lone/me/members/list/MembersListWidget;", "Lone/me/sdk/arch/Widget;", "Lzi8;", "Lai8;", "Ltq3;", "Landroid/os/Bundle;", "args", "<init>", "(Landroid/os/Bundle;)V", "Linc;", "scopeId", "Laj8;", "(Ljava/lang/String;Laj8;Lx54;)V", "members-list_release"}, k = 1, mv = {2, 0, 0})
@SuppressLint({"ValidController"})
/* loaded from: classes2.dex */
public final class MembersListWidget extends Widget implements zi8, ai8, tq3 {
    public static final /* synthetic */ k77[] H0 = {new khb(MembersListWidget.class, "membersListArgs", "getMembersListArgs()Lone/me/members/list/MembersListArgs;", 0), c3d.g(m7c.a, MembersListWidget.class, "contextMenuJob", "getContextMenuJob()Lkotlinx/coroutines/Job;"), new hc9(MembersListWidget.class, "selectedMemberIdForAction", "getSelectedMemberIdForAction()Ljava/lang/Long;"), new khb(MembersListWidget.class, "recyclerView", "getRecyclerView()Lone/me/sdk/lists/widgets/EndlessRecyclerView2;", 0)};
    public final i41 A0;
    public final i41 B0;
    public final t97 C0;
    public final t93 D0;
    public final n0c E0;
    public tw2 F0;
    public u24 G0;
    public final e3 X;
    public final t97 Y;
    public final jr Z;
    public final jr a;
    public final long b;
    public final ch2 c;
    public final Integer o;
    public final sy6 w0;
    public final cpf x0;
    public final mr5 y0;
    public final mr5 z0;

    public MembersListWidget(String str, aj8 aj8Var, x54 x54Var) {
        this(jjd.j(new wia("arg_scope_id", new inc(str)), new wia("memberslist:args", aj8Var)));
    }

    @Override // one.me.sdk.arch.Widget
    /* renamed from: getInsetsConfig, reason: from getter */
    public final sy6 getW0() {
        return this.w0;
    }

    public final aj8 l0() {
        k77 k77Var = H0[0];
        return (aj8) this.a.a(this);
    }

    public final EndlessRecyclerView2 m0() {
        return (EndlessRecyclerView2) this.E0.T0(this, H0[3]);
    }

    public final lj8 n0() {
        return (lj8) this.Y.getValue();
    }

    public final uj8 o0() {
        return (uj8) this.C0.getValue();
    }

    @Override // defpackage.rr3
    public final void onAttach(View view) {
        ((ck8) o0().w0.getValue()).e();
        ez3.N(new ck5(n0().w0, new yj8(2, null), 5), getViewLifecycleScope());
        ez3.N(new ck5(n0().Y, new zj8(null, this), 5), getViewLifecycleScope());
        ez3.N(new ck5(n0().y0, new hp0(2, o0(), uj8.class, "searchMembers", "searchMembers(Ljava/lang/String;)V", 4, 19), 5), getViewLifecycleScope());
        bc bcVar = o0().C0;
        ob7 ob7Var = ob7.o;
        ez3.N(new ck5(wx3.e(bcVar, getViewLifecycleOwner().R(), ob7Var), new wj8(null, this, view), 5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(n0().w0, getViewLifecycleOwner().R(), ob7Var), new xj8(null, this), 5), getViewLifecycleScope());
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        EndlessRecyclerView2 endlessRecyclerView2 = new EndlessRecyclerView2(getContext(), null, 6);
        endlessRecyclerView2.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        endlessRecyclerView2.setId(s6a.c);
        endlessRecyclerView2.setItemAnimator(null);
        t93 t93Var = this.D0;
        endlessRecyclerView2.setAdapter(t93Var);
        endlessRecyclerView2.getContext();
        endlessRecyclerView2.setLayoutManager(new LinearLayoutManager(1, false));
        endlessRecyclerView2.setClipToPadding(false);
        gp0.l(endlessRecyclerView2);
        endlessRecyclerView2.setPager(new t61(this, 5));
        endlessRecyclerView2.setIgnoreRefreshingFlagsForScrollEvent(true);
        endlessRecyclerView2.setThreshold(10);
        endlessRecyclerView2.setDelegate(new xp0(this.A0));
        if (t93Var.j() > 0) {
            endlessRecyclerView2.measure(View.MeasureSpec.makeMeasureSpec(endlessRecyclerView2.getContext().getResources().getDisplayMetrics().widthPixels, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(endlessRecyclerView2.getContext().getResources().getDisplayMetrics().heightPixels, Integer.MIN_VALUE));
        }
        return endlessRecyclerView2;
    }

    @Override // defpackage.tq3
    public final void onDismiss() {
        k77[] k77VarArr = H0;
        k77 k77Var = k77VarArr[2];
        this.Z.b(this, null);
        g37 g37Var = (g37) this.X.T0(this, k77VarArr[1]);
        if (g37Var != null) {
            g37Var.cancel(null);
        }
    }

    @Override // defpackage.tq3
    public final void y(int i, Bundle bundle) {
        k77[] k77VarArr = H0;
        k77 k77Var = k77VarArr[2];
        jr jrVar = this.Z;
        Long l = (Long) jrVar.a(this);
        if (l != null) {
            long jLongValue = l.longValue();
            lj8 lj8VarN0 = n0();
            lj8VarN0.getClass();
            taf.o(lj8VarN0.X, new fj8(i, jLongValue));
        }
        k77 k77Var2 = k77VarArr[2];
        jrVar.b(this, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MembersListWidget(Bundle bundle) {
        super(bundle, 0, 2, null);
        int i = 1;
        int i2 = 9;
        int i3 = 2;
        this.a = new jr(aj8.class, "memberslist:args");
        this.b = l0().a;
        this.c = l0().b;
        this.o = l0().o;
        this.X = hwf.t();
        Object objE = ek8.E(bundle, "arg_scope_id", inc.class);
        if (objE != null) {
            this.Y = m40getSharedViewModelcp94BC8(((inc) ((Parcelable) objE)).a, lj8.class, null);
            this.Z = new jr(Long.class, null, "selected_member_id_for_action");
            this.w0 = sy6.c;
            ej8 ej8Var = ej8.a;
            cpf cpfVar = new cpf(this, ej8Var.b(), i2);
            this.x0 = cpfVar;
            mr5 mr5Var = new mr5(this, ej8Var.b(), i2);
            this.y0 = mr5Var;
            mr5 mr5Var2 = new mr5(this, ej8Var.b(), i2);
            this.z0 = mr5Var2;
            i41 i41Var = new i41(ej8Var.b(), 6);
            this.A0 = i41Var;
            i41 i41Var2 = new i41(ej8Var.b(), i3);
            this.B0 = i41Var2;
            this.C0 = createViewModelLazy(uj8.class, new js5(24, new vj8(this, i)));
            this.D0 = new t93(new s93(false, 1), mr5Var, cpfVar, mr5Var2, i41Var, i41Var2);
            this.E0 = viewBinding(s6a.c);
            return;
        }
        throw new IllegalArgumentException(wn6.i("No value passed for key arg_scope_id of type ", inc.class.getSimpleName(), " in bundle").toString());
    }
}
