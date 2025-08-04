package one.me.profile.screens.changeowner;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import defpackage.a02;
import defpackage.aea;
import defpackage.aj8;
import defpackage.aw2;
import defpackage.ax2;
import defpackage.az1;
import defpackage.b02;
import defpackage.bm3;
import defpackage.bv2;
import defpackage.ch2;
import defpackage.ck5;
import defpackage.d02;
import defpackage.di1;
import defpackage.e02;
import defpackage.ez3;
import defpackage.gy9;
import defpackage.hge;
import defpackage.hhd;
import defpackage.i22;
import defpackage.iea;
import defpackage.j8a;
import defpackage.jj7;
import defpackage.jjd;
import defpackage.jr;
import defpackage.k77;
import defpackage.khb;
import defpackage.l;
import defpackage.l05;
import defpackage.l8a;
import defpackage.lc3;
import defpackage.lj8;
import defpackage.m7c;
import defpackage.n0c;
import defpackage.n3a;
import defpackage.n7c;
import defpackage.nea;
import defpackage.nl1;
import defpackage.oaa;
import defpackage.ob7;
import defpackage.pae;
import defpackage.phc;
import defpackage.pk;
import defpackage.r6b;
import defpackage.rnc;
import defpackage.s;
import defpackage.s16;
import defpackage.sy6;
import defpackage.t97;
import defpackage.taf;
import defpackage.us8;
import defpackage.vda;
import defpackage.vdb;
import defpackage.vgc;
import defpackage.wia;
import defpackage.wn6;
import defpackage.wx3;
import defpackage.yz1;
import defpackage.zz1;
import kotlin.Metadata;
import one.me.members.list.MembersListWidget;
import one.me.sdk.arch.Widget;
import ru.ok.android.externcalls.sdk.api.ApiProtocol;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0019\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0006\u0010\f¨\u0006\r"}, d2 = {"Lone/me/profile/screens/changeowner/ChangeOwnerScreen;", "Lone/me/sdk/arch/Widget;", "Loaa;", "Llc3;", "Landroid/os/Bundle;", "args", "<init>", "(Landroid/os/Bundle;)V", "", ApiProtocol.PARAM_CHAT_ID, "", "leaveFromChat", "(JZ)V", "profile_release"}, k = 1, mv = {2, 0, 0})
@SuppressLint({"ValidController"})
/* loaded from: classes2.dex */
public final class ChangeOwnerScreen extends Widget implements oaa, lc3 {
    public static final /* synthetic */ k77[] y0;
    public final String X;
    public final t97 Y;
    public final t97 Z;
    public final jj7 a;
    public final sy6 b;
    public final jr c;
    public final jr o;
    public final n0c w0;
    public final n0c x0;

    static {
        khb khbVar = new khb(ChangeOwnerScreen.class, ApiProtocol.PARAM_CHAT_ID, "getChatId()J", 0);
        n7c n7cVar = m7c.a;
        y0 = new k77[]{khbVar, wn6.e(n7cVar, ChangeOwnerScreen.class, "leaveFromChat", "getLeaveFromChat()Z", 0), wn6.f(ChangeOwnerScreen.class, "toolbar", "getToolbar()Lone/me/sdk/uikit/common/toolbar/OneMeToolbar;", 0, n7cVar), wn6.f(ChangeOwnerScreen.class, "membersListRouter", "getMembersListRouter()Lone/me/sdk/arch/navigation/ChildSlotRouter;", 0, n7cVar)};
    }

    public ChangeOwnerScreen(Bundle bundle) {
        super(bundle, 0, 2, null);
        this.a = new jj7(new di1(27), (s16) null, 6);
        this.b = sy6.d;
        this.c = new jr(Long.class, "chat_id");
        this.o = new jr(Boolean.class, "leave_chat");
        this.X = us8.j(l0(), "profile:chatMembersList:{", "}");
        this.Y = createViewModelLazy(e02.class, new s(20, new nl1(4, this)));
        this.Z = createViewModelLazy(lj8.class, new s(21, new di1(28)));
        this.w0 = viewBinding(j8a.t);
        this.x0 = childSlotRouter(j8a.s);
    }

