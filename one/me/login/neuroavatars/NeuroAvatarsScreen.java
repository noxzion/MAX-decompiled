package one.me.login.neuroavatars;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.a24;
import defpackage.ac0;
import defpackage.aj9;
import defpackage.am7;
import defpackage.bj9;
import defpackage.c70;
import defpackage.cj9;
import defpackage.ck5;
import defpackage.cp7;
import defpackage.dcd;
import defpackage.dj9;
import defpackage.ei9;
import defpackage.ej9;
import defpackage.em;
import defpackage.ez3;
import defpackage.fi9;
import defpackage.fj9;
import defpackage.fm;
import defpackage.g02;
import defpackage.gi9;
import defpackage.gj9;
import defpackage.h87;
import defpackage.hda;
import defpackage.hj9;
import defpackage.ii9;
import defpackage.ij9;
import defpackage.jj7;
import defpackage.jjd;
import defpackage.jpb;
import defpackage.jr;
import defpackage.js5;
import defpackage.jt5;
import defpackage.k77;
import defpackage.khb;
import defpackage.ko7;
import defpackage.lc3;
import defpackage.lu7;
import defpackage.m7c;
import defpackage.mr5;
import defpackage.mz9;
import defpackage.n0c;
import defpackage.n7c;
import defpackage.nyd;
import defpackage.ob7;
import defpackage.p85;
import defpackage.ql2;
import defpackage.qna;
import defpackage.r7e;
import defpackage.rj9;
import defpackage.rnc;
import defpackage.s16;
import defpackage.sy6;
import defpackage.t0c;
import defpackage.t97;
import defpackage.udd;
import defpackage.ui9;
import defpackage.urd;
import defpackage.vi9;
import defpackage.wi9;
import defpackage.wia;
import defpackage.wn6;
import defpackage.wx3;
import defpackage.x4a;
import defpackage.xg9;
import defpackage.xi9;
import defpackage.xs7;
import defpackage.y2b;
import defpackage.z7c;
import java.util.ArrayList;
import java.util.ListIterator;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import one.me.login.neuroavatars.NeuroAvatarsScreen;
import one.me.sdk.arch.Widget;
import one.me.sdk.bottomsheet.BottomSheetWidget;
import one.me.sdk.bottomsheet.ConfirmationBottomSheet;
import one.me.sdk.uikit.common.button.OneMeButton;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001\u0011B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bB\u0019\b\u0016\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0007\u0010\rB\u0011\b\u0016\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0007\u0010\u0010¨\u0006\u0012"}, d2 = {"Lone/me/login/neuroavatars/NeuroAvatarsScreen;", "Lone/me/sdk/arch/Widget;", "", "Llc3;", "Lac0;", "Landroid/os/Bundle;", "args", "<init>", "(Landroid/os/Bundle;)V", "Lz7c;", "registrationData", "Ly2b;", "presetAvatars", "(Lz7c;Ly2b;)V", "", "contactId", "(J)V", "yi9", "login_playGoogleRelease"}, k = 1, mv = {2, 0, 0})
@SuppressLint({"ValidController"})
/* loaded from: classes2.dex */
public final class NeuroAvatarsScreen extends Widget implements lc3, ac0 {
    public static final /* synthetic */ k77[] Q0;
    public final n0c A0;
    public final n0c B0;
    public final p85 C0;
    public final t97 D0;
    public final t97 E0;
    public final jt5 F0;
    public final wi9 G0;
    public final jr H0;
    public final jr I0;
    public final jr J0;
    public final t97 K0;
    public final ExecutorService L0;
    public final mr5 M0;
    public final ij9 N0;
    public final g02 O0;
    public final r7e P0;
    public final n0c X;
    public final n0c Y;
    public final n0c Z;
    public final /* synthetic */ lu7 a;
    public final sy6 b;
    public final jj7 c;
    public final t97 o;
    public final n0c w0;
    public final n0c x0;
    public final n0c y0;
    public final n0c z0;

