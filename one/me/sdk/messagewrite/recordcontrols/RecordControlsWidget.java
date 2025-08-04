package one.me.sdk.messagewrite.recordcontrols;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.util.Property;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import defpackage.a24;
import defpackage.a4c;
import defpackage.ac2;
import defpackage.ag;
import defpackage.b4c;
import defpackage.cfe;
import defpackage.ck5;
import defpackage.d3c;
import defpackage.d78;
import defpackage.dh4;
import defpackage.e3;
import defpackage.ez3;
import defpackage.f4c;
import defpackage.fnd;
import defpackage.fz6;
import defpackage.g4c;
import defpackage.gnd;
import defpackage.h3c;
import defpackage.h4c;
import defpackage.hc9;
import defpackage.hwf;
import defpackage.i4c;
import defpackage.i7c;
import defpackage.ik5;
import defpackage.inc;
import defpackage.iq8;
import defpackage.j03;
import defpackage.j4c;
import defpackage.jjd;
import defpackage.jq8;
import defpackage.jr;
import defpackage.k4c;
import defpackage.k6b;
import defpackage.k77;
import defpackage.khb;
import defpackage.km4;
import defpackage.l4c;
import defpackage.lc3;
import defpackage.lg7;
import defpackage.m4b;
import defpackage.m4c;
import defpackage.m7c;
import defpackage.n0c;
import defpackage.n3a;
import defpackage.ob7;
import defpackage.p4c;
import defpackage.pae;
import defpackage.phc;
import defpackage.q60;
import defpackage.qod;
import defpackage.r1g;
import defpackage.rna;
import defpackage.ru3;
import defpackage.s59;
import defpackage.t0c;
import defpackage.t97;
import defpackage.taf;
import defpackage.urd;
import defpackage.vp8;
import defpackage.wia;
import defpackage.wq9;
import defpackage.wx3;
import defpackage.x54;
import defpackage.xs7;
import defpackage.xuf;
import defpackage.y3c;
import defpackage.y9a;
import defpackage.yl;
import defpackage.z2c;
import defpackage.z3c;
import defpackage.z3d;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import one.me.sdk.arch.Widget;
import one.me.sdk.messagewrite.MessageWriteWidget;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u0019\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0005\u0010\u000b¨\u0006\f"}, d2 = {"Lone/me/sdk/messagewrite/recordcontrols/RecordControlsWidget;", "Lone/me/sdk/arch/Widget;", "Llc3;", "Landroid/os/Bundle;", "args", "<init>", "(Landroid/os/Bundle;)V", "Linc;", "scopeId", "Lz2c;", "type", "(Ljava/lang/String;Lz2c;Lx54;)V", "message-write-widget_release"}, k = 1, mv = {2, 0, 0})
@SuppressLint({"ValidController"})
/* loaded from: classes2.dex */
public final class RecordControlsWidget extends Widget implements lc3 {
    public static final /* synthetic */ k77[] m1 = {new hc9(RecordControlsWidget.class, "parentScopeId", "getParentScopeId-IluPPks()Ljava/lang/String;"), m4b.g(m7c.a, RecordControlsWidget.class, "type", "getType()Lone/me/sdk/messagewrite/recordcontrols/RecordControlType;", 0), new khb(RecordControlsWidget.class, "rootView", "getRootView()Landroid/view/View;", 0), new khb(RecordControlsWidget.class, "recordingPanel", "getRecordingPanel()Landroid/view/View;", 0), new khb(RecordControlsWidget.class, "dotView", "getDotView()Landroid/view/View;", 0), new khb(RecordControlsWidget.class, "durationView", "getDurationView()Landroid/widget/TextView;", 0), new khb(RecordControlsWidget.class, "trashView", "getTrashView()Landroid/widget/ImageView;", 0), new khb(RecordControlsWidget.class, "cancelView", "getCancelView()Landroid/widget/TextView;", 0), new khb(RecordControlsWidget.class, "audioHandFreeRecordView", "getAudioHandFreeRecordView()Landroid/view/View;", 0), new khb(RecordControlsWidget.class, "waveContainer", "getWaveContainer()Landroid/view/View;", 0), new khb(RecordControlsWidget.class, "handFreeDotView", "getHandFreeDotView()Landroid/view/View;", 0), new khb(RecordControlsWidget.class, "playPauseListeningButton", "getPlayPauseListeningButton()Landroid/widget/ImageView;", 0), new khb(RecordControlsWidget.class, "handFreeDurationView", "getHandFreeDurationView()Landroid/widget/TextView;", 0), new khb(RecordControlsWidget.class, "waveView", "getWaveView()Lone/me/sdk/uikit/common/audiowave/AudioWaveRecordView;", 0), new khb(RecordControlsWidget.class, "removeButton", "getRemoveButton()Landroid/widget/ImageView;", 0), new khb(RecordControlsWidget.class, "pauseRecordingButton", "getPauseRecordingButton()Landroid/widget/ImageView;", 0), new khb(RecordControlsWidget.class, "playRecordingButton", "getPlayRecordingButton()Landroid/widget/ImageView;", 0), new khb(RecordControlsWidget.class, "actionViewContainer", "getActionViewContainer()Landroid/view/View;", 0), new khb(RecordControlsWidget.class, "actionViewBgContainer", "getActionViewBgContainer()Landroid/view/View;", 0), new khb(RecordControlsWidget.class, "actionViewBackground", "getActionViewBackground()Landroid/view/View;", 0), new khb(RecordControlsWidget.class, "actionView", "getActionView()Landroid/widget/ImageView;", 0), new khb(RecordControlsWidget.class, "lockView", "getLockView()Landroid/view/View;", 0), new hc9(RecordControlsWidget.class, "prepareDataAndOnPauseWaveJob", "getPrepareDataAndOnPauseWaveJob()Lkotlinx/coroutines/Job;")};
    public static final fz6 n1 = new fz6(0, 135, 1);
    public static final fz6 o1 = new fz6(135, 275, 1);
    public final n0c A0;
    public final n0c B0;
    public final n0c C0;
    public final n0c D0;
    public final n0c E0;
    public final n0c F0;
    public final n0c G0;
    public final n0c H0;
    public final n0c I0;
    public final n0c J0;
    public final n0c K0;
    public final n0c L0;
    public final n0c M0;
    public final n0c N0;
    public final t97 O0;
    public final t97 P0;
    public final t97 Q0;
    public final t97 R0;
    public final t97 S0;
    public final t97 T0;
    public final t97 U0;
    public final t97 V0;
    public final t97 W0;
    public final t97 X;
    public final t97 X0;
    public final n0c Y;
    public final t97 Y0;
    public final n0c Z;
    public wia Z0;
    public final jr a;
    public wia a1;
    public final t97 b;
    public float b1;
    public final t97 c;
    public float c1;
    public fnd d1;
    public qod e1;
    public final e3 f1;
    public AnimatorSet g1;
    public AnimatorSet h1;
    public AnimatorSet i1;
    public AnimatorSet j1;
    public AnimatorSet k1;
    public AnimatorSet l1;
    public final t97 o;
    public final n0c w0;
    public final n0c x0;
    public final n0c y0;
    public final n0c z0;

