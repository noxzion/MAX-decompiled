package one.me.android.root;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.os.Bundle;
import android.util.Property;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.appbar.AppBarLayout$ScrollingViewBehavior;
import defpackage.a24;
import defpackage.az1;
import defpackage.bh1;
import defpackage.bi1;
import defpackage.dh4;
import defpackage.gfc;
import defpackage.hc9;
import defpackage.hfc;
import defpackage.hhd;
import defpackage.hwf;
import defpackage.ifc;
import defpackage.jfc;
import defpackage.k77;
import defpackage.khb;
import defpackage.km4;
import defpackage.l81;
import defpackage.lg7;
import defpackage.lv1;
import defpackage.m4b;
import defpackage.m7c;
import defpackage.m81;
import defpackage.n06;
import defpackage.nl0;
import defpackage.nob;
import defpackage.nt3;
import defpackage.o1a;
import defpackage.o2a;
import defpackage.qs3;
import defpackage.rr3;
import defpackage.s16;
import defpackage.sgc;
import defpackage.t97;
import defpackage.u5;
import defpackage.udd;
import defpackage.x3a;
import defpackage.x87;
import defpackage.y3a;
import defpackage.ygc;
import defpackage.ync;
import kotlin.Metadata;
import one.me.android.root.RootController;
import one.me.calls.ui.ui.indicator.CallIndicatorWidget;
import one.me.sdk.arch.Widget;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lone/me/android/root/RootController;", "Lone/me/sdk/arch/Widget;", "Lygc;", "<init>", "()V", "oneme_playGoogleRelease"}, k = 1, mv = {2, 0, 0})
/* loaded from: classes.dex */
public final class RootController extends Widget implements ygc {
    public static final /* synthetic */ k77[] x0 = {new khb(RootController.class, "fullScreenContainer", "getFullScreenContainer()Lcom/bluelinelabs/conductor/ChangeHandlerFrameLayout;", 0), m4b.g(m7c.a, RootController.class, "topIndicatorView", "getTopIndicatorView()Lcom/bluelinelabs/conductor/ChangeHandlerFrameLayout;", 0), new hc9(RootController.class, "fullScreenRouter", "getFullScreenRouter()Lcom/bluelinelabs/conductor/Router;"), new hc9(RootController.class, "dialogsRouter", "getDialogsRouter()Lcom/bluelinelabs/conductor/Router;"), new hc9(RootController.class, "topIndicatorRouter", "getTopIndicatorRouter()Lcom/bluelinelabs/conductor/Router;")};
    public final lv1 X;
    public final lv1 Y;
    public final lv1 Z;
    public final t97 a;
    public AnimatorSet b;
    public final nl0 c;
    public final nl0 o;
    public final u5 w0;

