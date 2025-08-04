package one.me.calls.ui.bottomsheet.previewjoinlink;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import defpackage.a01;
import defpackage.a06;
import defpackage.a24;
import defpackage.bf3;
import defpackage.ck5;
import defpackage.dgc;
import defpackage.dh4;
import defpackage.ez3;
import defpackage.fna;
import defpackage.ga1;
import defpackage.ha1;
import defpackage.hge;
import defpackage.hr1;
import defpackage.hw9;
import defpackage.hy7;
import defpackage.jca;
import defpackage.jj7;
import defpackage.jjd;
import defpackage.jrf;
import defpackage.k77;
import defpackage.ka1;
import defpackage.khb;
import defpackage.l05;
import defpackage.la1;
import defpackage.lc3;
import defpackage.le1;
import defpackage.m7c;
import defpackage.ma1;
import defpackage.n0c;
import defpackage.n7c;
import defpackage.nl0;
import defpackage.o1a;
import defpackage.ob7;
import defpackage.qda;
import defpackage.qm1;
import defpackage.qna;
import defpackage.r1a;
import defpackage.re3;
import defpackage.rna;
import defpackage.rnc;
import defpackage.s;
import defpackage.s16;
import defpackage.sm1;
import defpackage.sy6;
import defpackage.t97;
import defpackage.we1;
import defpackage.wia;
import defpackage.wn6;
import defpackage.wx3;
import defpackage.x2;
import defpackage.yfc;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import one.me.sdk.arch.Widget;
import one.me.sdk.uikit.common.button.OneMeButton;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\t¨\u0006\n"}, d2 = {"Lone/me/calls/ui/bottomsheet/previewjoinlink/CallJoinLinkPreviewWidget;", "Lone/me/sdk/arch/Widget;", "Llc3;", "Landroid/os/Bundle;", "args", "<init>", "(Landroid/os/Bundle;)V", "", "link", "(Ljava/lang/String;)V", "calls-ui_release"}, k = 1, mv = {2, 0, 0})
/* loaded from: classes.dex */
public final class CallJoinLinkPreviewWidget extends Widget implements lc3 {
    public static final /* synthetic */ k77[] F0;
    public final t97 A0;
    public final t97 B0;
    public final t97 C0;
    public final t97 D0;
    public final jj7 E0;
    public final nl0 X;
    public final nl0 Y;
    public final nl0 Z;
    public final jrf a;
    public final fna b;
    public final t97 c;
    public final t97 o;
    public final nl0 w0;
    public final nl0 x0;
    public final nl0 y0;
    public final n0c z0;

    static {
        khb khbVar = new khb(CallJoinLinkPreviewWidget.class, "titleView", "getTitleView()Landroid/widget/TextView;", 0);
        n7c n7cVar = m7c.a;
        F0 = new k77[]{khbVar, wn6.e(n7cVar, CallJoinLinkPreviewWidget.class, "closeView", "getCloseView()Lone/me/calls/ui/view/RoundButtonView;", 0), wn6.f(CallJoinLinkPreviewWidget.class, "oneMeStackAvatarView", "getOneMeStackAvatarView()Lone/me/sdk/uikit/common/avatar/OneMeStackAvatarView;", 0, n7cVar), wn6.f(CallJoinLinkPreviewWidget.class, "microphoneSwitch", "getMicrophoneSwitch()Lone/me/calls/ui/view/RoundButtonView;", 0, n7cVar), wn6.f(CallJoinLinkPreviewWidget.class, "videoSwitch", "getVideoSwitch()Lone/me/calls/ui/view/RoundButtonView;", 0, n7cVar), wn6.f(CallJoinLinkPreviewWidget.class, "button", "getButton()Lone/me/sdk/uikit/common/button/OneMeButton;", 0, n7cVar), wn6.f(CallJoinLinkPreviewWidget.class, "previewView", "getPreviewView()Lone/me/calls/ui/view/CallUserView;", 0, n7cVar)};
    }

    public CallJoinLinkPreviewWidget(String str) {
        this(jjd.j(new wia("call_join_link", str)));
    }