    static {
        khb khbVar = new khb(NeuroAvatarsScreen.class, "tabsView", "getTabsView()Lone/me/common/tablayout/OneMeTabLayout;", 0);
        n7c n7cVar = m7c.a;
        Q0 = new k77[]{khbVar, wn6.e(n7cVar, NeuroAvatarsScreen.class, "selectedAvatarView", "getSelectedAvatarView()Lone/me/sdk/uikit/common/avatar/OneMeAvatarView;", 0), wn6.f(NeuroAvatarsScreen.class, "collapsibleContainer", "getCollapsibleContainer()Landroid/view/ViewGroup;", 0, n7cVar), wn6.f(NeuroAvatarsScreen.class, "appbarLayout", "getAppbarLayout()Lcom/google/android/material/appbar/AppBarLayout;", 0, n7cVar), wn6.f(NeuroAvatarsScreen.class, "oneMeToolbar", "getOneMeToolbar()Lone/me/sdk/uikit/common/toolbar/OneMeToolbar;", 0, n7cVar), wn6.f(NeuroAvatarsScreen.class, "recyclerView", "getRecyclerView()Landroidx/recyclerview/widget/RecyclerView;", 0, n7cVar), wn6.f(NeuroAvatarsScreen.class, "buttonBackground", "getButtonBackground()Landroid/view/View;", 0, n7cVar), wn6.f(NeuroAvatarsScreen.class, "continueBtn", "getContinueBtn()Lone/me/sdk/uikit/common/button/OneMeButton;", 0, n7cVar), wn6.f(NeuroAvatarsScreen.class, "tabsShimmer", "getTabsShimmer()Lone/me/login/neuroavatars/NeuroAvatarsTabShimmerView;", 0, n7cVar), wn6.f(NeuroAvatarsScreen.class, "registrationData", "getRegistrationData()Lone/me/login/common/RegistrationData;", 0, n7cVar), wn6.f(NeuroAvatarsScreen.class, "presetAvatars", "getPresetAvatars()Lone/me/login/common/avatars/PresetAvatarsModel;", 0, n7cVar), wn6.f(NeuroAvatarsScreen.class, "contactId", "getContactId()Ljava/lang/Long;", 0, n7cVar)};
    }

    public NeuroAvatarsScreen(z7c z7cVar, y2b y2bVar) {
        this(jjd.j(new wia("registration_data_args", z7cVar), new wia("avatars_args", y2bVar)));
    }

    @Override // defpackage.ac0
    public final void a(String str, RectF rectF, Rect rect) {
        ii9 ii9Var = q0().b;
        ii9Var.getClass();
        xs7.E(ii9Var.f, null, null, new fi9(str, rect, ii9Var, rectF, 2, null), 3);
    }

    @Override // one.me.sdk.arch.Widget
    /* renamed from: getInsetsConfig, reason: from getter */
    public final sy6 getX0() {
        return this.b;
    }

    @Override // one.me.sdk.arch.Widget
    /* renamed from: getScreenDelegate */
    public final rnc getJ0() {
        return this.c;
    }

    @Override // defpackage.lc3
    public final void i(int i, Bundle bundle) {
        if (i == jpb.oneme_login_neuro_avatars_load_from_gallery_action) {
            cp7.c.P1().b(":media-picker/select/photo", null);
            return;
        }
        if (i == jpb.oneme_login_neuro_avatars_take_photo_action) {
            q0().q();
        } else if (i == jpb.oneme_login_neuro_avatars_remove_photo_action) {
            rj9 rj9VarQ0 = q0();
            rj9VarQ0.c.a(null);
            rj9VarQ0.b.i.setValue(null);
        }
    }

    public final fm l0() {
        return (fm) this.w0.T0(this, Q0[3]);
    }

    public final RecyclerView m0() {
        return (RecyclerView) this.y0.T0(this, Q0[5]);
    }

    public final z7c n0() {
        k77 k77Var = Q0[9];
        return (z7c) this.H0.a(this);
    }

    public final mz9 o0() {
        return (mz9) this.Y.T0(this, Q0[1]);
    }

