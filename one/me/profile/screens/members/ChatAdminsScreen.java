package one.me.profile.screens.members;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import defpackage.aea;
import defpackage.aj8;
import defpackage.ax2;
import defpackage.az1;
import defpackage.bm3;
import defpackage.ch2;
import defpackage.ck5;
import defpackage.cs;
import defpackage.ez3;
import defpackage.gba;
import defpackage.hge;
import defpackage.hhd;
import defpackage.hp0;
import defpackage.hw4;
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
import defpackage.n7c;
import defpackage.nea;
import defpackage.oaa;
import defpackage.ob7;
import defpackage.p22;
import defpackage.pc7;
import defpackage.qcb;
import defpackage.r22;
import defpackage.rnc;
import defpackage.s;
import defpackage.s16;
import defpackage.sy6;
import defpackage.t97;
import defpackage.taf;
import defpackage.us8;
import defpackage.vda;
import defpackage.vgc;
import defpackage.wia;
import defpackage.wn6;
import defpackage.wx3;
import defpackage.y22;
import java.util.List;
import kotlin.Metadata;
import one.me.members.list.MembersListWidget;
import one.me.profile.screens.members.ChatAdminsScreen;
import one.me.sdk.arch.Widget;
import ru.ok.android.externcalls.sdk.api.ApiProtocol;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\n¨\u0006\u000b"}, d2 = {"Lone/me/profile/screens/members/ChatAdminsScreen;", "Lone/me/sdk/arch/Widget;", "Llc3;", "Loaa;", "Landroid/os/Bundle;", "args", "<init>", "(Landroid/os/Bundle;)V", "", ApiProtocol.PARAM_CHAT_ID, "(J)V", "profile_release"}, k = 1, mv = {2, 0, 0})
@SuppressLint({"ValidController"})
/* loaded from: classes2.dex */
public final class ChatAdminsScreen extends Widget implements lc3, oaa {
    public static final /* synthetic */ k77[] A0;
    public final t97 X;
    public final t97 Y;
    public final t97 Z;
    public final jj7 a;
    public final sy6 b;
    public final jr c;
    public final String o;
    public final t97 w0;
    public final n0c x0;
    public gba y0;
    public final n0c z0;

    static {
        khb khbVar = new khb(ChatAdminsScreen.class, ApiProtocol.PARAM_CHAT_ID, "getChatId()J", 0);
        n7c n7cVar = m7c.a;
        A0 = new k77[]{khbVar, wn6.e(n7cVar, ChatAdminsScreen.class, "toolbar", "getToolbar()Lone/me/sdk/uikit/common/toolbar/OneMeToolbar;", 0), wn6.f(ChatAdminsScreen.class, "membersListRouter", "getMembersListRouter()Lone/me/sdk/arch/navigation/ChildSlotRouter;", 0, n7cVar)};
    }

