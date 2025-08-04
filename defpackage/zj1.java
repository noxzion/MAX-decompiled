package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.List;

/* loaded from: classes.dex */
public final class zj1 extends ConstraintLayout implements ms3, zh1, ak1 {
    public final t97 K0;
    public final t97 L0;
    public final t97 M0;
    public final AppCompatTextView N0;
    public final AppCompatImageView O0;
    public final AppCompatImageView P0;
    public yj1 Q0;
    public Boolean R0;
    public Boolean S0;
    public Boolean T0;
    public CharSequence U0;
    public le1 V0;
    public ize W0;
    public ns3 X0;
    public bk1 Y0;
    public dwa Z0;

    public zj1(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.K0 = ez3.O(3, new di1(7));
        this.L0 = ez3.O(3, new b5(context, 10));
        this.M0 = ez3.O(3, new c6(28, this));
        this.V0 = le1.c;
        setLayoutParams(new re3(-1, -2));
        float f = 32;
        setPadding(a24.X(dh4.c().getDisplayMetrics().density * f), 0, a24.X(f * dh4.c().getDisplayMetrics().density), 0);
        AppCompatImageView appCompatImageView = new AppCompatImageView(context, null);
        appCompatImageView.setId(uob.call_video_rotation);
        appCompatImageView.setBackground(getBackgroundView());
        appCompatImageView.setImageResource(cnb.ic_rotation_view_16);
        float f2 = 5;
        int iX = a24.X(dh4.c().getDisplayMetrics().density * f2);
        appCompatImageView.setPadding(iX, iX, iX, iX);
        appCompatImageView.setVisibility(8);
        appCompatImageView.setImageTintList(ColorStateList.valueOf(-855638017));
        this.O0 = appCompatImageView;
        AppCompatImageView appCompatImageView2 = new AppCompatImageView(context, null);
        appCompatImageView2.setId(uob.call_pin);
        appCompatImageView2.setImageResource(cnb.ic_pin_13);
        appCompatImageView2.setBackground(getBackgroundView());
        appCompatImageView2.setImageTintList(ColorStateList.valueOf(-855638017));
        int iX2 = a24.X(f2 * dh4.c().getDisplayMetrics().density);
        appCompatImageView2.setPadding(iX2, iX2, iX2, iX2);
        appCompatImageView2.setVisibility(8);
        a24.Z(appCompatImageView2, 300L, new xj1(this, 0));
        this.P0 = appCompatImageView2;
        AppCompatTextView appCompatTextView = new AppCompatTextView(context, null);
        appCompatTextView.setId(uob.call_user_full_name);
        appCompatTextView.setMaxLines(1);
        nte.o.b(appCompatTextView, yq4.b);
        appCompatTextView.setTextColor(-855638017);
        appCompatTextView.setBackground(getBackgroundView());
        appCompatTextView.setGravity(17);
        float f3 = 8;
        float f4 = 7;
        appCompatTextView.setPadding(a24.X(dh4.c().getDisplayMetrics().density * f3), a24.X(dh4.c().getDisplayMetrics().density * f4), a24.X(f3 * dh4.c().getDisplayMetrics().density), a24.X(f4 * dh4.c().getDisplayMetrics().density));
        appCompatTextView.setVisibility(8);
        fja.d(appCompatTextView);
        this.N0 = appCompatTextView;
        float f5 = 26;
        addView(appCompatImageView2, a24.X(dh4.c().getDisplayMetrics().density * f5), a24.X(dh4.c().getDisplayMetrics().density * f5));
        addView(appCompatImageView, a24.X(dh4.c().getDisplayMetrics().density * f5), a24.X(f5 * dh4.c().getDisplayMetrics().density));
        addView(appCompatTextView, -2, -2);
        if (!isLaidOut() || isLayoutRequested()) {
            addOnLayoutChangeListener(new mp0(1, this));
        } else {
            A(this.U0);
        }
        bf3 bf3VarP = a06.p(this);
        int id = appCompatImageView2.getId();
        bf3VarP.d(id, 3, 0, 3);
        bf3VarP.d(id, 4, 0, 4);
        bf3VarP.d(id, 7, appCompatTextView.getId(), 6);
        bf3VarP.d(id, 6, 0, 6);
        bf3VarP.g(id).d.V = 2;
        int id2 = appCompatTextView.getId();
        bf3VarP.d(id2, 3, 0, 3);
        bf3VarP.d(id2, 4, 0, 4);
        bf3VarP.d(id2, 6, appCompatImageView2.getId(), 7);
        float f6 = 4;
        new hw9(bf3VarP, 6, id2, 4).e(a24.X(dh4.c().getDisplayMetrics().density * f6));
        bf3VarP.d(id2, 7, appCompatImageView.getId(), 6);
        new hw9(bf3VarP, 7, id2, 4).e(a24.X(f6 * dh4.c().getDisplayMetrics().density));
        bf3VarP.g(id2).d.l0 = true;
        int id3 = appCompatImageView.getId();
        bf3VarP.d(id3, 3, 0, 3);
        bf3VarP.d(id3, 4, 0, 4);
        bf3VarP.d(id3, 6, appCompatTextView.getId(), 7);
        bf3VarP.d(id3, 7, 0, 7);
        bf3VarP.a(this);
    }