    @Override // defpackage.rr3
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 555) {
            if (i2 == -1) {
                rj9 rj9VarQ0 = q0();
                Uri data = intent != null ? intent.getData() : null;
                ii9 ii9Var = rj9VarQ0.b;
                ii9Var.getClass();
                xs7.E(ii9Var.f, null, null, new ei9(ii9Var, data, null), 3);
                return;
            }
            return;
        }
        if (i == 666 && i2 == -1) {
            ii9 ii9Var2 = q0().b;
            if (intent != null) {
                xs7.E(ii9Var2.f, null, null, new gi9(intent, ii9Var2, null), 3);
                return;
            }
            ii9Var2.getClass();
            udd.s(ii9.class.getName(), "data from ActAvatarCrop is null", null);
            ii9Var2.b();
        }
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        FrameLayout frameLayout = new FrameLayout(getContext());
        frameLayout.setId(jpb.oneme_login_neuro_avatars_root_container);
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        urd.B(new ql2(3, null, 4), frameLayout);
        ui9 ui9Var = new ui9(this, 6);
        CoordinatorLayout coordinatorLayout = Build.VERSION.SDK_INT >= 30 ? new CoordinatorLayout(frameLayout.getContext(), null) : new aj9(frameLayout.getContext(), null);
        ui9Var.invoke(coordinatorLayout);
        frameLayout.addView(coordinatorLayout);
        return frameLayout;
    }

    @Override // defpackage.rr3
    public final void onDestroyView(View view) {
        wi9 wi9Var;
        m0().setAdapter(null);
        m0().s0(this.N0);
        p0().l(this.F0);
        ArrayList arrayList = l0().z0;
        if (arrayList == null || (wi9Var = this.G0) == null) {
            return;
        }
        arrayList.remove(wi9Var);
    }

    @Override // defpackage.rr3
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        if (i == 158 && ((qna) this.D0.getValue()).b(strArr)) {
            q0().q();
        }
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        t0c t0cVar = q0().y0;
        ob7 ob7Var = ob7.o;
        ez3.N(new ck5(wx3.e(t0cVar, getViewLifecycleOwner().R(), ob7Var), new ej9(null, this), 5), getViewLifecycleScope());
        dcd dcdVar = q0().w0;
        if (dcdVar != null) {
            ez3.N(new ck5(wx3.e(dcdVar, getViewLifecycleOwner().R(), ob7Var), new fj9(null, this), 5), getViewLifecycleScope());
        }
        ez3.N(new ck5(wx3.e(q0().Z, getViewLifecycleOwner().R(), ob7Var), new gj9(null, this), 5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(q0().A0, getViewLifecycleOwner().R(), ob7Var), new hj9(null, this), 5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(q0().b.h, getViewLifecycleOwner().R(), ob7Var), new dj9(null, this), 5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(q0().D0, getViewLifecycleOwner().R(), ob7Var), new cj9(null, this), 5), getViewLifecycleScope());
        final int i = 0;
        a24.Z((OneMeButton) this.A0.T0(this, Q0[7]), 300L, new View.OnClickListener(this) { // from class: ti9
            public final /* synthetic */ NeuroAvatarsScreen b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                NeuroAvatarsScreen neuroAvatarsScreen = this.b;
                switch (i) {
                    case 0:
                        k77[] k77VarArr = NeuroAvatarsScreen.Q0;
                        neuroAvatarsScreen.getClass();
                        OneMeButton oneMeButton = (OneMeButton) neuroAvatarsScreen.A0.T0(neuroAvatarsScreen, NeuroAvatarsScreen.Q0[7]);
                        oneMeButton.setProgressEnabled(true);
                        oneMeButton.setClickable(false);
                        rj9 rj9VarQ0 = neuroAvatarsScreen.q0();
                        rj9VarQ0.c.b(((kwc) rj9VarQ0.y0.a.getValue()).a);
                        break;
                    default:
                        k77[] k77VarArr2 = NeuroAvatarsScreen.Q0;
                        if (neuroAvatarsScreen.n0() != null) {
                            bm3.p(neuroAvatarsScreen);
                            rj9 rj9VarQ02 = neuroAvatarsScreen.q0();
                            rj9VarQ02.getClass();
                            lg7 lg7VarC = hwf.c();
                            lg7VarC.add(new kc3(jpb.oneme_login_neuro_avatars_load_from_gallery_action, new hge(utb.oneme_login_neuro_avatars_load_from_gallery_action), 3, false));
                            lg7VarC.add(new kc3(jpb.oneme_login_neuro_avatars_take_photo_action, new hge(utb.oneme_login_neuro_avatars_take_photo_action), 3, false));
                            if (((kwc) rj9VarQ02.y0.a.getValue()).a != null) {
                                lg7VarC.add(new kc3(jpb.oneme_login_neuro_avatars_remove_photo_action, new hge(utb.oneme_login_neuro_avatars_remove_photo_action), 1, false));
                            }
                            lg7VarC.add(new kc3(jpb.oneme_login_neuro_avatars_cancel_action, new hge(utb.oneme_login_neuro_avatars_cancel_action), 2, false));
                            lg7 lg7VarA = hwf.a(lg7VarC);
                            jc3 jc3VarC = rf0.c(utb.oneme_login_neuro_avatars_bottomsheet_title, 6, null);
                            ListIterator listIterator = lg7VarA.listIterator(0);
                            while (true) {
                                jg7 jg7Var = (jg7) listIterator;
                                if (!jg7Var.hasNext()) {
                                    k77[] k77VarArr3 = BottomSheetWidget.B0;
                                    ConfirmationBottomSheet confirmationBottomSheetE = jc3VarC.e();
                                    confirmationBottomSheetE.setTargetController(neuroAvatarsScreen);
                                    rr3 parentController = neuroAvatarsScreen;
                                    while (parentController.getParentController() != null) {
                                        parentController = parentController.getParentController();
                                    }
                                    ygc ygcVar = parentController instanceof ygc ? (ygc) parentController : null;
                                    sgc sgcVarS = ygcVar != null ? ygcVar.S() : null;
                                    confirmationBottomSheetE.y0(neuroAvatarsScreen);
                                    if (sgcVarS != null) {
                                        vgc vgcVar = new vgc(confirmationBottomSheetE, null, null, null, false, -1);
                                        rf0.k(false, vgcVar, true, "BottomSheetWidget");
                                        sgcVarS.G(vgcVar);
                                        break;
                                    }
                                } else {
                                    jc3VarC.a((kc3) jg7Var.next());
                                }
                            }
                        }
                        break;
                }
            }
        });
        p0().a(this.F0);
        l0().a(am7.F(this.G0, l0(), getViewLifecycleOwner()));
        final int i2 = 1;
        a24.Z(o0(), 300L, new View.OnClickListener(this) { // from class: ti9
            public final /* synthetic */ NeuroAvatarsScreen b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                NeuroAvatarsScreen neuroAvatarsScreen = this.b;
                switch (i2) {
                    case 0:
                        k77[] k77VarArr = NeuroAvatarsScreen.Q0;
                        neuroAvatarsScreen.getClass();
                        OneMeButton oneMeButton = (OneMeButton) neuroAvatarsScreen.A0.T0(neuroAvatarsScreen, NeuroAvatarsScreen.Q0[7]);
                        oneMeButton.setProgressEnabled(true);
                        oneMeButton.setClickable(false);
                        rj9 rj9VarQ0 = neuroAvatarsScreen.q0();
                        rj9VarQ0.c.b(((kwc) rj9VarQ0.y0.a.getValue()).a);
                        break;
                    default:
                        k77[] k77VarArr2 = NeuroAvatarsScreen.Q0;
                        if (neuroAvatarsScreen.n0() != null) {
                            bm3.p(neuroAvatarsScreen);
                            rj9 rj9VarQ02 = neuroAvatarsScreen.q0();
                            rj9VarQ02.getClass();
                            lg7 lg7VarC = hwf.c();
                            lg7VarC.add(new kc3(jpb.oneme_login_neuro_avatars_load_from_gallery_action, new hge(utb.oneme_login_neuro_avatars_load_from_gallery_action), 3, false));
                            lg7VarC.add(new kc3(jpb.oneme_login_neuro_avatars_take_photo_action, new hge(utb.oneme_login_neuro_avatars_take_photo_action), 3, false));
                            if (((kwc) rj9VarQ02.y0.a.getValue()).a != null) {
                                lg7VarC.add(new kc3(jpb.oneme_login_neuro_avatars_remove_photo_action, new hge(utb.oneme_login_neuro_avatars_remove_photo_action), 1, false));
                            }
                            lg7VarC.add(new kc3(jpb.oneme_login_neuro_avatars_cancel_action, new hge(utb.oneme_login_neuro_avatars_cancel_action), 2, false));
                            lg7 lg7VarA = hwf.a(lg7VarC);
                            jc3 jc3VarC = rf0.c(utb.oneme_login_neuro_avatars_bottomsheet_title, 6, null);
                            ListIterator listIterator = lg7VarA.listIterator(0);
                            while (true) {
                                jg7 jg7Var = (jg7) listIterator;
                                if (!jg7Var.hasNext()) {
                                    k77[] k77VarArr3 = BottomSheetWidget.B0;
                                    ConfirmationBottomSheet confirmationBottomSheetE = jc3VarC.e();
                                    confirmationBottomSheetE.setTargetController(neuroAvatarsScreen);
                                    rr3 parentController = neuroAvatarsScreen;
                                    while (parentController.getParentController() != null) {
                                        parentController = parentController.getParentController();
                                    }
                                    ygc ygcVar = parentController instanceof ygc ? (ygc) parentController : null;
                                    sgc sgcVarS = ygcVar != null ? ygcVar.S() : null;
                                    confirmationBottomSheetE.y0(neuroAvatarsScreen);
                                    if (sgcVarS != null) {
                                        vgc vgcVar = new vgc(confirmationBottomSheetE, null, null, null, false, -1);
                                        rf0.k(false, vgcVar, true, "BottomSheetWidget");
                                        sgcVarS.G(vgcVar);
                                        break;
                                    }
                                } else {
                                    jc3VarC.a((kc3) jg7Var.next());
                                }
                            }
                        }
                        break;
                }
            }
        });
        mr5 mr5Var = this.M0;
        mr5Var.z(new nyd(this, 1, mr5Var));
    }

    public final hda p0() {
        return (hda) this.X.T0(this, Q0[0]);
    }

    public final rj9 q0() {
        return (rj9) this.K0.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v29, types: [wi9] */
    public NeuroAvatarsScreen(Bundle bundle) {
        super(bundle, 0, 2, null);
        this.a = new lu7();
        this.b = new sy6(3, null);
        this.c = new jj7(new vi9(this, 2), (s16) null, 6);
        ko7 ko7Var = ko7.a;
        this.o = ko7Var.getAccessor().d(c70.class);
        this.X = viewBinding(jpb.oneme_login_neuro_avatars_tabs);
        this.Y = viewBinding(jpb.oneme_login_neuro_avatars_avatar);
        this.Z = viewBinding(jpb.oneme_login_neuro_avatars_collapsible);
        this.w0 = viewBinding(jpb.oneme_login_neuro_avatars_appbar);
        this.x0 = viewBinding(jpb.oneme_login_neuro_avatars_toolbar);
        this.y0 = viewBinding(jpb.oneme_login_neuro_avatars_recycler_view);
        this.z0 = viewBinding(jpb.oneme_login_neuro_avatars_button_background);
        this.A0 = viewBinding(jpb.oneme_login_neuro_avatars_continue_btn);
        this.B0 = viewBinding(jpb.oneme_login_neuro_avatars_tabs_shimmer);
        this.C0 = new p85();
        this.D0 = ko7Var.getAccessor().d(qna.class);
        this.E0 = ko7Var.getAccessor().d(xg9.class);
        this.F0 = new jt5(1, this);
        this.G0 = new em() { // from class: wi9
            @Override // defpackage.cm
            public final void U(fm fmVar, int i) {
                k77[] k77VarArr = NeuroAvatarsScreen.Q0;
                NeuroAvatarsScreen neuroAvatarsScreen = this.a;
                float interpolation = neuroAvatarsScreen.C0.getInterpolation(Math.abs(i) / neuroAvatarsScreen.l0().getTotalScrollRange());
                k77[] k77VarArr2 = NeuroAvatarsScreen.Q0;
                ((ViewGroup) neuroAvatarsScreen.Z.T0(neuroAvatarsScreen, k77VarArr2[2])).setAlpha(1.0f - interpolation);
                ((nea) neuroAvatarsScreen.x0.T0(neuroAvatarsScreen, k77VarArr2[4])).setTitleAlpha(interpolation);
            }
        };
        this.H0 = new jr(z7c.class, "registration_data_args");
        this.I0 = new jr(y2b.class, "avatars_args");
        this.J0 = new jr(Long.class, "contact_id_args");
        this.K0 = createViewModelLazy(rj9.class, new js5(29, new vi9(this, 3)));
        ExecutorService executorServiceA = ((x4a) ko7Var.getAccessor().c(x4a.class)).a();
        this.L0 = executorServiceA;
        mr5 mr5Var = new mr5(executorServiceA, new bj9(q0()), 10);
        this.M0 = mr5Var;
        this.N0 = new ij9(mr5Var, new h87(1, q0(), rj9.class, "onNewItemInFocus", "onNewItemInFocus(Lone/me/login/common/avatars/NeuroAvatarModel;)V", 0, 9));
        this.O0 = new g02(14);
        this.P0 = new r7e(new vi9(this, 4));
        ez3.N(new ck5(q0().B0, new xi9(null, this), 5), getLifecycleScope());
    }

    public NeuroAvatarsScreen(long j) {
        this(jjd.j(new wia("contact_id_args", Long.valueOf(j))));
    }
}