    public ChatAdminsScreen(Bundle bundle) {
        super(bundle, 0, 2, null);
        this.a = new jj7(new p22(0), (s16) null, 6);
        this.b = sy6.d;
        this.c = new jr(Long.class, "id");
        this.o = us8.j(m0(), "profile:chatMembersList:{", "}");
        final int i = 0;
        this.X = createViewModelLazy(y22.class, new s(22, new s16(this) { // from class: q22
            public final /* synthetic */ ChatAdminsScreen b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                ChatAdminsScreen chatAdminsScreen = this.b;
                switch (i) {
                    case 0:
                        k77[] k77VarArr = ChatAdminsScreen.A0;
                        return new y22(chatAdminsScreen.m0());
                    default:
                        k77[] k77VarArr2 = ChatAdminsScreen.A0;
                        f fVar = new f(1, chatAdminsScreen.l0(), y22.class, "getContextMenuActions", "getContextMenuActions(J)Ljava/util/List;", 0, 6);
                        vz0 vz0Var = new vz0(0, chatAdminsScreen.l0(), y22.class, "getButtonActions", "getButtonActions()Lkotlinx/coroutines/flow/Flow;", 0, 5);
                        long jM0 = chatAdminsScreen.m0();
                        i6b i6bVar = i6b.a;
                        return new lj8(fVar, new o22(jM0, i6bVar.c(), i6bVar.e(), i6bVar.getAccessor().d(o2b.class), i6bVar.d(), i6bVar.getAccessor().d(s2b.class), i6bVar.g()), vz0Var);
                }
            }
        }));
        final int i2 = 1;
        this.Y = createViewModelLazy(lj8.class, new s(23, new s16(this) { // from class: q22
            public final /* synthetic */ ChatAdminsScreen b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                ChatAdminsScreen chatAdminsScreen = this.b;
                switch (i2) {
                    case 0:
                        k77[] k77VarArr = ChatAdminsScreen.A0;
                        return new y22(chatAdminsScreen.m0());
                    default:
                        k77[] k77VarArr2 = ChatAdminsScreen.A0;
                        f fVar = new f(1, chatAdminsScreen.l0(), y22.class, "getContextMenuActions", "getContextMenuActions(J)Ljava/util/List;", 0, 6);
                        vz0 vz0Var = new vz0(0, chatAdminsScreen.l0(), y22.class, "getButtonActions", "getButtonActions()Lkotlinx/coroutines/flow/Flow;", 0, 5);
                        long jM0 = chatAdminsScreen.m0();
                        i6b i6bVar = i6b.a;
                        return new lj8(fVar, new o22(jM0, i6bVar.c(), i6bVar.e(), i6bVar.getAccessor().d(o2b.class), i6bVar.d(), i6bVar.getAccessor().d(s2b.class), i6bVar.g()), vz0Var);
                }
            }
        }));
        this.Z = ez3.O(3, new p22(1));
        this.w0 = ez3.O(3, new p22(2));
        this.x0 = viewBinding(j8a.F0);
        l05 l05Var = n0().X;
        pc7 pc7VarR = this.lifecycleOwner.R();
        ob7 ob7Var = ob7.o;
        ez3.N(new ck5(wx3.e(l05Var, pc7VarR, ob7Var), new r22(this, null), 5), getLifecycleScope());
        ez3.N(new ck5(wx3.e(l0().A0, this.lifecycleOwner.R(), ob7Var), new hp0(2, this, ChatAdminsScreen.class, "processEvents", "processEvents(Lone/me/profile/screens/members/ProfileListMembersEvents;)V", 4, 4), 5), getLifecycleScope());
        this.z0 = childSlotRouter(j8a.w0);
    }

    @Override // defpackage.oaa
    public final void I(CharSequence charSequence) {
        n0().u(String.valueOf(charSequence));
    }

    @Override // defpackage.oaa
    public final void T() {
        n0().u(null);
    }

    @Override // one.me.sdk.arch.Widget
    /* renamed from: getInsetsConfig, reason: from getter */
    public final sy6 getA() {
        return this.b;
    }

    @Override // one.me.sdk.arch.Widget
    /* renamed from: getScopeId-IluPPks, reason: from getter */
    public final String getO() {
        return this.o;
    }

    @Override // one.me.sdk.arch.Widget
    /* renamed from: getScreenDelegate */
    public final rnc getJ0() {
        return this.a;
    }

    @Override // defpackage.lc3
    public final void i(int i, Bundle bundle) {
        long[] longArray;
        if (i == j8a.x0) {
            List listF0 = (bundle == null || (longArray = bundle.getLongArray("profile:adminslist:ids_to_delete")) == null) ? null : cs.f0(longArray);
            if (listF0 == null) {
                listF0 = hw4.a;
            }
            n0().s(listF0);
            y22 y22VarL0 = l0();
            y22VarL0.z0.addAll(listF0);
            taf.o(y22VarL0.A0, new qcb(new hge(l8a.b2)));
        }
    }

    public final y22 l0() {
        return (y22) this.X.getValue();
    }

    public final long m0() {
        k77 k77Var = A0[0];
        return ((Number) this.c.a(this)).longValue();
    }

    public final lj8 n0() {
        return (lj8) this.Y.getValue();
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        nea neaVar = new nea(linearLayout.getContext(), 6);
        neaVar.setId(j8a.F0);
        neaVar.setTitle(l8a.s2);
        neaVar.setLeftActions(new vda(new l(21, this)));
        neaVar.setRightActions(new aea(null, new iea(this)));
        linearLayout.addView(neaVar);
        az1 az1Var = new az1(linearLayout.getContext());
        az1Var.setId(j8a.w0);
        az1Var.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        linearLayout.addView(az1Var);
        return linearLayout;
    }

    @Override // defpackage.rr3
    public final void onDestroyView(View view) {
        bm3.r((nea) this.x0.T0(this, A0[1]));
        gba gbaVar = this.y0;
        if (gbaVar != null) {
            gbaVar.a();
        }
        this.y0 = null;
        l0().r();
        super.onDestroyView(view);
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        ax2 ax2Var = (ax2) this.z0.T0(this, A0[2]);
        if (hhd.f(ax2Var.b(), "admins_list_widget")) {
            return;
        }
        vgc vgcVar = new vgc(new MembersListWidget(this.o, new aj8(m0(), ch2.ADMIN, (Integer) null, 12), null), null, null, null, false, -1);
        vgcVar.d("admins_list_widget");
        ax2Var.a.R(vgcVar);
    }

    @Override // defpackage.oaa
    public final void p() {
        n0().u(null);
    }

    public ChatAdminsScreen(long j) {
        this(jjd.j(new wia("id", Long.valueOf(j))));
    }
}
