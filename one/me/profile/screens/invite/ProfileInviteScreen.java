package one.me.profile.screens.invite;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import defpackage.a34;
import defpackage.ck5;
import defpackage.dbb;
import defpackage.e98;
import defpackage.ebb;
import defpackage.ez3;
import defpackage.fe2;
import defpackage.gbb;
import defpackage.hbb;
import defpackage.hge;
import defpackage.hp0;
import defpackage.i6b;
import defpackage.j8a;
import defpackage.jbd;
import defpackage.jc1;
import defpackage.jj7;
import defpackage.jjd;
import defpackage.k6b;
import defpackage.k77;
import defpackage.kc3;
import defpackage.kdb;
import defpackage.khb;
import defpackage.l8a;
import defpackage.lc3;
import defpackage.m7c;
import defpackage.n0c;
import defpackage.n3a;
import defpackage.nbb;
import defpackage.ob7;
import defpackage.p23;
import defpackage.pae;
import defpackage.pc7;
import defpackage.qod;
import defpackage.r6b;
import defpackage.rnc;
import defpackage.s16;
import defpackage.sy6;
import defpackage.t0c;
import defpackage.t97;
import defpackage.taf;
import defpackage.tq3;
import defpackage.ubb;
import defpackage.urd;
import defpackage.wia;
import defpackage.wn6;
import defpackage.wq9;
import defpackage.wx3;
import defpackage.x4a;
import defpackage.xab;
import defpackage.xs7;
import defpackage.y76;
import kotlin.Metadata;
import one.me.sdk.arch.Widget;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005B\u000f\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB\u0011\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\b\u0010\f¨\u0006\r"}, d2 = {"Lone/me/profile/screens/invite/ProfileInviteScreen;", "Lone/me/sdk/arch/Widget;", "Lgbb;", "Llc3;", "Ljbd;", "Ltq3;", "Landroid/os/Bundle;", "args", "<init>", "(Landroid/os/Bundle;)V", "", "id", "(J)V", "profile_release"}, k = 1, mv = {2, 0, 0})
@SuppressLint({"ValidController"})
/* loaded from: classes2.dex */
public final class ProfileInviteScreen extends Widget implements gbb, lc3, jbd, tq3 {
    public static final /* synthetic */ k77[] Y;
    public final n0c X;
    public final jj7 a;
    public final sy6 b;
    public final t97 c;
    public final hbb o;

    static {
        khb khbVar = new khb(ProfileInviteScreen.class, "moreActionsButton", "getMoreActionsButton()Landroid/widget/ImageView;", 0);
        m7c.a.getClass();
        Y = new k77[]{khbVar};
    }

    public ProfileInviteScreen(Bundle bundle) {
        super(bundle, 0, 2, null);
        this.a = new jj7(new k6b(10), (s16) null, 6);
        this.b = sy6.d;
        this.c = createViewModelLazy(ubb.class, new wq9(16, new fe2(bundle, 5)));
        hbb hbbVar = new hbb(((x4a) i6b.a.getAccessor().c(x4a.class)).a(), this);
        this.o = hbbVar;
        this.X = viewBinding(j8a.J);
        t0c t0cVar = l0().E0;
        pc7 pc7VarR = this.lifecycleOwner.R();
        ob7 ob7Var = ob7.o;
        ez3.N(new ck5(wx3.e(t0cVar, pc7VarR, ob7Var), new hp0(2, hbbVar, hbb.class, "submitList", "submitList(Ljava/util/List;)V", 4, 29), 5), getLifecycleScope());
        ez3.N(new ck5(wx3.e(l0().G0, this.lifecycleOwner.R(), ob7Var), new dbb(this, null), 5), getLifecycleScope());
        ez3.N(new ck5(wx3.e(l0().F0, this.lifecycleOwner.R(), ob7Var), new ebb(this, null), 5), getLifecycleScope());
    }

    @Override // one.me.sdk.arch.Widget
    /* renamed from: getInsetsConfig, reason: from getter */
    public final sy6 getC() {
        return this.b;
    }

    @Override // one.me.sdk.arch.Widget
    /* renamed from: getScreenDelegate */
    public final rnc getJ0() {
        return this.a;
    }

    @Override // defpackage.lc3
    public final void i(int i, Bundle bundle) {
        ubb ubbVarL0 = l0();
        ubbVarL0.getClass();
        if (i == j8a.N) {
            kdb kdbVar = kdb.c;
            y76 y76Var = r6b.b;
            kdbVar.getClass();
            taf.o(ubbVarL0.F0, new a34(wn6.k(new StringBuilder(":profile?id="), ubbVarL0.b, "&type=local_chat")));
            ubbVarL0.C0.set(false);
            return;
        }
        if (i == j8a.G) {
            qod qodVarE = xs7.E(ubbVarL0.a, ((n3a) ((pae) ubbVarL0.o.getValue())).b(), null, new nbb(ubbVarL0, null), 2);
            ubbVarL0.z0.o1(ubbVarL0, ubb.H0[0], qodVarE);
        }
    }

    public final ubb l0() {
        return (ubb) this.c.getValue();
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        e98 e98Var = new e98(24, this);
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        linearLayout.setOrientation(1);
        urd.B(new jc1(3, null, 2), linearLayout);
        e98Var.invoke(linearLayout);
        return linearLayout;
    }

    @Override // defpackage.tq3
    public final void y(int i, Bundle bundle) {
        ubb ubbVarL0 = l0();
        ubbVarL0.getClass();
        if (i == j8a.K) {
            taf.o(ubbVarL0.G0, new xab(new hge(l8a.Y0), new hge(l8a.X0), p23.B(new kc3(j8a.G, new hge(l8a.U0), 3, false), new kc3(j8a.y, new hge(l8a.V0), 2, false))));
        }
    }

    public ProfileInviteScreen(long j) {
        this(jjd.j(new wia("id", Long.valueOf(j))));
    }
}