    private final float[] getBG_RADIUS() {
        return (float[]) this.K0.getValue();
    }

    private final Drawable getBackgroundView() {
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(getBG_RADIUS(), null, null));
        shapeDrawable.getPaint().setColor(Color.parseColor("#CC393A40"));
        return shapeDrawable;
    }

    private final ync getCallScreen() {
        return (ync) this.L0.getValue();
    }

    private final int getTargetWidth() {
        return ((Number) this.M0.getValue()).intValue();
    }

    public static int w(zj1 zj1Var) {
        return rf0.l(8, dh4.c().getDisplayMetrics().density, 2, rf0.l(32, dh4.c().getDisplayMetrics().density, 2, rf0.l(4, dh4.c().getDisplayMetrics().density, 2, rf0.l(26, dh4.c().getDisplayMetrics().density, 2, zj1Var.getCallScreen().b))));
    }

    public final void A(CharSequence charSequence) {
        int targetWidth = getTargetWidth();
        AppCompatTextView appCompatTextView = this.N0;
        appCompatTextView.post(new g5(appCompatTextView, kjd.h(charSequence, appCompatTextView, targetWidth), this, 10));
    }

    @Override // defpackage.ms3
    public final List H(ks3 ks3Var, ks3 ks3Var2) {
        lg7 lg7VarC = hwf.c();
        lg7VarC.add(ct0.r(this, (Math.abs(ks3Var.d) - ks3Var.f) * ks3Var.c));
        if (hhd.f(this.T0, Boolean.TRUE)) {
            lg7VarC.add(ct0.n(this, ks3Var2.a));
        }
        return hwf.a(lg7VarC);
    }

    @Override // defpackage.zh1
    public final void f(lg7 lg7Var, boolean z, long j) {
        float f = z ? 0.0f : 1.0f;
        float f2 = z ? 1.0f : 0.0f;
        if (mt0.w(this, z)) {
            lg7Var.add(mt0.c(this, z, f, f2, j));
        }
    }

    public /* bridge */ /* synthetic */ boolean getShouldScaleMainOpponent() {
        return false;
    }

    @Override // defpackage.zh1
    public final void o(boolean z) {
        if (z) {
            setAlpha(1.0f);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        bk1 bk1Var = this.Y0;
        if (bk1Var != null) {
            ((ck1) bk1Var).a.add(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        bk1 bk1Var = this.Y0;
        if (bk1Var != null) {
            ((ck1) bk1Var).a.remove(this);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        A(this.U0);
    }

    @Override // defpackage.ak1
    public final void p() {
        y();
    }

    public final void setActive(boolean z) {
        if (hhd.f(this.T0, Boolean.valueOf(z))) {
            return;
        }
        this.T0 = Boolean.valueOf(z);
        y();
    }

    public final void setCallSpeakerMediator(bk1 bk1Var) {
        this.Y0 = bk1Var;
    }

    public final void setControlsMediator(ns3 ns3Var) {
        this.X0 = ns3Var;
    }

    public final void setLabel(CharSequence charSequence) {
        if (hhd.f(this.U0, charSequence)) {
            return;
        }
        this.U0 = charSequence;
        A(charSequence);
    }

    public final void setListener(yj1 yj1Var) {
        this.Q0 = yj1Var;
    }

    public final void setParticipantId(le1 le1Var) {
        this.V0 = le1Var;
    }

    public final void setPipBoundariesController(dwa dwaVar) {
        this.Z0 = dwaVar;
    }

    public final void x() {
        Boolean bool = this.S0;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        CharSequence string = this.U0;
        if (string == null) {
            string = "";
        }
        AppCompatTextView appCompatTextView = this.N0;
        if (zBooleanValue) {
            string = getContext().getString(ftb.call_user_talking_accessibility);
        }
        appCompatTextView.setContentDescription(string);
    }

    public final void y() {
        ls3 ls3Var;
        ns3 ns3Var = this.X0;
        mt0.k(this, (ns3Var == null || (ls3Var = ((rs3) ns3Var).j) == null || ls3Var.c) ? hhd.f(this.T0, Boolean.TRUE) : false, 0L, new l(17, this), 2);
    }
}
