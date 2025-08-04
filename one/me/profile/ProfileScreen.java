package one.me.profile;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import defpackage.ac0;
import defpackage.am7;
import defpackage.bfb;
import defpackage.bm3;
import defpackage.c3;
import defpackage.cfb;
import defpackage.ck5;
import defpackage.db1;
import defpackage.e44;
import defpackage.eaf;
import defpackage.eu5;
import defpackage.ez3;
import defpackage.fe2;
import defpackage.feb;
import defpackage.fgb;
import defpackage.fm;
import defpackage.geb;
import defpackage.h0e;
import defpackage.hba;
import defpackage.heb;
import defpackage.hge;
import defpackage.hhd;
import defpackage.hr1;
import defpackage.i6b;
import defpackage.ieb;
import defpackage.ik5;
import defpackage.iq1;
import defpackage.j8a;
import defpackage.jeb;
import defpackage.jj7;
import defpackage.jjd;
import defpackage.k6b;
import defpackage.k77;
import defpackage.keb;
import defpackage.khb;
import defpackage.l8a;
import defpackage.lc3;
import defpackage.leb;
import defpackage.m7c;
import defpackage.mp0;
import defpackage.n0c;
import defpackage.n3a;
import defpackage.n7c;
import defpackage.nea;
import defpackage.o23;
import defpackage.ob7;
import defpackage.p85;
import defpackage.pfb;
import defpackage.phc;
import defpackage.q40;
import defpackage.qfb;
import defpackage.qna;
import defpackage.r6b;
import defpackage.r9f;
import defpackage.reb;
import defpackage.rnc;
import defpackage.rp0;
import defpackage.s16;
import defpackage.sf7;
import defpackage.sy6;
import defpackage.t97;
import defpackage.t9f;
import defpackage.taf;
import defpackage.tge;
import defpackage.tq3;
import defpackage.u09;
import defpackage.urd;
import defpackage.v11;
import defpackage.vba;
import defpackage.vhc;
import defpackage.vp7;
import defpackage.we1;
import defpackage.wfb;
import defpackage.whc;
import defpackage.wia;
import defpackage.wn6;
import defpackage.wq9;
import defpackage.wx3;
import defpackage.xfb;
import defpackage.xg9;
import defpackage.xs7;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import one.me.sdk.arch.Widget;
import one.me.sdk.lists.widgets.EndlessRecyclerView2;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005B\u000f\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB!\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\b\u0010\u0010¨\u0006\u0011"}, d2 = {"Lone/me/profile/ProfileScreen;", "Lone/me/sdk/arch/Widget;", "Lreb;", "Ltq3;", "Llc3;", "Lac0;", "Landroid/os/Bundle;", "args", "<init>", "(Landroid/os/Bundle;)V", "", "id", "Lr6b;", "type", "", "isOpenedFromDialog", "(JLr6b;Z)V", "profile_release"}, k = 1, mv = {2, 0, 0})
@SuppressLint({"ValidController"})
/* loaded from: classes2.dex */
public final class ProfileScreen extends Widget implements reb, tq3, lc3, ac0 {
    public static final /* synthetic */ k77[] H0;
    public final n0c A0;
    public final n0c B0;
    public final n0c C0;
    public final n0c D0;
    public final t97 E0;
    public final t97 F0;
    public final t97 G0;
    public final n0c X;
    public final n0c Y;
    public final n0c Z;
    public final jj7 a;
    public final sy6 b;
    public final t97 c;
    public final t97 o;
    public final n0c w0;
    public final n0c x0;
    public final n0c y0;
    public final n0c z0;