    public RecordControlsWidget(String str, z2c z2cVar, x54 x54Var) {
        this(jjd.j(new wia(Widget.ARG_SCOPE_ID, new inc(str)), new wia("arg_key_type", z2cVar)));
    }

    public static final j03 l0(RecordControlsWidget recordControlsWidget) {
        Object parentController = recordControlsWidget.getParentController();
        if (parentController instanceof j03) {
            return (j03) parentController;
        }
        return null;
    }

    public static final View m0(RecordControlsWidget recordControlsWidget) {
        recordControlsWidget.getClass();
        return (View) recordControlsWidget.Z.T0(recordControlsWidget, m1[3]);
    }

    public static final void n0(RecordControlsWidget recordControlsWidget) {
        wia wiaVar = recordControlsWidget.a1;
        if (wiaVar != null) {
            recordControlsWidget.B0().setTranslationX(((Number) wiaVar.a).floatValue());
            recordControlsWidget.B0().setTranslationY(((Number) wiaVar.b).floatValue());
        }
        wia wiaVar2 = recordControlsWidget.Z0;
        if (wiaVar2 != null) {
            recordControlsWidget.t0().setX(((Number) wiaVar2.a).floatValue());
            recordControlsWidget.t0().setY(((Number) wiaVar2.b).floatValue());
        }
        recordControlsWidget.Z0 = null;
        recordControlsWidget.a1 = null;
    }