    public static void r0(dgc dgcVar, Drawable drawable, Drawable drawable2, hy7 hy7Var, hge hgeVar, hge hgeVar2) {
        dgcVar.setVisibility(hy7Var != hy7.o ? 0 : 8);
        int iOrdinal = hy7Var.ordinal();
        yfc yfcVar = yfc.o;
        if (iOrdinal == 0) {
            dgcVar.A(drawable2, -15987442);
            dgcVar.setMode(yfcVar);
            dgcVar.setAccessibility(hgeVar2);
        } else {
            if (iOrdinal == 1) {
                dgcVar.A(drawable, -1);
                dgcVar.setMode(yfc.X);
                dgcVar.setAccessibility(hgeVar);
                return;
            }
            if (iOrdinal != 2) {
                if (iOrdinal == 3) {
                    return;
                }
                if (iOrdinal != 4) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            dgcVar.A(drawable2, -3259817);
            dgcVar.setMode(yfcVar);
            dgcVar.setAccessibility(hgeVar2);
        }
    }

    @Override // one.me.sdk.arch.Widget
    /* renamed from: getInsetsConfig */
    public final sy6 getO() {
        sy6 sy6Var = sy6.c;
        return sy6.d;
    }

    @Override // one.me.sdk.arch.Widget
    public final rnc getScreenDelegate() {
        return this.E0;
    }

    @Override // defpackage.lc3
    public final void i(int i, Bundle bundle) {
        ((we1) this.c.getValue()).g(i);
    }

    public final dgc l0() {
        k77 k77Var = F0[3];
        return (dgc) this.w0.getValue();
    }

    public final jca m0() {
        k77 k77Var = F0[2];
        return (jca) this.Z.getValue();
    }

    public final TextView n0() {
        k77 k77Var = F0[0];
        return (TextView) this.X.getValue();
    }

    public final dgc o0() {
        k77 k77Var = F0[4];
        return (dgc) this.x0.getValue();
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ConstraintLayout constraintLayout = new ConstraintLayout(layoutInflater.getContext());
        constraintLayout.setLayoutParams(new re3(-1, -1));
        qda qdaVar = qda.a;
        constraintLayout.setBackgroundColor(-15263716);
        FrameLayout frameLayout = new FrameLayout(constraintLayout.getContext());
        frameLayout.setId(o1a.d0);
        sm1 sm1Var = new sm1(frameLayout.getContext(), null);
        sm1Var.setId(o1a.c0);
        sm1Var.setMode(qm1.o);
        sm1Var.K(null, sm1Var.getContext().getString(r1a.g0));
        ka1 ka1Var = new ka1(this);
        sm1Var.l1 = le1.c;
        sm1Var.f1 = ka1Var;
        sm1Var.setCustomTheme(qdaVar);
        frameLayout.addView(sm1Var, -1, -1);
        constraintLayout.addView(frameLayout, -1, 0);
        constraintLayout.addView(n0(), -2, -2);
        k77[] k77VarArr = F0;
        k77 k77Var = k77VarArr[1];
        nl0 nl0Var = this.Y;
        constraintLayout.addView((dgc) nl0Var.getValue());
        constraintLayout.addView(m0());
        constraintLayout.addView(l0(), -2, -2);
        constraintLayout.addView(o0(), -2, -2);
        k77 k77Var2 = k77VarArr[5];
        nl0 nl0Var2 = this.y0;
        constraintLayout.addView((OneMeButton) nl0Var2.getValue(), -1, -2);
        bf3 bf3VarP = a06.p(constraintLayout);
        int id = n0().getId();
        bf3VarP.d(id, 6, 0, 6);
        float f = 60;
        hr1.q(f, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 6, id, 4));
        bf3VarP.d(id, 3, 0, 3);
        float f2 = 16;
        hr1.q(f2, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 3, id, 4));
        bf3VarP.d(id, 7, 0, 7);
        new hw9(bf3VarP, 7, id, 4).e(a24.X(f * dh4.c().getDisplayMetrics().density));
        bf3VarP.g(id).d.l0 = true;
        k77 k77Var3 = k77VarArr[1];
        int id2 = ((dgc) nl0Var.getValue()).getId();
        bf3VarP.d(id2, 3, n0().getId(), 3);
        bf3VarP.d(id2, 4, n0().getId(), 4);
        bf3VarP.d(id2, 7, 0, 7);
        new hw9(bf3VarP, 7, id2, 4).e(a24.X(dh4.c().getDisplayMetrics().density * f2));
        int id3 = m0().getId();
        bf3VarP.d(id3, 3, n0().getId(), 4);
        float f3 = 24;
        hr1.q(f3, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 3, id3, 4));
        bf3VarP.d(id3, 7, 0, 7);
        hr1.q(f2, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 7, id3, 4));
        bf3VarP.d(id3, 6, 0, 6);
        new hw9(bf3VarP, 6, id3, 4).e(a24.X(dh4.c().getDisplayMetrics().density * f2));
        bf3VarP.d(id3, 4, frameLayout.getId(), 3);
        int id4 = frameLayout.getId();
        bf3VarP.d(id4, 3, m0().getId(), 4);
        hr1.q(f3, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 3, id4, 4));
        bf3VarP.d(id4, 7, 0, 7);
        hr1.q(f2, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 7, id4, 4));
        bf3VarP.d(id4, 6, 0, 6);
        hr1.q(f2, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 6, id4, 4));
        k77 k77Var4 = k77VarArr[5];
        bf3VarP.d(id4, 4, ((OneMeButton) nl0Var2.getValue()).getId(), 3);
        new hw9(bf3VarP, 4, id4, 4).e(a24.X(dh4.c().getDisplayMetrics().density * f2));
        int id5 = l0().getId();
        bf3VarP.d(id5, 4, frameLayout.getId(), 4);
        new hw9(bf3VarP, 4, id5, 4).e(a24.X(f3 * dh4.c().getDisplayMetrics().density));
        bf3VarP.d(id5, 7, o0().getId(), 6);
        bf3VarP.d(id5, 6, 0, 6);
        bf3VarP.g(id5).d.V = 2;
        int id6 = o0().getId();
        bf3VarP.d(id6, 4, l0().getId(), 4);
        bf3VarP.d(id6, 3, l0().getId(), 3);
        bf3VarP.d(id6, 7, 0, 7);
        bf3VarP.d(id6, 6, l0().getId(), 7);
        hr1.q(f2, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 6, id6, 4));
        k77 k77Var5 = k77VarArr[5];
        int id7 = ((OneMeButton) nl0Var2.getValue()).getId();
        bf3VarP.d(id7, 7, frameLayout.getId(), 7);
        new hw9(bf3VarP, 7, id7, 4).e(a24.X(dh4.c().getDisplayMetrics().density * f2));
        bf3VarP.d(id7, 6, frameLayout.getId(), 6);
        hr1.q(f2, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 6, id7, 4));
        bf3VarP.d(id7, 4, 0, 4);
        new hw9(bf3VarP, 4, id7, 4).e(a24.X(f2 * dh4.c().getDisplayMetrics().density));
        bf3VarP.a(constraintLayout);
        return constraintLayout;
    }

    @Override // defpackage.rr3
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        fna fnaVar = this.b;
        if (i == 159 && fnaVar.a().b(qna.l)) {
            p0().s(true);
        } else if (i == 160 && fnaVar.a().b(qna.h)) {
            p0().r(true);
        } else {
            ((we1) this.c.getValue()).b(i, strArr, iArr);
        }
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        l05 l05Var = p0().E0;
        ob7 ob7Var = ob7.o;
        ez3.N(new ck5(wx3.e(l05Var, getViewLifecycleOwner().R(), ob7Var), new la1(null, this), 5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(p0().B0, getViewLifecycleOwner().R(), ob7Var), new ma1(null, this), 5), getViewLifecycleScope());
    }

    public final ga1 p0() {
        return (ga1) this.o.getValue();
    }

    public final void q0() {
        getRouter().B(this);
    }

    public CallJoinLinkPreviewWidget(Bundle bundle) {
        super(bundle, 0, 2, null);
        this.a = new jrf(this, 1);
        this.b = new fna(rna.a.b());
        this.c = ez3.O(3, new ha1(this, 0));
        this.o = createViewModelLazy(ga1.class, new s(13, new x2(bundle, this, 9)));
        this.X = binding(new ha1(this, 7));
        this.Y = binding(new ha1(this, 8));
        this.Z = binding(new ha1(this, 9));
        this.w0 = binding(new ha1(this, 10));
        this.x0 = binding(new ha1(this, 11));
        this.y0 = binding(new ha1(this, 1));
        this.z0 = viewBinding(o1a.c0);
        this.A0 = ez3.O(3, new ha1(this, 2));
        this.B0 = ez3.O(3, new ha1(this, 3));
        this.C0 = ez3.O(3, new ha1(this, 5));
        this.D0 = ez3.O(3, new ha1(this, 6));
        this.E0 = new jj7(new a01(14), (s16) null, 6);
    }
}