    @Override // defpackage.oaa
    public final void I(CharSequence charSequence) {
        ((lj8) this.Z.getValue()).u(String.valueOf(charSequence));
    }

    @Override // defpackage.oaa
    public final void T() {
        ((lj8) this.Z.getValue()).u(null);
    }

    @Override // one.me.sdk.arch.Widget
    /* renamed from: getInsetsConfig, reason: from getter */
    public final sy6 getB() {
        return this.b;
    }

    @Override // one.me.sdk.arch.Widget
    /* renamed from: getScopeId-IluPPks, reason: from getter */
    public final String getO() {
        return this.X;
    }

    @Override // one.me.sdk.arch.Widget
    public final rnc getScreenDelegate() {
        return this.a;
    }

    @Override // defpackage.lc3
    public final void i(int i, Bundle bundle) {
        if (i != j8a.q || bundle == null) {
            return;
        }
        long j = bundle.getLong("new_owner_id");
        e02 e02Var = (e02) this.Y.getValue();
        boolean zM0 = m0();
        aw2 aw2Var = (aw2) ((bv2) e02Var.o.getValue());
        long j2 = e02Var.b;
        i22 i22Var = (i22) aw2Var.m(j2).a.getValue();
        if (i22Var != null) {
            pk pkVar = (pk) e02Var.c.getValue();
            ((gy9) pkVar).h(e02Var.b, i22Var.b.a, j);
            l05 l05Var = e02Var.w0;
            if (zM0) {
                taf.n(e02Var, ((n3a) ((pae) e02Var.Y.getValue())).b(), null, new d02(e02Var, null), 2);
                taf.o(l05Var, new b02(new hge(l8a.c0), Integer.valueOf(phc.A)));
            } else {
                taf.o(l05Var, new b02(new hge(l8a.j0), Integer.valueOf(phc.A)));
                taf.o(e02Var.Z, new vdb(j2, r6b.c));
            }
        }
    }

    public final long l0() {
        k77 k77Var = y0[0];
        return ((Number) this.c.a(this)).longValue();
    }

    public final boolean m0() {
        k77 k77Var = y0[1];
        return ((Boolean) this.o.a(this)).booleanValue();
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        nea neaVar = new nea(linearLayout.getContext(), 6);
        neaVar.setId(j8a.t);
        neaVar.setTitle(l8a.l0);
        neaVar.setLeftActions(new vda(new l(20, this)));
        neaVar.setRightActions(new aea(null, new iea(this)));
        linearLayout.addView(neaVar);
        az1 az1Var = new az1(linearLayout.getContext());
        az1Var.setId(j8a.s);
        az1Var.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        linearLayout.addView(az1Var);
        return linearLayout;
    }

    @Override // defpackage.rr3
    public final void onDestroyView(View view) {
        bm3.r((nea) this.w0.T0(this, y0[2]));
        super.onDestroyView(view);
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        ax2 ax2Var = (ax2) this.x0.T0(this, y0[3]);
        if (!hhd.f(ax2Var.b(), "change_owner_widget")) {
            vgc vgcVar = new vgc(new MembersListWidget(this.X, new aj8(l0(), ch2.MEMBER, (Integer) null, 12), null), null, null, null, false, -1);
            vgcVar.d("change_owner_widget");
            ax2Var.a.R(vgcVar);
        }
        l05 l05Var = ((lj8) this.Z.getValue()).X;
        ob7 ob7Var = ob7.o;
        ez3.N(new ck5(wx3.e(l05Var, getViewLifecycleOwner().R(), ob7Var), new yz1(null, this), 5), getViewLifecycleScope());
        t97 t97Var = this.Y;
        ez3.N(new ck5(wx3.e(((e02) t97Var.getValue()).Z, getViewLifecycleOwner().R(), ob7Var), new zz1(null, this), 5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(((e02) t97Var.getValue()).w0, getViewLifecycleOwner().R(), ob7Var), new a02(null, this), 5), getViewLifecycleScope());
    }

    @Override // defpackage.oaa
    public final void p() {
        ((lj8) this.Z.getValue()).u(null);
    }

    public ChangeOwnerScreen(long j, boolean z) {
        this(jjd.j(new wia("chat_id", Long.valueOf(j)), new wia("leave_chat", Boolean.valueOf(z))));
    }
}