    public static final void o0(RecordControlsWidget recordControlsWidget) {
        recordControlsWidget.getClass();
        AnimatorSet animatorSet = new AnimatorSet();
        recordControlsWidget.l1 = animatorSet;
        animatorSet.playTogether(z3d.e(recordControlsWidget.z0(), View.ALPHA, 1.0f, 0.0f, 1000L, 1000L, 2, -1));
        AnimatorSet animatorSet2 = recordControlsWidget.l1;
        if (animatorSet2 != null) {
            animatorSet2.addListener(new f4c(recordControlsWidget, 13));
        }
        AnimatorSet animatorSet3 = recordControlsWidget.l1;
        if (animatorSet3 != null) {
            animatorSet3.start();
        }
    }

    public final TextView A0() {
        return (TextView) this.E0.T0(this, m1[12]);
    }

    public final View B0() {
        return (View) this.N0.T0(this, m1[21]);
    }

    public final vp8 C0() {
        Object parentController = getParentController();
        if (parentController instanceof vp8) {
            return (vp8) parentController;
        }
        return null;
    }

    public final Drawable D0() {
        return (Drawable) this.Q0.getValue();
    }

    public final ImageView E0() {
        return (ImageView) this.H0.T0(this, m1[15]);
    }

    public final ImageView F0() {
        return (ImageView) this.D0.T0(this, m1[11]);
    }

    @Override // defpackage.lc3
    public final void G() {
        L0().y();
    }

    public final ImageView G0() {
        return (ImageView) this.I0.T0(this, m1[16]);
    }

    public final ImageView H0() {
        return (ImageView) this.G0.T0(this, m1[14]);
    }

    public final View I0() {
        return (View) this.Y.T0(this, m1[2]);
    }

    public final ImageView J0() {
        return (ImageView) this.y0.T0(this, m1[6]);
    }

    public final z2c K0() {
        k77 k77Var = m1[1];
        return (z2c) this.a.a(this);
    }

    public final y3c L0() {
        return (y3c) this.c.getValue();
    }

    public final GradientDrawable M0() {
        return (GradientDrawable) this.V0.getValue();
    }

    public final q60 N0() {
        return (q60) this.F0.T0(this, m1[13]);
    }

    public final void O0() {
        AnimatorSet animatorSet = this.h1;
        if (animatorSet != null && animatorSet.isRunning()) {
            AnimatorSet animatorSet2 = this.h1;
            if (animatorSet2 != null) {
                animatorSet2.end();
            }
            AnimatorSet animatorSet3 = this.h1;
            if (animatorSet3 != null) {
                animatorSet3.cancel();
            }
        }
        AnimatorSet animatorSet4 = this.k1;
        if (animatorSet4 != null) {
            animatorSet4.cancel();
        }
        this.h1 = new AnimatorSet();
        lg7 lg7VarC = hwf.c();
        ValueAnimator duration = ValueAnimator.ofInt(a24.X(48 * dh4.c().getDisplayMetrics().density), a24.X(96 * dh4.c().getDisplayMetrics().density)).setDuration(300L);
        duration.addUpdateListener(new z3c(this, 7));
        lg7VarC.add(duration);
        View viewU0 = u0();
        Property property = View.ALPHA;
        lg7VarC.add(z3d.f(viewU0, property, 0.0f, 1.0f, 300L, 0L, 112));
        ImageView imageViewH0 = H0();
        Property property2 = View.TRANSLATION_Y;
        lg7VarC.add(z3d.f(imageViewH0, property2, dh4.c().getDisplayMetrics().density * 48.0f, 0.0f, 300L, 0L, 112));
        lg7VarC.add(z3d.f(H0(), property, 0.0f, 1.0f, 150L, 150L, 96));
        lg7VarC.add(z3d.f(E0(), property2, dh4.c().getDisplayMetrics().density * 48.0f, 0.0f, 300L, 0L, 112));
        lg7VarC.add(z3d.f(E0(), property, 0.0f, 1.0f, 150L, 150L, 96));
        lg7VarC.add(z3d.f(w0(), property, w0().getAlpha(), 0.0f, 150L, 0L, 112));
        lg7VarC.add(z3d.f(w0(), property2, 0.0f, dh4.c().getDisplayMetrics().density * 48.0f, 300L, 0L, 112));
        lg7VarC.add(z3d.f(x0(), property, 1.0f, 0.0f, 150L, 0L, 112));
        lg7VarC.add(z3d.f(x0(), property2, 0.0f, dh4.c().getDisplayMetrics().density * 48.0f, 300L, 0L, 112));
        lg7VarC.add(z3d.f(v0(), property, v0().getAlpha(), 0.0f, 150L, 0L, 112));
        lg7VarC.add(z3d.f(v0(), property2, v0().getTranslationY(), dh4.c().getDisplayMetrics().density * 48.0f, 300L, 0L, 112));
        wia wiaVar = this.a1;
        lg7VarC.add(z3d.f(B0(), property2, B0().getTranslationY(), wiaVar != null ? ((Number) wiaVar.b).floatValue() : 0.0f, 300L, 0L, 112));
        lg7VarC.add(z3d.f(B0(), property, 1.0f, 0.0f, 300L, 0L, 112));
        lg7VarC.add(z3d.f(t0(), property2, t0().getTranslationY(), 0.0f, 150L, 0L, 112));
        lg7VarC.addAll(z3d.M(s0(), 1.0f, a24.X(36 * dh4.c().getDisplayMetrics().density) / (dh4.c().getDisplayMetrics().density * 84.0f), 300L, 0L));
        lg7 lg7VarA = hwf.a(lg7VarC);
        AnimatorSet animatorSet5 = this.h1;
        if (animatorSet5 != null) {
            animatorSet5.addListener(new f4c(this, 6));
        }
        AnimatorSet animatorSet6 = this.h1;
        if (animatorSet6 != null) {
            animatorSet6.addListener(new f4c(this, 5));
        }
        AnimatorSet animatorSet7 = this.h1;
        if (animatorSet7 != null) {
            animatorSet7.setInterpolator(y0());
        }
        AnimatorSet animatorSet8 = this.h1;
        if (animatorSet8 != null) {
            animatorSet8.playTogether(lg7VarA);
        }
        AnimatorSet animatorSet9 = this.h1;
        if (animatorSet9 != null) {
            animatorSet9.start();
        }
    }

