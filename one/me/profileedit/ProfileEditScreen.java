package one.me.profileedit;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import defpackage.a9b;
import defpackage.aab;
import defpackage.ac0;
import defpackage.am7;
import defpackage.bm3;
import defpackage.bs4;
import defpackage.c9b;
import defpackage.cab;
import defpackage.ck5;
import defpackage.cpf;
import defpackage.d8b;
import defpackage.d9b;
import defpackage.dab;
import defpackage.db1;
import defpackage.es4;
import defpackage.ez3;
import defpackage.f8a;
import defpackage.fm;
import defpackage.hab;
import defpackage.hge;
import defpackage.i8a;
import defpackage.ik5;
import defpackage.jj7;
import defpackage.jjd;
import defpackage.k77;
import defpackage.kc3;
import defpackage.khb;
import defpackage.l05;
import defpackage.l9b;
import defpackage.lc3;
import defpackage.m7c;
import defpackage.n0c;
import defpackage.n3a;
import defpackage.n7c;
import defpackage.n9b;
import defpackage.nea;
import defpackage.nl0;
import defpackage.nya;
import defpackage.o9b;
import defpackage.ob7;
import defpackage.p23;
import defpackage.p85;
import defpackage.p9b;
import defpackage.q9b;
import defpackage.qna;
import defpackage.r9b;
import defpackage.rf0;
import defpackage.rnc;
import defpackage.s16;
import defpackage.s8b;
import defpackage.sy6;
import defpackage.t97;
import defpackage.taf;
import defpackage.u9b;
import defpackage.udd;
import defpackage.urd;
import defpackage.v03;
import defpackage.wia;
import defpackage.wn6;
import defpackage.wq9;
import defpackage.wx3;
import defpackage.x4a;
import defpackage.xg9;
import defpackage.xs7;
import defpackage.z7b;
import kotlin.Metadata;
import one.me.profileedit.ProfileEditScreen;
import one.me.sdk.arch.Widget;
import one.me.sdk.uikit.common.button.OneMeButton;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bB\u0019\b\u0016\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0007\u0010\r¨\u0006\u000e"}, d2 = {"Lone/me/profileedit/ProfileEditScreen;", "Lone/me/sdk/arch/Widget;", "Lu9b;", "Llc3;", "Lac0;", "Landroid/os/Bundle;", "args", "<init>", "(Landroid/os/Bundle;)V", "", "id", "Ld8b;", "type", "(JLd8b;)V", "profile-edit_release"}, k = 1, mv = {2, 0, 0})
@SuppressLint({"ValidController"})
/* loaded from: classes2.dex */
public final class ProfileEditScreen extends Widget implements u9b, lc3, ac0 {
    public static final /* synthetic */ k77[] C0;
    public final t97 A0;
    public final nl0 B0;
    public final cpf X;
    public final n0c Y;
    public final n0c Z;
    public final long a;
    public final jj7 b;
    public final sy6 c;
    public final t97 o;
    public final n0c w0;
    public final n0c x0;
    public final n0c y0;
    public final t97 z0;

    static {
        khb khbVar = new khb(ProfileEditScreen.class, "appBarLayout", "getAppBarLayout()Lcom/google/android/material/appbar/AppBarLayout;", 0);
        n7c n7cVar = m7c.a;
        C0 = new k77[]{khbVar, wn6.e(n7cVar, ProfileEditScreen.class, "recyclerView", "getRecyclerView()Landroidx/recyclerview/widget/RecyclerView;", 0), wn6.f(ProfileEditScreen.class, "oneMeToolbar", "getOneMeToolbar()Lone/me/sdk/uikit/common/toolbar/OneMeToolbar;", 0, n7cVar), wn6.f(ProfileEditScreen.class, "collapsibleContainerLinearLayout", "getCollapsibleContainerLinearLayout()Landroid/widget/LinearLayout;", 0, n7cVar), wn6.f(ProfileEditScreen.class, "avatar", "getAvatar()Lone/me/sdk/uikit/common/avatar/OneMeAvatarView;", 0, n7cVar)};
    }