    static {
        khb khbVar = new khb(ProfileScreen.class, "appBarLayout", "getAppBarLayout()Lcom/google/android/material/appbar/AppBarLayout;", 0);
        n7c n7cVar = m7c.a;
        H0 = new k77[]{khbVar, wn6.e(n7cVar, ProfileScreen.class, "recyclerView", "getRecyclerView()Lone/me/sdk/lists/widgets/EndlessRecyclerView2;", 0), wn6.f(ProfileScreen.class, "oneMeToolbar", "getOneMeToolbar()Lone/me/sdk/uikit/common/toolbar/OneMeToolbar;", 0, n7cVar), wn6.f(ProfileScreen.class, "collapsibleContainerLinearLayout", "getCollapsibleContainerLinearLayout()Landroid/widget/LinearLayout;", 0, n7cVar), wn6.f(ProfileScreen.class, "avatar", "getAvatar()Lone/me/sdk/uikit/common/avatar/OneMeAvatarView;", 0, n7cVar), wn6.f(ProfileScreen.class, "expandedTitle", "getExpandedTitle()Landroid/widget/TextView;", 0, n7cVar), wn6.f(ProfileScreen.class, "expandedSubtitle", "getExpandedSubtitle()Landroid/widget/TextView;", 0, n7cVar), wn6.f(ProfileScreen.class, "linkView", "getLinkView()Landroidx/appcompat/widget/AppCompatTextView;", 0, n7cVar), wn6.f(ProfileScreen.class, "dotDivider", "getDotDivider()Landroidx/appcompat/widget/AppCompatTextView;", 0, n7cVar), wn6.f(ProfileScreen.class, "phoneNumberView", "getPhoneNumberView()Lone/me/sdk/sections/ui/recyclerview/settingsitem/SettingsItemContent;", 0, n7cVar), wn6.f(ProfileScreen.class, "linkButtonView", "getLinkButtonView()Landroid/widget/TextView;", 0, n7cVar), wn6.f(ProfileScreen.class, "membersListRouter", "getMembersListRouter()Lone/me/sdk/arch/navigation/ChildSlotRouter;", 0, n7cVar)};
    }