    public final void P0() {
        AnimatorSet animatorSet = this.h1;
        if (animatorSet != null && animatorSet.isRunning()) {
            AnimatorSet animatorSet2 = this.h1;
            if (animatorSet2 != null) {
                animatorSet2.end();
            }
            AnimatorSet animatorSet3 = this.h1;
            if (animatorSet3 != null) {
                animatorSet3.cancel();
            }
        }
        this.h1 = new AnimatorSet();
        lg7 lg7VarC = hwf.c();
        lg7VarC.addAll(z3d.M(E0(), 1.0f, 0.5f, 150L, 0L));
        ImageView imageViewE0 = E0();
        Property property = View.ALPHA;
        lg7VarC.add(z3d.f(imageViewE0, property, 1.0f, 0.0f, 150L, 0L, 112));
        lg7VarC.addAll(z3d.M(z0(), 1.0f, 0.5f, 150L, 0L));
        lg7VarC.add(z3d.f(z0(), property, 1.0f, 0.0f, 150L, 0L, 112));
        lg7VarC.addAll(z3d.M(G0(), 0.5f, 1.0f, 150L, 50L));
        lg7VarC.add(z3d.f(G0(), property, 0.0f, 1.0f, 150L, 50L, 96));
        lg7VarC.addAll(z3d.M(F0(), 0.5f, 1.0f, 150L, 50L));
        lg7VarC.add(z3d.f(F0(), property, 0.5f, 1.0f, 150L, 50L, 96));
        s59 s59Var = km4.y0;
        cfe text = s59Var.r(q0()).getText();
        s59Var.r(q0());
        ValueAnimator valueAnimatorOfArgb = ValueAnimator.ofArgb(text.e, -1);
        valueAnimatorOfArgb.setDuration(150L);
        valueAnimatorOfArgb.setStartDelay(50L);
        valueAnimatorOfArgb.addUpdateListener(new z3c(this, 1));
        lg7VarC.add(valueAnimatorOfArgb);
        s59Var.r(x0()).b().a.getClass();
        int iG = r1g.G(-16745729, 0.08f);
        s59Var.r(x0());
        ValueAnimator valueAnimatorOfArgb2 = ValueAnimator.ofArgb(iG, -16745729);
        valueAnimatorOfArgb2.setDuration(150L);
        valueAnimatorOfArgb2.setStartDelay(50L);
        valueAnimatorOfArgb2.addUpdateListener(new z3c(this, 2));
        lg7VarC.add(valueAnimatorOfArgb2);
        i7c i7cVar = new i7c();
        s59Var.r(x0());
        int iG2 = r1g.G(-16745729, 0.5f);
        s59Var.r(x0());
        ValueAnimator valueAnimatorOfArgb3 = ValueAnimator.ofArgb(iG2, r1g.G(-1, 0.5f));
        valueAnimatorOfArgb3.setDuration(150L);
        valueAnimatorOfArgb3.setStartDelay(50L);
        valueAnimatorOfArgb3.addUpdateListener(new yl(i7cVar, 5, this));
        lg7VarC.add(valueAnimatorOfArgb3);
        lg7 lg7VarA = hwf.a(lg7VarC);
        AnimatorSet animatorSet4 = this.h1;
        if (animatorSet4 != null) {
            animatorSet4.addListener(new f4c(this, 8));
        }
        AnimatorSet animatorSet5 = this.h1;
        if (animatorSet5 != null) {
            animatorSet5.addListener(new f4c(this, 7));
        }
        AnimatorSet animatorSet6 = this.h1;
        if (animatorSet6 != null) {
            animatorSet6.setInterpolator(y0());
        }
        AnimatorSet animatorSet7 = this.h1;
        if (animatorSet7 != null) {
            animatorSet7.playTogether(lg7VarA);
        }
        AnimatorSet animatorSet8 = this.h1;
        if (animatorSet8 != null) {
            animatorSet8.start();
        }
    }

