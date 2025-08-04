package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Point;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import one.me.calls.ui.ui.call.panels.CallTopPanelWidget;

/* loaded from: classes.dex */
public final class hl1 extends ConstraintLayout {
    public static final /* synthetic */ int Z0 = 0;
    public gl1 K0;
    public Boolean L0;
    public final t97 M0;
    public jme N0;
    public AnimatorSet O0;
    public final Handler P0;
    public final b Q0;
    public gme R0;
    public final TextView S0;
    public final TextView T0;
    public final dgc U0;
    public final dgc V0;
    public final ViewStub W0;
    public final t97 X0;
    public Boolean Y0;

    public hl1(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.M0 = ez3.O(3, new di1(10));
        this.P0 = new Handler(Looper.getMainLooper());
        this.Q0 = new b(22, this);
        dgc dgcVar = new dgc(context, null);
        dgcVar.setId(uob.call_collapsing);
        dgcVar.y(cnb.ic_down_chevron_24, -855638017);
        dgcVar.setAccessibility(Integer.valueOf(ftb.call_collapsing_accessibility));
        yfc yfcVar = yfc.a;
        dgcVar.setMode(yfcVar);
        final int i = 0;
        dgcVar.setListener(new agc(this) { // from class: fl1
            public final /* synthetic */ hl1 b;

            {
                this.b = this;
            }

            @Override // defpackage.agc
            public final void b() {
                hl1 hl1Var = this.b;
                switch (i) {
                    case 0:
                        gl1 gl1Var = hl1Var.K0;
                        if (gl1Var != null) {
                            k77[] k77VarArr = CallTopPanelWidget.o;
                            taf.o(((CallTopPanelWidget) ((lhd) gl1Var).b).m0().b.Q0, eh1.C);
                            break;
                        }
                        break;
                    default:
                        gl1 gl1Var2 = hl1Var.K0;
                        if (gl1Var2 != null) {
                            k77[] k77VarArr2 = CallTopPanelWidget.o;
                            taf.o(((CallTopPanelWidget) ((lhd) gl1Var2).b).m0().b.Q0, sh1.C);
                            break;
                        }
                        break;
                }
            }
        });
        float f = 40;
        dgcVar.setImageSize(new zfc(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(dh4.c().getDisplayMetrics().density * f)));
        dgcVar.setLayoutParams(new re3(-2, -2));
        float f2 = 3;
        dgcVar.setButtonPadding(a24.X(dh4.c().getDisplayMetrics().density * f2));
        TextView textView = new TextView(context);
        textView.setId(uob.call_name);
        textView.setGravity(8388611);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setMaxLines(1);
        nte.i.b(textView, yq4.b);
        textView.setTextColor(-855638017);
        textView.setVisibility(8);
        this.S0 = textView;
        TextView textView2 = new TextView(context);
        textView2.setId(uob.call_status);
        textView2.setEllipsize(truncateAt);
        textView2.setMaxLines(1);
        textView2.setGravity(8388611);
        nte.o.b(textView2, yq4.b);
        textView2.setTextColor(-1107296257);
        textView2.setVisibility(8);
        this.T0 = textView2;
        dgc dgcVar2 = new dgc(context, null);
        dgcVar2.setId(o1a.h0);
        dgcVar2.setMode(yfcVar);
        dgcVar2.y(n1a.n0, -855638017);
        dgcVar2.setAccessibility(Integer.valueOf(r1a.j0));
        dgcVar2.setListener(new j9(this, 9, dgcVar2));
        dgcVar2.setButtonPadding(a24.X(dh4.c().getDisplayMetrics().density * f2));
        dgcVar2.setImageSize(new zfc(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(dh4.c().getDisplayMetrics().density * f)));
        dgcVar2.setLayoutParams(new re3(-2, -2));
        this.U0 = dgcVar2;
        dgc dgcVar3 = new dgc(context, null);
        dgcVar3.setId(o1a.n1);
        dgcVar3.y(n1a.x, -855638017);
        dgcVar3.setAccessibility(Integer.valueOf(r1a.G1));
        dgcVar3.setMode(yfcVar);
        dgcVar3.setButtonPadding(a24.X(f2 * dh4.c().getDisplayMetrics().density));
        dgcVar3.setImageSize(new zfc(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(dh4.c().getDisplayMetrics().density * f)));
        dgcVar3.setLayoutParams(new re3(-2, -2));
        final int i2 = 1;
        dgcVar3.setListener(new agc(this) { // from class: fl1
            public final /* synthetic */ hl1 b;

            {
                this.b = this;
            }

            @Override // defpackage.agc
            public final void b() {
                hl1 hl1Var = this.b;
                switch (i2) {
                    case 0:
                        gl1 gl1Var = hl1Var.K0;
                        if (gl1Var != null) {
                            k77[] k77VarArr = CallTopPanelWidget.o;
                            taf.o(((CallTopPanelWidget) ((lhd) gl1Var).b).m0().b.Q0, eh1.C);
                            break;
                        }
                        break;
                    default:
                        gl1 gl1Var2 = hl1Var.K0;
                        if (gl1Var2 != null) {
                            k77[] k77VarArr2 = CallTopPanelWidget.o;
                            taf.o(((CallTopPanelWidget) ((lhd) gl1Var2).b).m0().b.Q0, sh1.C);
                            break;
                        }
                        break;
                }
            }
        });
        this.V0 = dgcVar3;
        this.X0 = ez3.O(3, new x2(context, 15, this));
        setLayoutParams(new re3(-1, -2));
        int iX = a24.X(f * dh4.c().getDisplayMetrics().density);
        ViewStub viewStub = new ViewStub(context);
        viewStub.setId(o1a.g0);
        this.W0 = viewStub;
        addView(dgcVar, iX, iX);
        addView(textView, 0, -2);
        addView(textView2, 0, -2);
        addView(dgcVar2, iX, iX);
        addView(viewStub, iX, iX);
        addView(dgcVar3, iX, iX);
        bf3 bf3VarP = a06.p(this);
        int id = dgcVar.getId();
        bf3VarP.d(id, 6, 0, 6);
        bf3VarP.d(id, 3, 0, 3);
        bf3VarP.d(id, 4, 0, 4);
        int id2 = textView.getId();
        bf3VarP.d(id2, 6, dgcVar.getId(), 7);
        float f3 = 12;
        new hw9(bf3VarP, 6, id2, 4).e(a24.X(dh4.c().getDisplayMetrics().density * f3));
        bf3VarP.d(id2, 3, dgcVar.getId(), 3);
        bf3VarP.d(id2, 4, textView2.getId(), 3);
        bf3VarP.d(id2, 7, dgcVar3.getId(), 6);
        new hw9(bf3VarP, 7, id2, 4).e(a24.X(f3 * dh4.c().getDisplayMetrics().density));
        bf3VarP.g(id2).d.l0 = true;
        bf3VarP.g(id2).d.W = 2;
        int id3 = textView2.getId();
        bf3VarP.d(id3, 6, textView.getId(), 6);
        bf3VarP.d(id3, 3, textView.getId(), 4);
        bf3VarP.d(id3, 7, textView.getId(), 7);
        bf3VarP.d(id3, 4, dgcVar.getId(), 4);
        bf3VarP.g(id3).d.l0 = true;
        int id4 = dgcVar3.getId();
        bf3VarP.d(id4, 7, dgcVar2.getId(), 6);
        hr1.q(8, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 7, id4, 4));
        bf3VarP.d(id4, 3, 0, 3);
        bf3VarP.d(id4, 4, 0, 4);
        int id5 = dgcVar2.getId();
        bf3VarP.d(id5, 7, viewStub.getId(), 6);
        bf3VarP.d(id5, 3, 0, 3);
        bf3VarP.d(id5, 4, 0, 4);
        int id6 = viewStub.getId();
        bf3VarP.d(id6, 7, 0, 7);
        bf3VarP.d(id6, 3, 0, 3);
        bf3VarP.d(id6, 4, 0, 4);
        bf3VarP.a(this);
    }

    private final View getRecordButton() {
        return (View) this.X0.getValue();
    }

    private final j5c getRecordDrawable() {
        return (j5c) this.M0.getValue();
    }

    public static View w(Context context, hl1 hl1Var) {
        View view = new View(context);
        view.setId(o1a.g0);
        view.setVisibility(8);
        float f = 40;
        view.setLayoutParams(new ViewGroup.MarginLayoutParams(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density)));
        a24.Z(view, 300L, new d5(hl1Var, view));
        view.setBackground(hl1Var.getRecordDrawable());
        return view;
    }

    public static void x(hl1 hl1Var, boolean z) {
        hl1Var.O0 = null;
        hl1Var.getRecordButton().setVisibility(z ? 0 : 8);
        b bVar = hl1Var.Q0;
        Handler handler = hl1Var.P0;
        dgc dgcVar = hl1Var.U0;
        if (z) {
            ViewGroup.LayoutParams layoutParams = dgcVar.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.rightMargin = a24.X(8 * dh4.c().getDisplayMetrics().density);
            dgcVar.setLayoutParams(marginLayoutParams);
            hl1Var.getRecordDrawable().start();
            handler.post(bVar);
            return;
        }
        ViewGroup.LayoutParams layoutParams2 = dgcVar.getLayoutParams();
        if (layoutParams2 == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
        marginLayoutParams2.rightMargin = 0;
        dgcVar.setLayoutParams(marginLayoutParams2);
        hl1Var.getRecordDrawable().stop();
        handler.removeCallbacks(bVar);
        jme jmeVar = hl1Var.N0;
        if (jmeVar != null) {
            jmeVar.a();
        }
    }

    public final void A(gme gmeVar) {
        this.R0 = null;
        if (gmeVar == null) {
            jme jmeVar = this.N0;
            if (jmeVar != null) {
                jmeVar.dismiss();
                return;
            }
            return;
        }
        jme jmeVar2 = this.N0;
        if (jmeVar2 == null || !jmeVar2.isShowing()) {
            int[] iArr = new int[2];
            getRecordButton().getLocationOnScreen(iArr);
            Point point = new Point(me4.p(18, dh4.c().getDisplayMetrics().density, (jjd.o(getContext()) - iArr[0]) - (getRecordButton().getWidth() / 2)), getRecordButton().getHeight() + iArr[1]);
            jme jmeVar3 = this.N0;
            if (jmeVar3 != null) {
                jmeVar3.dismiss();
            }
            jme jmeVar4 = new jme(getContext(), getRecordButton(), new m(27), new di1(11), (s16) null, 1, 3);
            jmeVar4.d(gmeVar.a);
            TextView textView = jmeVar4.x0;
            textView.setText(gmeVar.b.a(textView.getContext()));
            CharSequence text = textView.getText();
            textView.setVisibility((text == null || text.length() == 0) ^ true ? 0 : 8);
            c6 c6Var = new c6(29, this);
            ImageView imageView = jmeVar4.y0;
            imageView.setVisibility(0);
            a24.Z(imageView, 300L, new p7d(c6Var, 11, jmeVar4));
            TextView textView2 = jmeVar4.w0;
            ViewGroup.LayoutParams layoutParams = textView2.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.setMarginEnd(a24.X(12 * dh4.c().getDisplayMetrics().density));
            textView2.setLayoutParams(marginLayoutParams);
            jmeVar4.showAtLocation(jmeVar4.a, 8388661, point.x - (jmeVar4.getWidth() / 2), point.y);
            View contentView = jmeVar4.getContentView();
            if (contentView != null) {
                jme.b(jmeVar4, contentView, true, null, 6);
            }
            jmeVar4.setOnDismissListener(new b01(2, this));
            this.N0 = jmeVar4;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (ek8.K(this.W0) && getRecordButton().getVisibility() == 0) {
            getRecordDrawable().start();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (ek8.K(this.W0)) {
            getRecordDrawable().stop();
        }
    }

    public final void setAddUserState(boolean z) {
        mt0.k(this.V0, z, 0L, null, 6);
    }

    public final void setClickListener(gl1 gl1Var) {
        this.K0 = gl1Var;
    }

    public final void setMoreButtonVisible(boolean z) {
        mt0.k(this.U0, z, 0L, null, 6);
    }

    public final void setStatus(CharSequence charSequence) {
        TextView textView = this.T0;
        if (hhd.f(textView.getText(), charSequence)) {
            return;
        }
        textView.setText(charSequence);
    }

    public final void setTitle(CharSequence charSequence) {
        TextView textView = this.S0;
        if (hhd.f(textView.getText(), charSequence)) {
            return;
        }
        textView.setText(charSequence);
    }

    public final void y(boolean z, gme gmeVar) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewStub viewStub = this.W0;
        if (ek8.K(viewStub)) {
            AnimatorSet animatorSet = this.O0;
            boolean z2 = animatorSet != null && animatorSet.isRunning();
            if (mt0.s(getRecordButton()) && z2 && gmeVar != null) {
                this.R0 = gmeVar;
            } else if (getRecordButton().getVisibility() != 0 || gmeVar == null) {
                this.P0.removeCallbacks(this.Q0);
                jme jmeVar = this.N0;
                if (jmeVar != null) {
                    jmeVar.a();
                }
            } else {
                A(gmeVar);
            }
        }
        if ((z || ek8.K(viewStub)) && !hhd.f(this.Y0, Boolean.valueOf(z))) {
            this.Y0 = Boolean.valueOf(z);
            ek8.I(viewStub, getRecordButton(), null);
            this.R0 = gmeVar;
            AnimatorSet animatorSet2 = this.O0;
            if (animatorSet2 != null) {
                animatorSet2.cancel();
            }
            View recordButton = getRecordButton();
            u61 u61Var = new u61(this, z, 1);
            AnimatorSet animatorSet3 = new AnimatorSet();
            int i = o1a.m;
            String str = z ? "fade_in" : "fade_out";
            dgc dgcVar = this.U0;
            if (z) {
                ViewGroup.LayoutParams layoutParams = dgcVar.getLayoutParams();
                marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(marginLayoutParams != null ? marginLayoutParams.rightMargin : 0, recordButton.getWidth());
                valueAnimatorOfInt.addUpdateListener(new zf(dgcVar, 1));
                animatorSet3.playSequentially(valueAnimatorOfInt, ObjectAnimator.ofFloat(recordButton, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f));
            } else {
                ViewGroup.LayoutParams layoutParams2 = dgcVar.getLayoutParams();
                marginLayoutParams = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
                ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(marginLayoutParams != null ? marginLayoutParams.rightMargin : 0, -recordButton.getWidth());
                valueAnimatorOfInt2.addUpdateListener(new zf(dgcVar, 2));
                animatorSet3.playTogether(valueAnimatorOfInt2, ObjectAnimator.ofFloat(recordButton, (Property<View, Float>) View.ALPHA, 1.0f, 0.0f));
            }
            animatorSet3.setDuration(150L);
            animatorSet3.setInterpolator(new LinearInterpolator());
            animatorSet3.addListener(new sg(recordButton, i, str, u61Var));
            animatorSet3.start();
            this.O0 = animatorSet3;
        }
    }
}