    public ProfileScreen(Bundle bundle) {
        super(bundle, 0, 2, null);
        this.a = new jj7(new k6b(11), (s16) null, 6);
        this.b = sy6.d;
        this.c = createViewModelLazy(fgb.class, new wq9(18, new fe2(bundle, 7)));
        this.o = ez3.O(3, new geb(this, 0));
        this.X = viewBinding(j8a.c1);
        this.Y = viewBinding(j8a.k1);
        this.Z = viewBinding(j8a.j1);
        this.w0 = viewBinding(j8a.e1);
        this.x0 = viewBinding(j8a.d1);
        this.y0 = viewBinding(j8a.h1);
        this.z0 = viewBinding(j8a.g1);
        this.A0 = viewBinding(j8a.U);
        this.B0 = viewBinding(j8a.E);
        this.C0 = viewBinding(j8a.b1);
        viewBinding(j8a.T);
        this.D0 = childSlotRouter(j8a.i1);
        i6b i6bVar = i6b.a;
        this.E0 = i6bVar.getAccessor().d(qna.class);
        this.F0 = i6bVar.getAccessor().d(xg9.class);
        this.G0 = i6bVar.getAccessor().d(iq1.class);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void l0(one.me.profile.ProfileScreen r3, defpackage.nea r4, boolean r5) {
        /*
            r3.getClass()
            android.widget.TextView r3 = r4.getTitle()
            float r3 = defpackage.tge.e(r3)
            int r3 = defpackage.xy6.C(r3)
            r0 = 0
            if (r5 == 0) goto L23
            android.widget.TextView r1 = r4.getTitle()
            b1f r1 = defpackage.tge.a(r1)
            if (r1 == 0) goto L1f
            int r1 = r1.a
            goto L20
        L1f:
            r1 = r0
        L20:
            if (r1 != r3) goto L23
            goto L4c
        L23:
            if (r5 == 0) goto L44
            android.widget.TextView r5 = r4.getTitle()
            b1f r5 = defpackage.tge.a(r5)
            if (r5 == 0) goto L31
            int r0 = r5.a
        L31:
            if (r0 == r3) goto L44
            b1f r5 = new b1f
            android.content.Context r0 = r4.getContext()
            qq9 r1 = new qq9
            r2 = 26
            r1.<init>(r2)
            r5.<init>(r0, r3, r1)
            goto L45
        L44:
            r5 = 0
        L45:
            android.widget.TextView r3 = r4.getTitle()
            defpackage.tge.d(r3, r5)
        L4c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: one.me.profile.ProfileScreen.l0(one.me.profile.ProfileScreen, nea, boolean):void");
    }

    @Override // defpackage.ac0
    public final void a(String str, RectF rectF, Rect rect) {
        fgb fgbVarQ0 = q0();
        xs7.E(fgbVarQ0.a, ((n3a) fgbVarQ0.u()).b(), null, new wfb(fgbVarQ0, str, rectF, null), 2);
    }

    @Override // one.me.sdk.arch.Widget
    /* renamed from: getInsetsConfig, reason: from getter */
    public final sy6 getB() {
        return this.b;
    }

    @Override // one.me.sdk.arch.Widget
    /* renamed from: getScreenDelegate */
    public final rnc getJ0() {
        return this.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x01eb  */
    @Override // defpackage.lc3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void i(int r6, android.os.Bundle r7) {
        /*
            Method dump skipped, instructions count: 533
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: one.me.profile.ProfileScreen.i(int, android.os.Bundle):void");
    }

    public final we1 m0() {
        return (we1) this.o.getValue();
    }

    public final TextView n0() {
        return (TextView) this.y0.T0(this, H0[5]);
    }

    public final nea o0() {
        return (nea) this.Z.T0(this, H0[2]);
    }

    @Override // defpackage.rr3
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 333) {
            if (i2 == -1) {
                fgb fgbVarQ0 = q0();
                xs7.E(fgbVarQ0.a, ((n3a) fgbVarQ0.u()).b(), null, new qfb(fgbVarQ0, intent != null ? intent.getData() : null, null), 2);
                return;
            }
            return;
        }
        if (i == 666 && i2 == -1) {
            if (intent == null) {
                q0().D();
            } else {
                fgb fgbVarQ02 = q0();
                xs7.E(fgbVarQ02.a, ((n3a) fgbVarQ02.u()).b(), null, new xfb(intent, fgbVarQ02, null), 2);
            }
        }
    }

    @Override // defpackage.rr3
    public final void onAttach(View view) {
        super.onAttach(view);
        if (!view.isLaidOut() || view.isLayoutRequested()) {
            view.addOnLayoutChangeListener(new mp0(10, this));
        } else if (tge.c(o0().getTitle())) {
            l0(this, o0(), true);
        }
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        feb febVar = new feb(this, 3);
        CoordinatorLayout coordinatorLayout = new CoordinatorLayout(getContext(), null);
        coordinatorLayout.setId(j8a.f1);
        coordinatorLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        febVar.invoke(coordinatorLayout);
        return coordinatorLayout;
    }

    @Override // defpackage.rr3
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        if (!m0().b(i, strArr, iArr) && i == 158 && ((qna) this.E0.getValue()).b(strArr)) {
            q0().y();
        }
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        int i = 4;
        int i2 = 3;
        Continuation continuation = null;
        xs7.E(getViewLifecycleScope(), null, null, new heb(null, this), 3);
        urd.B(new c3(this, continuation, 27), view);
        EndlessRecyclerView2 endlessRecyclerView2P0 = p0();
        e44 e44Var = new e44(new rp0(i, this), 15, new Rect(endlessRecyclerView2P0.getPaddingLeft(), endlessRecyclerView2P0.getPaddingTop(), endlessRecyclerView2P0.getPaddingRight(), endlessRecyclerView2P0.getPaddingBottom()));
        WeakHashMap weakHashMap = eaf.a;
        t9f.u(endlessRecyclerView2P0, e44Var);
        if (endlessRecyclerView2P0.K0) {
            r9f.c(endlessRecyclerView2P0);
        } else {
            endlessRecyclerView2P0.addOnAttachStateChangeListener(new q40(endlessRecyclerView2P0, i, endlessRecyclerView2P0));
        }
        p85 p85Var = new p85();
        k77[] k77VarArr = H0;
        k77 k77Var = k77VarArr[0];
        n0c n0cVar = this.X;
        ((fm) n0cVar.T0(this, k77Var)).a(am7.F(new db1(p85Var, this, i2), (fm) n0cVar.T0(this, k77VarArr[0]), getViewLifecycleOwner()));
        ((AppCompatTextView) this.A0.T0(this, k77VarArr[7])).setOnClickListener(new eu5(29, this));
        ik5 ik5Var = new ik5(q0().S0, 2);
        ob7 ob7Var = ob7.o;
        ez3.N(new ck5(wx3.e(ik5Var, getViewLifecycleOwner().R(), ob7Var), new ieb(null, this), 5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(ez3.z(new v11(q0().O0, q0().Q0, new vp7(i2, continuation, i2), 4)), getViewLifecycleOwner().R(), ob7Var), new jeb(null, this), 5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(new u09(q0().E0, 21), getViewLifecycleOwner().R(), ob7Var), new keb(null, this), 5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(q0().F0, getViewLifecycleOwner().R(), ob7Var), new leb(null, this), 5), getViewLifecycleScope());
    }

    public final EndlessRecyclerView2 p0() {
        return (EndlessRecyclerView2) this.Y.T0(this, H0[1]);
    }

    public final fgb q0() {
        return (fgb) this.c.getValue();
    }

    @Override // defpackage.tq3
    public final void y(int i, Bundle bundle) {
        String string;
        sf7 sf7Var;
        String string2;
        sf7 sf7Var2;
        hge hgeVar;
        if (i == j8a.X0) {
            Context context = getContext();
            fgb fgbVarQ0 = q0();
            String strO = fgbVarQ0.T0.o();
            if (strO == null) {
                strO = "";
            }
            taf.o(fgbVarQ0.E0, new bfb(new hge(l8a.G0), Integer.valueOf(phc.v)));
            hhd.q(context, "+" + ((Object) strO));
            return;
        }
        if (i == j8a.a1) {
            fgb fgbVarQ02 = q0();
            String strO2 = fgbVarQ02.T0.o();
            if (strO2 != null) {
                xs7.E(fgbVarQ02.a, ((n3a) fgbVarQ02.u()).b(), null, new pfb(fgbVarQ02, Long.parseLong(strO2), null), 2);
                return;
            }
            return;
        }
        if (i == j8a.Z0) {
            q0().w(false);
            return;
        }
        if (i == j8a.Y0) {
            q0().w(true);
            return;
        }
        if (i == j8a.S) {
            hhd.q(getContext(), q0().r());
            return;
        }
        if (i == j8a.r0) {
            if (bundle != null) {
                long j = bundle.getLong("profile:participant_id_for_action");
                fgb fgbVarQ03 = q0();
                cfb cfbVarA = fgbVarQ03.T0.A(j);
                if (cfbVarA == null) {
                    return;
                }
                taf.o(fgbVarQ03.E0, cfbVarA);
                return;
            }
            return;
        }
        if (i == vhc.f || i == vhc.e || i == vhc.g || i == vhc.h) {
            if (bundle == null || (string = bundle.getString("profile:contextmenu:link")) == null || (sf7Var = (sf7) o23.Y(bundle.getInt("profile:contextmenu:link_type", -1), sf7.w0)) == null) {
                return;
            }
            q0().x(4, string, sf7Var);
            q0().v(string);
            return;
        }
        if ((i != vhc.b && i != vhc.a && i != vhc.c && i != vhc.d) || bundle == null || (string2 = bundle.getString("profile:contextmenu:link")) == null || (sf7Var2 = (sf7) o23.Y(bundle.getInt("profile:contextmenu:link_type", -1), sf7.w0)) == null) {
            return;
        }
        q0().x(3, string2, sf7Var2);
        hhd.q(getContext(), bm3.u(string2) ? h0e.k0(string2, "mailto:") : bm3.v(string2) ? h0e.k0(string2, "tel:") : string2);
        if (hhd.y()) {
            int iT = hr1.t(bm3.u(string2) ? 3 : bm3.v(string2) ? 2 : 1);
            if (iT == 0) {
                hgeVar = sf7Var2 == sf7.X ? new hge(l8a.r1) : new hge(whc.k);
            } else if (iT == 1) {
                hgeVar = new hge(whc.n);
            } else {
                if (iT != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                hgeVar = new hge(whc.l);
            }
            hba hbaVar = new hba(this);
            hbaVar.h(hgeVar);
            hbaVar.f(new vba(phc.t));
            hbaVar.j();
        }
    }

    public ProfileScreen(long j, r6b r6bVar, boolean z) {
        this(jjd.j(new wia("profile:id", Long.valueOf(j)), new wia("profile:id_type", r6bVar), new wia("profile:opened_from_dialog", Boolean.valueOf(z))));
    }
}