    public final void Q0(boolean z) {
        AnimatorSet animatorSet = this.h1;
        if (animatorSet != null && animatorSet.isRunning()) {
            AnimatorSet animatorSet2 = this.h1;
            if (animatorSet2 != null) {
                animatorSet2.end();
            }
            AnimatorSet animatorSet3 = this.h1;
            if (animatorSet3 != null) {
                animatorSet3.cancel();
            }
        }
        this.h1 = new AnimatorSet();
        lg7 lg7VarC = hwf.c();
        View viewW0 = w0();
        Property property = View.ALPHA;
        lg7VarC.add(z3d.f(viewW0, property, 0.0f, 1.0f, 300L, 150L, 96));
        View viewW02 = w0();
        Property property2 = View.TRANSLATION_X;
        lg7VarC.add(z3d.f(viewW02, property2, dh4.c().getDisplayMetrics().density * 72.0f, 0.0f, 300L, 150L, 96));
        lg7VarC.add(z3d.f(x0(), property, 0.0f, 1.0f, 300L, 150L, 96));
        lg7VarC.add(z3d.f(x0(), property2, dh4.c().getDisplayMetrics().density * 72.0f, 0.0f, 300L, 150L, 96));
        lg7VarC.add(z3d.f(v0(), property, 0.0f, 1.0f, 250L, 250L, 96));
        lg7VarC.add(z3d.f(v0(), property2, dh4.c().getDisplayMetrics().density * 70.0f, 0.0f, 300L, 200L, 96));
        lg7VarC.add(z3d.f(B0(), property, 0.0f, 1.0f, 150L, 250L, 96));
        wia wiaVar = this.a1;
        lg7VarC.add(z3d.f(B0(), View.TRANSLATION_Y, (-48) - (dh4.c().getDisplayMetrics().density * 2.0f), wiaVar != null ? ((Number) wiaVar.b).floatValue() : 0.0f, 200L, 200L, 96));
        s59 s59Var = km4.y0;
        int i = s59Var.r(q0()).a().o().e.g;
        s59Var.r(q0()).a().o().e.getClass();
        ValueAnimator valueAnimatorOfArgb = ValueAnimator.ofArgb(i, -1);
        valueAnimatorOfArgb.setStartDelay(150L);
        valueAnimatorOfArgb.setDuration(300L);
        valueAnimatorOfArgb.addUpdateListener(new z3c(this, 8));
        lg7VarC.add(valueAnimatorOfArgb);
        lg7VarC.addAll(z3d.M(s0(), 0.0f, 1.0f, 300L, 100L));
        lg7VarC.add(z3d.f(s0(), property, 0.0f, 1.0f, 300L, 100L, 96));
        lg7 lg7VarA = hwf.a(lg7VarC);
        AnimatorSet animatorSet4 = this.h1;
        if (animatorSet4 != null) {
            animatorSet4.setInterpolator(y0());
        }
        AnimatorSet animatorSet5 = this.h1;
        if (animatorSet5 != null) {
            animatorSet5.playTogether(lg7VarA);
        }
        AnimatorSet animatorSet6 = this.h1;
        if (animatorSet6 != null) {
            animatorSet6.addListener(new f4c(this, 11));
        }
        AnimatorSet animatorSet7 = this.h1;
        if (animatorSet7 != null) {
            animatorSet7.addListener(new ag(this, z));
        }
        vp8 vp8VarC0 = C0();
        AnimatorSet animatorSet8 = null;
        if (vp8VarC0 != null) {
            MessageWriteWidget messageWriteWidget = (MessageWriteWidget) vp8VarC0;
            if (messageWriteWidget.getView() != null) {
                jq8 jq8VarP0 = messageWriteWidget.p0();
                jq8VarP0.getClass();
                AnimatorSet animatorSet9 = new AnimatorSet();
                lg7 lg7VarC2 = hwf.c();
                lg7VarC2.add(z3d.f(jq8VarP0.c, property2, 0.0f, dh4.c().getDisplayMetrics().density * (-74.0f), 300L, 0L, 112));
                lg7VarC2.add(z3d.f(jq8VarP0.c, property, 1.0f, 0.0f, 300L, 0L, 112));
                ImageView imageView = jq8VarP0.b;
                lg7VarC2.add(z3d.f(imageView, property2, 0.0f, dh4.c().getDisplayMetrics().density * (-74.0f), 300L, 0L, 112));
                lg7VarC2.add(z3d.f(imageView, property, 1.0f, 0.0f, 300L, 0L, 112));
                t97 t97Var = jq8VarP0.w0;
                if (t97Var.a()) {
                    lg7VarC2.add(z3d.f((View) t97Var.getValue(), property, 1.0f, 0.0f, 200L, 0L, 112));
                    lg7VarC2.addAll(z3d.M((View) t97Var.getValue(), 1.0f, 0.0f, 300L, 0L));
                }
                t97 t97Var2 = jq8VarP0.A0;
                if (t97Var2.a()) {
                    lg7VarC2.add(z3d.f((View) t97Var2.getValue(), property, 1.0f, 0.0f, 200L, 0L, 112));
                    lg7VarC2.addAll(z3d.M((View) t97Var2.getValue(), 1.0f, 0.0f, 300L, 0L));
                }
                lg7 lg7VarA2 = hwf.a(lg7VarC2);
                animatorSet9.addListener(new iq8(jq8VarP0, 6));
                animatorSet9.playTogether(lg7VarA2);
                animatorSet8 = animatorSet9;
            }
        }
        AnimatorSet animatorSet10 = this.h1;
        if (animatorSet10 != null) {
            animatorSet10.playTogether(animatorSet8);
        }
        AnimatorSet animatorSet11 = this.h1;
        if (animatorSet11 != null) {
            animatorSet11.start();
        }
    }

