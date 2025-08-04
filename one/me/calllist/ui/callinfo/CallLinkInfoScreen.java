package one.me.calllist.ui.callinfo;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import defpackage.a01;
import defpackage.ab1;
import defpackage.am7;
import defpackage.c61;
import defpackage.c9;
import defpackage.cb1;
import defpackage.ck5;
import defpackage.cpf;
import defpackage.db1;
import defpackage.ez3;
import defpackage.fb1;
import defpackage.fm;
import defpackage.gb1;
import defpackage.i1a;
import defpackage.iq1;
import defpackage.jb1;
import defpackage.jj7;
import defpackage.jjd;
import defpackage.k77;
import defpackage.khb;
import defpackage.l05;
import defpackage.lc3;
import defpackage.m7c;
import defpackage.mqc;
import defpackage.n0c;
import defpackage.n7c;
import defpackage.ob7;
import defpackage.p85;
import defpackage.r7e;
import defpackage.rnc;
import defpackage.s;
import defpackage.s16;
import defpackage.sy6;
import defpackage.t97;
import defpackage.we1;
import defpackage.wia;
import defpackage.wn6;
import defpackage.wx3;
import defpackage.x2;
import defpackage.x4a;
import defpackage.x54;
import kotlin.Metadata;
import one.me.sdk.arch.Widget;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0013\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006B/\b\u0016\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0005\u0010\u000e¨\u0006\u000f"}, d2 = {"Lone/me/calllist/ui/callinfo/CallLinkInfoScreen;", "Lone/me/sdk/arch/Widget;", "Llc3;", "Landroid/os/Bundle;", "args", "<init>", "(Landroid/os/Bundle;)V", "", "id", "", "link", "title", "", "isLinkCall", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Z)V", "call-list_release"}, k = 1, mv = {2, 0, 0})
/* loaded from: classes.dex */
public final class CallLinkInfoScreen extends Widget implements lc3 {
    public static final /* synthetic */ k77[] F0;
    public final n0c A0;
    public final n0c B0;
    public final n0c C0;
    public final cpf D0;
    public final jj7 E0;
    public final t97 X;
    public final t97 Y;
    public final n0c Z;
    public final t97 a;
    public final t97 b;
    public final t97 c;
    public final r7e o;
    public final n0c w0;
    public final n0c x0;
    public final n0c y0;
    public final n0c z0;

    static {
        khb khbVar = new khb(CallLinkInfoScreen.class, "collapsibleContainerLinearLayout", "getCollapsibleContainerLinearLayout()Landroid/widget/LinearLayout;", 0);
        n7c n7cVar = m7c.a;
        F0 = new k77[]{khbVar, wn6.e(n7cVar, CallLinkInfoScreen.class, "appBarLayout", "getAppBarLayout()Lcom/google/android/material/appbar/AppBarLayout;", 0), wn6.f(CallLinkInfoScreen.class, "oneMeToolbar", "getOneMeToolbar()Lone/me/sdk/uikit/common/toolbar/OneMeToolbar;", 0, n7cVar), wn6.f(CallLinkInfoScreen.class, "titleTextView", "getTitleTextView()Landroid/widget/TextView;", 0, n7cVar), wn6.f(CallLinkInfoScreen.class, "descriptionTextView", "getDescriptionTextView()Landroid/widget/TextView;", 0, n7cVar), wn6.f(CallLinkInfoScreen.class, "linkTextView", "getLinkTextView()Landroid/widget/TextView;", 0, n7cVar), wn6.f(CallLinkInfoScreen.class, "button", "getButton()Lone/me/sdk/uikit/common/button/OneMeButton;", 0, n7cVar), wn6.f(CallLinkInfoScreen.class, "icon", "getIcon()Lone/me/sdk/uikit/common/avatar/OneMeAvatarView;", 0, n7cVar)};
    }

    public CallLinkInfoScreen() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // one.me.sdk.arch.Widget
    /* renamed from: getInsetsConfig */
    public final sy6 getA() {
        sy6 sy6Var = sy6.c;
        return sy6.d;
    }

    @Override // one.me.sdk.arch.Widget
    public final rnc getScreenDelegate() {
        return this.E0;
    }

    @Override // defpackage.lc3
    public final void i(int i, Bundle bundle) {
        ((we1) this.Y.getValue()).g(i);
    }

    public final iq1 l0() {
        return (iq1) this.b.getValue();
    }

    public final jb1 m0() {
        return (jb1) this.c.getValue();
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ab1 ab1Var = new ab1(this, 0);
        CoordinatorLayout coordinatorLayout = new CoordinatorLayout(getContext(), null);
        coordinatorLayout.setId(i1a.p);
        coordinatorLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        ab1Var.invoke(coordinatorLayout);
        return coordinatorLayout;
    }

    @Override // defpackage.rr3
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        ((we1) this.Y.getValue()).b(i, strArr, iArr);
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        p85 p85Var = new p85();
        k77[] k77VarArr = F0;
        k77 k77Var = k77VarArr[1];
        n0c n0cVar = this.w0;
        ((fm) n0cVar.T0(this, k77Var)).a(am7.F(new db1(p85Var, this, 0), (fm) n0cVar.T0(this, k77VarArr[1]), getViewLifecycleOwner()));
        l05 l05Var = m0().x0;
        ob7 ob7Var = ob7.o;
        ez3.N(new ck5(wx3.e(l05Var, getViewLifecycleOwner().R(), ob7Var), new fb1(null, this), 5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(m0().w0, getViewLifecycleOwner().R(), ob7Var), new gb1(null, this), 5), getViewLifecycleScope());
    }

    public CallLinkInfoScreen(Long l, String str, String str2, boolean z) {
        this(jjd.j(new wia("link_param", str), new wia("title_param", str2), new wia("id_param", l), new wia("is_link_call", Boolean.valueOf(z))));
    }

    public CallLinkInfoScreen(Bundle bundle) {
        super(bundle, 0, 2, null);
        this.a = mqc.l;
        c61 c61Var = c61.a;
        this.b = c61Var.getAccessor().d(iq1.class);
        this.c = createViewModelLazy(jb1.class, new s(14, new x2(bundle, this, 10)));
        this.o = new r7e(new cb1(this, 1));
        this.X = ez3.O(3, new cb1(this, 2));
        this.Y = ez3.O(3, new cb1(this, 3));
        this.Z = viewBinding(i1a.o);
        this.w0 = viewBinding(i1a.m);
        this.x0 = viewBinding(i1a.t);
        this.y0 = viewBinding(i1a.u);
        this.z0 = viewBinding(i1a.q);
        this.A0 = viewBinding(i1a.s);
        this.B0 = viewBinding(i1a.n);
        this.C0 = viewBinding(i1a.r);
        this.D0 = new cpf(new c9(3, this), ((x4a) c61Var.getAccessor().c(x4a.class)).a(), 3);
        this.E0 = new jj7(new a01(15), (s16) null, 6);
    }

    public /* synthetic */ CallLinkInfoScreen(Bundle bundle, int i, x54 x54Var) {
        this((i & 1) != 0 ? null : bundle);
    }
}