    public ProfileEditScreen(Bundle bundle) {
        super(bundle, 0, 2, null);
        this.a = bundle.getLong("profile:id");
        final int i = 0;
        this.b = new jj7(new s16(this) { // from class: k9b
            public final /* synthetic */ ProfileEditScreen b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                ProfileEditScreen profileEditScreen = this.b;
                switch (i) {
                    case 0:
                        k77[] k77VarArr = ProfileEditScreen.C0;
                        return profileEditScreen.a == ((lqc) ((f03) z7b.a.getAccessor().d(f03.class).getValue())).s() ? mnc.SETTINGS_PROFILE_EDITING : mnc.CHAT_INFO_EDITING;
                    default:
                        k77[] k77VarArr2 = ProfileEditScreen.C0;
                        OneMeButton oneMeButton = new OneMeButton(profileEditScreen.getContext(), null);
                        oneMeButton.setId(f8a.d0);
                        oneMeButton.setSize(v0a.c);
                        oneMeButton.setMode(u0a.a);
                        oneMeButton.setAppearance(s0a.o);
                        nt3 nt3Var = new nt3(-1, -2);
                        nt3Var.c = 80;
                        float f = 16;
                        nt3Var.setMargins(a24.X(dh4.c().getDisplayMetrics().density * f), 0, a24.X(f * dh4.c().getDisplayMetrics().density), a24.X(12 * dh4.c().getDisplayMetrics().density));
                        oneMeButton.setLayoutParams(nt3Var);
                        oneMeButton.setText(i8a.V);
                        a24.Z(oneMeButton, 300L, new m9b(profileEditScreen, 1));
                        return oneMeButton;
                }
            }
        }, (s16) null, 6);
        this.c = sy6.d;
        this.o = createViewModelLazy(hab.class, new wq9(15, new nya(this, 4, bundle)));
        z7b z7bVar = z7b.a;
        this.X = new cpf(((x4a) z7bVar.getAccessor().c(x4a.class)).a(), this, 11);
        this.Y = viewBinding(f8a.U);
        this.Z = viewBinding(f8a.r0);
        this.w0 = viewBinding(f8a.q0);
        this.x0 = viewBinding(f8a.b0);
        this.y0 = viewBinding(f8a.V);
        this.z0 = z7bVar.getAccessor().d(qna.class);
        this.A0 = z7bVar.getAccessor().d(xg9.class);
        ez3.N(new ck5(new ik5(m0().x0, 2), new n9b(this, null), 5), getLifecycleScope());
        ez3.N(wx3.e(new ck5(new ik5(m0().A0, 2), new o9b(this, null), 5), this.lifecycleOwner.R(), ob7.X), getLifecycleScope());
        ez3.N(new ck5(m0().B0, new p9b(this, null), 5), getLifecycleScope());
        final int i2 = 1;
        this.B0 = binding(new s16(this) { // from class: k9b
            public final /* synthetic */ ProfileEditScreen b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                ProfileEditScreen profileEditScreen = this.b;
                switch (i2) {
                    case 0:
                        k77[] k77VarArr = ProfileEditScreen.C0;
                        return profileEditScreen.a == ((lqc) ((f03) z7b.a.getAccessor().d(f03.class).getValue())).s() ? mnc.SETTINGS_PROFILE_EDITING : mnc.CHAT_INFO_EDITING;
                    default:
                        k77[] k77VarArr2 = ProfileEditScreen.C0;
                        OneMeButton oneMeButton = new OneMeButton(profileEditScreen.getContext(), null);
                        oneMeButton.setId(f8a.d0);
                        oneMeButton.setSize(v0a.c);
                        oneMeButton.setMode(u0a.a);
                        oneMeButton.setAppearance(s0a.o);
                        nt3 nt3Var = new nt3(-1, -2);
                        nt3Var.c = 80;
                        float f = 16;
                        nt3Var.setMargins(a24.X(dh4.c().getDisplayMetrics().density * f), 0, a24.X(f * dh4.c().getDisplayMetrics().density), a24.X(12 * dh4.c().getDisplayMetrics().density));
                        oneMeButton.setLayoutParams(nt3Var);
                        oneMeButton.setText(i8a.V);
                        a24.Z(oneMeButton, 300L, new m9b(profileEditScreen, 1));
                        return oneMeButton;
                }
            }
        });
    }

    @Override // defpackage.ac0
    public final void a(String str, RectF rectF, Rect rect) {
        hab habVarM0 = m0();
        xs7.E(habVarM0.a, ((n3a) habVarM0.q()).b(), null, new cab(habVarM0, str, rectF, null), 2);
    }

    @Override // one.me.sdk.arch.Widget
    /* renamed from: getInsetsConfig, reason: from getter */
    public final sy6 getA() {
        return this.c;
    }

    @Override // one.me.sdk.arch.Widget
    public final rnc getScreenDelegate() {
        return this.b;
    }

    @Override // defpackage.rr3
    public final boolean handleBack() {
        bm3.p(this);
        hab habVarM0 = m0();
        bs4 bs4Var = habVarM0.b;
        es4 es4Var = (es4) bs4Var.i.getValue();
        Boolean bool = null;
        if (es4Var != null && es4Var.a((es4) bs4Var.j.getValue())) {
            taf.o(habVarM0.A0, new d9b(new hge(i8a.U), null, p23.B(new kc3(f8a.d0, new hge(i8a.V), 3, false), new kc3(f8a.c0, new hge(i8a.T), 2, false))));
            bool = Boolean.TRUE;
        }
        return bool != null ? bool.booleanValue() : super.handleBack();
    }

    @Override // defpackage.lc3
    public final void i(int i, Bundle bundle) {
        hab habVarM0 = m0();
        habVarM0.getClass();
        int i2 = f8a.d0;
        l05 l05Var = habVarM0.A0;
        if (i == i2) {
            taf.o(l05Var, a9b.b);
            return;
        }
        if (i == f8a.c0) {
            taf.o(l05Var, v03.b);
            return;
        }
        if (i == f8a.a0) {
            taf.o(l05Var, c9b.b);
            return;
        }
        int i3 = f8a.Y;
        bs4 bs4Var = habVarM0.b;
        if (i == i3) {
            s8b s8bVar = s8b.c;
            long jE = bs4Var.e();
            s8bVar.getClass();
            rf0.j(":neuro-avatars?id=" + jE, l05Var);
            return;
        }
        if (i == f8a.Z) {
            habVarM0.r();
            return;
        }
        if (i == f8a.X) {
            bs4Var.j();
        } else {
            if (i == f8a.e || i == f8a.g0 || i == f8a.W) {
                return;
            }
            bs4Var.g(i);
        }
    }

    public final nea l0() {
        return (nea) this.w0.T0(this, C0[2]);
    }

    public final hab m0() {
        return (hab) this.o.getValue();
    }

    @Override // defpackage.rr3
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 333) {
            if (i2 == -1) {
                hab habVarM0 = m0();
                xs7.E(habVarM0.a, ((n3a) habVarM0.q()).b(), null, new aab(habVarM0, intent != null ? intent.getData() : null, null), 2);
                return;
            }
            return;
        }
        if (i == 666 && i2 == -1) {
            if (intent == null) {
                udd.s(ProfileEditScreen.class.getName(), "data from ActAvatarCrop is null", null);
                m0().t();
            } else {
                hab habVarM02 = m0();
                xs7.E(habVarM02.a, ((n3a) habVarM02.q()).b(), null, new dab(intent, habVarM02, null), 2);
            }
        }
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        l9b l9bVar = new l9b(this, 1);
        CoordinatorLayout coordinatorLayout = new CoordinatorLayout(getContext(), null);
        coordinatorLayout.setId(f8a.a);
        coordinatorLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        urd.B(new q9b(3, null, 0), coordinatorLayout);
        l9bVar.invoke(coordinatorLayout);
        return coordinatorLayout;
    }

    @Override // defpackage.rr3
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        if (i == 158 && ((qna) this.z0.getValue()).b(strArr)) {
            m0().r();
        }
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        p85 p85Var = new p85();
        k77[] k77VarArr = C0;
        k77 k77Var = k77VarArr[0];
        n0c n0cVar = this.Y;
        ((fm) n0cVar.T0(this, k77Var)).a(am7.F(new db1(p85Var, this, 2), (fm) n0cVar.T0(this, k77VarArr[0]), getViewLifecycleOwner()));
        ez3.N(new ck5(new ik5(m0().z0, 2), new r9b(this, view, null), 5), getViewLifecycleScope());
    }

    public ProfileEditScreen(long j, d8b d8bVar) {
        this(jjd.j(new wia("profile:id", Long.valueOf(j)), new wia("profile:type", d8bVar)));
    }
}