    public final void R0() {
        qod qodVar = this.e1;
        if (qodVar != null) {
            qodVar.cancel((CancellationException) null);
        }
        this.e1 = null;
        AnimatorSet animatorSet = this.g1;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        r0().setScaleX(1.0f);
        r0().setScaleY(1.0f);
    }

    public final void S0() {
        t0c t0cVar = L0().E0;
        this.f1.o1(this, m1[22], xs7.D(getViewLifecycleScope(), ((n3a) ((pae) this.X.getValue())).a(), ru3.b, new p4c(null, this, t0cVar != null ? (byte[]) t0cVar.a.getValue() : null)));
    }

    @Override // defpackage.lc3
    public final void i(int i, Bundle bundle) {
        if (i != 1) {
            if (i != 2) {
                return;
            }
            L0().y();
        } else {
            h3c h3cVar = (h3c) this.b.getValue();
            taf.o(h3cVar.b, d3c.a);
        }
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final void onActivityPaused(Activity activity) {
        super.onActivityPaused(activity);
        L0().t();
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        FrameLayout frameLayout = new FrameLayout(getContext());
        frameLayout.setId(y9a.f);
        float f = 48;
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, a24.X(dh4.c().getDisplayMetrics().density * f)));
        frameLayout.setClipChildren(false);
        frameLayout.setVisibility(4);
        a4c a4cVar = new a4c(this, 0);
        LinearLayout linearLayout = new LinearLayout(frameLayout.getContext());
        linearLayout.setId(y9a.p);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, a24.X(dh4.c().getDisplayMetrics().density * f));
        layoutParams.gravity = 80;
        linearLayout.setLayoutParams(layoutParams);
        linearLayout.setVisibility(4);
        linearLayout.setClickable(true);
        linearLayout.setFocusable(true);
        linearLayout.setMinimumHeight(48);
        linearLayout.setOrientation(0);
        linearLayout.setBackgroundColor(0);
        a4cVar.invoke(linearLayout);
        frameLayout.addView(linearLayout);
        a4c a4cVar2 = new a4c(this, 1);
        FrameLayout frameLayout2 = new FrameLayout(frameLayout.getContext());
        frameLayout2.setId(y9a.e);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, a24.X(96 * dh4.c().getDisplayMetrics().density));
        layoutParams2.gravity = 80;
        frameLayout2.setLayoutParams(layoutParams2);
        frameLayout2.setVisibility(4);
        frameLayout2.setClickable(true);
        frameLayout2.setFocusable(true);
        int i = 3;
        urd.B(new d78(i, 0 == true ? 1 : 0, 2), frameLayout2);
        a4cVar2.invoke(frameLayout2);
        frameLayout.addView(frameLayout2);
        a4c a4cVar3 = new a4c(this, 2);
        FrameLayout frameLayout3 = new FrameLayout(frameLayout.getContext());
        frameLayout3.setId(y9a.d);
        float f2 = 84;
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams((int) (a24.X(dh4.c().getDisplayMetrics().density * f2) * 1.45f), (int) (a24.X(f2 * dh4.c().getDisplayMetrics().density) * 1.45f));
        layoutParams3.gravity = 85;
        float f3 = -37;
        layoutParams3.setMargins(0, 0, a24.X(dh4.c().getDisplayMetrics().density * f3), a24.X(f3 * dh4.c().getDisplayMetrics().density));
        frameLayout3.setLayoutParams(layoutParams3);
        frameLayout3.setVisibility(4);
        a4cVar3.invoke(frameLayout3);
        frameLayout.addView(frameLayout3);
        ImageView imageView = new ImageView(frameLayout.getContext());
        imageView.setId(y9a.l);
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(a24.X(40 * dh4.c().getDisplayMetrics().density), a24.X(52 * dh4.c().getDisplayMetrics().density));
        layoutParams4.gravity = 8388693;
        imageView.setLayoutParams(layoutParams4);
        imageView.setTranslationX(dh4.c().getDisplayMetrics().density * (-4.0f));
        imageView.setTranslationY((-a24.X(f * dh4.c().getDisplayMetrics().density)) - (dh4.c().getDisplayMetrics().density * 50.0f));
        float f4 = 6;
        float f5 = 12;
        imageView.setPadding(a24.X(dh4.c().getDisplayMetrics().density * f4), a24.X(dh4.c().getDisplayMetrics().density * f5), a24.X(f4 * dh4.c().getDisplayMetrics().density), a24.X(f5 * dh4.c().getDisplayMetrics().density));
        imageView.setImageResource(phc.P0);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(dh4.c().getDisplayMetrics().density * 100.0f);
        imageView.setBackground(gradientDrawable);
        imageView.setVisibility(8);
        urd.B(new ac2(i, 0 == true ? 1 : 0, 5), imageView);
        frameLayout.addView(imageView);
        ViewParent parent = frameLayout.getParent();
        ViewGroup viewGroup2 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup2 != null) {
            viewGroup2.setClipChildren(false);
        }
        return frameLayout;
    }

    @Override // defpackage.rr3
    public final void onDestroyView(View view) {
        this.d1 = null;
    }

    @Override // defpackage.rr3
    public final void onDetach(View view) {
        super.onDetach(view);
        AnimatorSet animatorSet = this.h1;
        if (animatorSet != null) {
            animatorSet.end();
        }
        p0();
        L0().t();
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        ik5 ik5Var = new ik5(L0().B0, 2);
        ob7 ob7Var = ob7.o;
        ez3.N(new ck5(wx3.e(ik5Var, getViewLifecycleOwner().R(), ob7Var), new g4c(null, this), 5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(new ik5(L0().D0, 2), getViewLifecycleOwner().R(), ob7Var), new h4c(null, this), 5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(L0().F0, getViewLifecycleOwner().R(), ob7Var), new i4c(null, this), 5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(L0().G0, getViewLifecycleOwner().R(), ob7Var), new j4c(null, this), 5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(L0().H0, getViewLifecycleOwner().R(), ob7Var), new k4c(null, this), 5), getViewLifecycleScope());
        t0c t0cVar = L0().E0;
        if (t0cVar != null) {
            ez3.N(new ck5(wx3.e(t0cVar, getViewLifecycleOwner().R(), ob7Var), new l4c(null, this), 5), getViewLifecycleScope());
        }
        ez3.N(new ck5(wx3.e(((h3c) this.b.getValue()).c, getViewLifecycleOwner().R(), ob7Var), new m4c(null, this), 5), getViewLifecycleScope());
        fnd fndVar = new fnd(B0(), fnd.p);
        gnd gndVar = new gnd();
        fndVar.m = gndVar;
        gndVar.b(200.0f);
        fndVar.m.a(0.75f);
        this.d1 = fndVar;
    }

    public final void p0() {
        AnimatorSet animatorSet = this.i1;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = this.j1;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        AnimatorSet animatorSet3 = this.k1;
        if (animatorSet3 != null) {
            animatorSet3.cancel();
        }
        AnimatorSet animatorSet4 = this.l1;
        if (animatorSet4 != null) {
            animatorSet4.cancel();
        }
        AnimatorSet animatorSet5 = this.g1;
        if (animatorSet5 != null) {
            animatorSet5.cancel();
        }
        AnimatorSet animatorSet6 = this.h1;
        if (animatorSet6 != null) {
            animatorSet6.cancel();
        }
        R0();
    }

    public final ImageView q0() {
        return (ImageView) this.M0.T0(this, m1[20]);
    }

    public final View r0() {
        return (View) this.L0.T0(this, m1[19]);
    }

    public final View s0() {
        return (View) this.K0.T0(this, m1[18]);
    }

    public final View t0() {
        return (View) this.J0.T0(this, m1[17]);
    }

    public final View u0() {
        return (View) this.A0.T0(this, m1[8]);
    }

    public final TextView v0() {
        return (TextView) this.z0.T0(this, m1[7]);
    }

    public final View w0() {
        return (View) this.w0.T0(this, m1[4]);
    }

    public final TextView x0() {
        return (TextView) this.x0.T0(this, m1[5]);
    }

    public final PathInterpolator y0() {
        return (PathInterpolator) this.Y0.getValue();
    }

    public final View z0() {
        return (View) this.C0.T0(this, m1[10]);
    }

    public RecordControlsWidget(Bundle bundle) {
        super(bundle, 0, 2, null);
        jr jrVar = new jr(inc.class, Widget.ARG_SCOPE_ID);
        this.a = new jr(z2c.class, "arg_key_type");
        k77 k77Var = m1[0];
        this.b = m40getSharedViewModelcp94BC8(((inc) jrVar.a(this)).a, h3c.class, null);
        this.c = createViewModelLazy(y3c.class, new wq9(20, new b4c(this, 2)));
        this.o = rna.a.b();
        this.X = xuf.a.getAccessor().d(pae.class);
        this.Y = viewBinding(y9a.f);
        this.Z = viewBinding(y9a.p);
        this.w0 = viewBinding(y9a.h);
        this.x0 = viewBinding(y9a.i);
        this.y0 = viewBinding(y9a.r);
        this.z0 = viewBinding(y9a.g);
        this.A0 = viewBinding(y9a.e);
        this.B0 = viewBinding(y9a.s);
        this.C0 = viewBinding(y9a.j);
        this.D0 = viewBinding(y9a.n);
        this.E0 = viewBinding(y9a.k);
        this.F0 = viewBinding(y9a.t);
        this.G0 = viewBinding(y9a.q);
        this.H0 = viewBinding(y9a.m);
        this.I0 = viewBinding(y9a.o);
        this.J0 = viewBinding(y9a.d);
        this.K0 = viewBinding(y9a.c);
        this.L0 = viewBinding(y9a.b);
        this.M0 = viewBinding(y9a.a);
        this.N0 = viewBinding(y9a.l);
        this.O0 = ez3.O(3, new b4c(this, 3));
        this.P0 = ez3.O(3, new b4c(this, 4));
        this.Q0 = ez3.O(3, new b4c(this, 5));
        this.R0 = ez3.O(3, new b4c(this, 6));
        this.S0 = ez3.O(3, new b4c(this, 7));
        this.T0 = ez3.O(3, new k6b(19));
        this.U0 = ez3.O(3, new k6b(20));
        this.V0 = ez3.O(3, new k6b(21));
        this.W0 = ez3.O(3, new k6b(22));
        this.X0 = ez3.O(3, new k6b(23));
        this.Y0 = ez3.O(3, new k6b(24));
        this.c1 = 1.0f;
        this.f1 = hwf.t();
    }
}