    public RootController() {
        super(null, 0, 3, 0 == true ? 1 : 0);
        this.a = bh1.a.c();
        final int i = 0;
        this.c = binding(new s16(this) { // from class: ffc
            public final /* synthetic */ RootController b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                RootController rootController = this.b;
                switch (i) {
                    case 0:
                        k77[] k77VarArr = RootController.x0;
                        az1 az1VarB = x87.b(rootController.getContext());
                        az1VarB.setId(nob.root_screen);
                        nt3 nt3Var = new nt3(-1, -1);
                        nt3Var.b(new AppBarLayout$ScrollingViewBehavior());
                        az1VarB.setLayoutParams(nt3Var);
                        return az1VarB;
                    default:
                        k77[] k77VarArr2 = RootController.x0;
                        az1 az1VarB2 = x87.b(rootController.getContext());
                        az1VarB2.setId(nob.root_top_indicator);
                        az1VarB2.setLayoutParams(new nt3(-1, -2));
                        az1VarB2.setTranslationY(-a24.X(100 * dh4.c().getDisplayMetrics().density));
                        return az1VarB2;
                }
            }
        });
        final int i2 = 1;
        this.o = binding(new s16(this) { // from class: ffc
            public final /* synthetic */ RootController b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                RootController rootController = this.b;
                switch (i2) {
                    case 0:
                        k77[] k77VarArr = RootController.x0;
                        az1 az1VarB = x87.b(rootController.getContext());
                        az1VarB.setId(nob.root_screen);
                        nt3 nt3Var = new nt3(-1, -1);
                        nt3Var.b(new AppBarLayout$ScrollingViewBehavior());
                        az1VarB.setLayoutParams(nt3Var);
                        return az1VarB;
                    default:
                        k77[] k77VarArr2 = RootController.x0;
                        az1 az1VarB2 = x87.b(rootController.getContext());
                        az1VarB2.setId(nob.root_top_indicator);
                        az1VarB2.setLayoutParams(new nt3(-1, -2));
                        az1VarB2.setTranslationY(-a24.X(100 * dh4.c().getDisplayMetrics().density));
                        return az1VarB2;
                }
            }
        });
        this.X = new lv1(24, false);
        this.Y = new lv1(24, false);
        this.Z = new lv1(24, false);
        this.w0 = new u5(2, this);
    }

    public static final boolean l0(RootController rootController, az1 az1Var) {
        rootController.getClass();
        Object tag = az1Var.getTag(o1a.n);
        boolean zF = hhd.f(tag, "SHOW_ANIMATION_TAG");
        boolean zF2 = hhd.f(tag, "HIDE_ANIMATION_TAG");
        if (tag == null) {
            if (az1Var.getVisibility() != 0) {
                return false;
            }
        } else if (!zF && (zF2 || az1Var.getVisibility() != 0)) {
            return false;
        }
        return true;
    }

    public static final void m0(RootController rootController, boolean z) {
        if (z) {
            if (rootController.t0().getTranslationY() == dh4.c().getDisplayMetrics().density * 0.0f) {
                return;
            }
        } else if (rootController.t0().getTranslationY() == (-(dh4.c().getDisplayMetrics().density * 100.0f))) {
            return;
        }
        udd.q("RootController", "validateStateIsNeeded for isVisible=" + z + ".");
        rootController.q0(z);
    }

    @Override // defpackage.ygc
    public final boolean B(boolean z) {
        if (!s0().n()) {
            udd.q("RootController", "hideTopController call indicator wasn't init");
            return false;
        }
        if (l0(this, t0())) {
            udd.q("RootController", "hideTopController hide call indicator force=" + z);
            o0(false, z, null);
            return true;
        }
        m0(this, false);
        udd.q("RootController", "hideTopController call indicator already hidden force=" + z);
        return false;
    }

    @Override // defpackage.ygc
    public final sgc C() {
        return (sgc) this.X.T0(this, x0[2]);
    }

    @Override // defpackage.ygc
    public final boolean F() {
        if (!s0().n()) {
            udd.q("RootController", "hideWithScalingTopController call indicator wasn't init");
            return false;
        }
        if (l0(this, t0())) {
            udd.q("RootController", "hideWithScalingTopController hide call indicator force=false");
            p0(false, null);
            return true;
        }
        m0(this, false);
        udd.q("RootController", "hideWithScalingTopController call indicator already hidden force=false");
        return false;
    }

    @Override // defpackage.ygc
    public final sgc S() {
        return (sgc) this.Y.T0(this, x0[3]);
    }

    @Override // defpackage.ygc
    public final boolean b(CallIndicatorWidget callIndicatorWidget, boolean z) {
        if (s0().n() && l0(this, t0())) {
            m0(this, true);
            udd.q("RootController", "showTopController call indicator already shown.");
            return false;
        }
        udd.q("RootController", "showTopController show call indicator force=" + z + ".");
        o0(true, z, callIndicatorWidget);
        return true;
    }

    @Override // defpackage.ygc
    public final boolean l(CallIndicatorWidget callIndicatorWidget) {
        if (s0().n() && l0(this, t0())) {
            m0(this, true);
            udd.q("RootController", "showWithScalingTopController call indicator already shown.");
            return false;
        }
        udd.q("RootController", "showWithScalingTopController show call indicator force=false.");
        p0(true, callIndicatorWidget);
        return true;
    }

    public final void n0(boolean z, rr3 rr3Var) {
        String str = z ? "SHOW_ANIMATION_TAG" : "HIDE_ANIMATION_TAG";
        if (z && !s0().n() && rr3Var != null) {
            s0().R(n06.f(rr3Var, null, null));
        }
        t0().setTag(o1a.n, str);
        t0().setVisibility(0);
    }

    public final void o0(boolean z, boolean z2, rr3 rr3Var) {
        AnimatorSet animatorSet;
        int i = 2;
        AnimatorSet animatorSet2 = this.b;
        if (animatorSet2 != null && animatorSet2.isRunning() && (animatorSet = this.b) != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet3 = new AnimatorSet();
        n0(z, rr3Var);
        animatorSet3.setDuration(z2 ? 0L : 250L);
        int i2 = ((ync) ((m81) ((l81) this.a.getValue())).c.getValue()).c;
        lg7 lg7VarC = hwf.c();
        if (z) {
            lg7VarC.add(ObjectAnimator.ofFloat(t0(), (Property<az1, Float>) View.Y, t0().getY(), dh4.c().getDisplayMetrics().density * 0.0f));
            az1 az1VarR0 = r0();
            float y = r0().getY();
            ValueAnimator valueAnimatorOfPropertyValuesHolder = ValueAnimator.ofPropertyValuesHolder(PropertyValuesHolder.ofFloat("topMarginProp", y, (r0().getY() + a24.X(100 * dh4.c().getDisplayMetrics().density)) - i2));
            valueAnimatorOfPropertyValuesHolder.addUpdateListener(new gfc(y, az1VarR0));
            lg7VarC.add(valueAnimatorOfPropertyValuesHolder);
        } else {
            float f = 100;
            lg7VarC.add(ObjectAnimator.ofFloat(t0(), (Property<az1, Float>) View.Y, t0().getY(), -a24.X(dh4.c().getDisplayMetrics().density * f)));
            az1 az1VarR02 = r0();
            float y2 = r0().getY();
            ValueAnimator valueAnimatorOfPropertyValuesHolder2 = ValueAnimator.ofPropertyValuesHolder(PropertyValuesHolder.ofFloat("topMarginProp", y2, (r0().getY() - a24.X(f * dh4.c().getDisplayMetrics().density)) + i2));
            valueAnimatorOfPropertyValuesHolder2.addUpdateListener(new gfc(y2, az1VarR02));
            lg7VarC.add(valueAnimatorOfPropertyValuesHolder2);
        }
        animatorSet3.playTogether(hwf.a(lg7VarC));
        animatorSet3.addListener(new qs3(this, z, i));
        animatorSet3.start();
        this.b = animatorSet3;
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final void onActivityResumed(Activity activity) {
        super.onActivityResumed(activity);
        y3a y3aVarO = o2a.a.o();
        ifc ifcVar = new ifc(this, 0);
        y3aVarO.getClass();
        k77 k77Var = y3a.f[0];
        x3a x3aVar = y3aVarO.d;
        x3aVar.getClass();
        udd.q(x3a.class.getName(), "set new router");
        x3aVar.b = ifcVar;
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        jfc jfcVar = new jfc(viewGroup.getContext(), null);
        jfcVar.setId(nob.root_view_group);
        jfcVar.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -1));
        jfcVar.addView(r0());
        jfcVar.addView(t0());
        az1 az1VarB = x87.b(jfcVar.getContext());
        az1VarB.setId(nob.root_dialogs_container);
        jfcVar.addView(az1VarB, new nt3(-1, -1));
        jfcVar.onThemeChanged(km4.y0.n(jfcVar.getContext()).g());
        return jfcVar;
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        sgc childRouter = getChildRouter((ViewGroup) view.findViewById(nob.root_screen), "root:screen");
        childRouter.e = 1;
        childRouter.Q(true);
        k77[] k77VarArr = x0;
        k77 k77Var = k77VarArr[2];
        this.X.b = childRouter;
        C().a(this.w0);
        sgc childRouter2 = getChildRouter((ViewGroup) view.findViewById(nob.root_dialogs_container), "root:dialog");
        childRouter2.e = 3;
        childRouter2.Q(true);
        k77 k77Var2 = k77VarArr[3];
        this.Y.b = childRouter2;
        sgc childRouter3 = getChildRouter((ViewGroup) view.findViewById(nob.root_top_indicator), "root:topindicator");
        childRouter3.e = 1;
        childRouter3.Q(false);
        k77 k77Var3 = k77VarArr[4];
        this.Z.b = childRouter3;
        y3a y3aVarO = o2a.a.o();
        ifc ifcVar = new ifc(this, 1);
        y3aVarO.getClass();
        k77 k77Var4 = y3a.f[0];
        x3a x3aVar = y3aVarO.d;
        x3aVar.getClass();
        udd.q(x3a.class.getName(), "set new router");
        x3aVar.b = ifcVar;
    }

    public final void p0(boolean z, rr3 rr3Var) {
        AnimatorSet animatorSet;
        AnimatorSet animatorSet2 = this.b;
        if (animatorSet2 != null && animatorSet2.isRunning() && (animatorSet = this.b) != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet3 = new AnimatorSet();
        n0(z, rr3Var);
        KeyEvent.Callback callbackFindViewById = t0().findViewById(o1a.N);
        bi1 bi1Var = callbackFindViewById instanceof bi1 ? (bi1) callbackFindViewById : null;
        animatorSet3.setDuration(250L);
        lg7 lg7VarC = hwf.c();
        if (bi1Var != null) {
            bi1Var.h(lg7VarC, z, animatorSet3.getDuration());
        }
        animatorSet3.playTogether(hwf.a(lg7VarC));
        animatorSet3.addListener(new hfc(bi1Var, z, this));
        animatorSet3.start();
        this.b = animatorSet3;
    }

    public final void q0(boolean z) {
        KeyEvent.Callback callbackFindViewById = t0().findViewById(o1a.N);
        bi1 bi1Var = callbackFindViewById instanceof bi1 ? (bi1) callbackFindViewById : null;
        if (bi1Var != null) {
            bi1Var.a(z);
        }
        t0().setTag(o1a.n, null);
        t0().setVisibility(z ? 0 : 8);
        t0().setTranslationY(z ? dh4.c().getDisplayMetrics().density * 0.0f : -(dh4.c().getDisplayMetrics().density * 100.0f));
        u0(z);
        if (z || !s0().n()) {
            return;
        }
        s0().C();
        udd.q("RootController", "call indicator was destroyed");
    }

    public final az1 r0() {
        k77 k77Var = x0[0];
        return (az1) this.c.getValue();
    }

    @Override // defpackage.ygc
    public final int s() {
        ViewGroup.LayoutParams layoutParams = r0().getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            return marginLayoutParams.topMargin;
        }
        return 0;
    }

    public final sgc s0() {
        return (sgc) this.Z.T0(this, x0[4]);
    }

    public final az1 t0() {
        k77 k77Var = x0[1];
        return (az1) this.o.getValue();
    }

    public final void u0(boolean z) {
        int iX = z ? a24.X(100 * dh4.c().getDisplayMetrics().density) - ((ync) ((m81) ((l81) this.a.getValue())).c.getValue()).c : a24.X(0 * dh4.c().getDisplayMetrics().density);
        ViewGroup.LayoutParams layoutParams = r0().getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if ((marginLayoutParams != null ? marginLayoutParams.topMargin : 0) == iX) {
            return;
        }
        az1 az1VarR0 = r0();
        ViewGroup.LayoutParams layoutParams2 = az1VarR0.getLayoutParams();
        if (layoutParams2 == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
        marginLayoutParams2.topMargin = iX;
        az1VarR0.setLayoutParams(marginLayoutParams2);
    }
}
