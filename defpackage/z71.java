package defpackage;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* loaded from: classes.dex */
public final class z71 extends ConstraintLayout implements bi1 {
    public static final /* synthetic */ k77[] N0;
    public final AppCompatTextView K0;
    public final AppCompatTextView L0;
    public final yj M0;

    static {
        hc9 hc9Var = new hc9(z71.class, "indicatorState", "getIndicatorState()Lone/me/calls/ui/view/indicator/CallIndicatorView$Companion$CallIndicatorState;");
        m7c.a.getClass();
        N0 = new k77[]{hc9Var};
    }

    public z71(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.M0 = new yj(this);
        setBackground(new f81(context));
        AppCompatTextView appCompatTextView = new AppCompatTextView(context, null);
        appCompatTextView.setId(o1a.P);
        appCompatTextView.setMaxLines(1);
        appCompatTextView.setGravity(17);
        appCompatTextView.setLayoutParams(new re3(-2, -2));
        nge ngeVar = nte.m;
        ngeVar.b(appCompatTextView, yq4.b);
        appCompatTextView.setTextColor(getTitleColor());
        this.L0 = appCompatTextView;
        AppCompatTextView appCompatTextView2 = new AppCompatTextView(context, null);
        appCompatTextView2.setId(o1a.Q);
        appCompatTextView2.setEllipsize(TextUtils.TruncateAt.END);
        appCompatTextView2.setMaxLines(1);
        appCompatTextView2.setGravity(17);
        appCompatTextView2.setLayoutParams(new re3(-2, -1));
        ngeVar.b(appCompatTextView2, yq4.b);
        appCompatTextView2.setTextColor(getTitleColor());
        this.K0 = appCompatTextView2;
        addView(appCompatTextView);
        addView(appCompatTextView2);
        float f = 24;
        float f2 = 0;
        setPadding(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(f * dh4.c().getDisplayMetrics().density), a24.X(f2 * dh4.c().getDisplayMetrics().density));
        bf3 bf3VarP = a06.p(this);
        int id = appCompatTextView2.getId();
        bf3VarP.d(id, 3, 0, 3);
        bf3VarP.d(id, 6, 0, 6);
        bf3VarP.d(id, 7, appCompatTextView.getId(), 6);
        bf3VarP.g(id).d.l0 = true;
        bf3VarP.g(id).d.V = 2;
        int id2 = appCompatTextView.getId();
        bf3VarP.d(id2, 4, appCompatTextView2.getId(), 4);
        bf3VarP.d(id2, 3, appCompatTextView2.getId(), 3);
        bf3VarP.d(id2, 6, appCompatTextView2.getId(), 7);
        bf3VarP.d(id2, 7, 0, 7);
        bf3VarP.a(this);
    }

    private final int getTitleColor() {
        return -855638017;
    }

    @Override // defpackage.bi1
    public final void a(boolean z) {
        f81 background = getBackground();
        if (background != null) {
            e81 e81Var = e81.b;
            background.Z.o1(background, f81.w0[0], e81Var);
        }
        f81 background2 = getBackground();
        if (background2 != null) {
            background2.start();
        }
        this.L0.setTranslationY(0.0f);
        this.K0.setTranslationY(0.0f);
        setAlpha(1.0f);
    }

    @Override // defpackage.bi1
    public final void b(boolean z) {
        f81 background = getBackground();
        if (background != null) {
            e81 e81Var = e81.a;
            background.Z.o1(background, f81.w0[0], e81Var);
        }
        f81 background2 = getBackground();
        if (background2 != null) {
            background2.stop();
        }
    }

    public final y71 getIndicatorState() {
        k77 k77Var = N0[0];
        return (y71) this.M0.b;
    }

    @Override // defpackage.bi1
    public final void h(lg7 lg7Var, boolean z, long j) {
        lg7Var.add(ObjectAnimator.ofFloat(this, (Property<z71, Float>) View.ALPHA, z ? 0.0f : 1.0f, z ? 1.0f : 0.0f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        f81 background = getBackground();
        if (background != null) {
            background.start();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        f81 background = getBackground();
        if (background != null) {
            background.stop();
        }
    }

    public final void setIndicatorState(y71 y71Var) {
        this.M0.o1(this, N0[0], y71Var);
    }

    public final void setTime(CharSequence charSequence) {
        this.L0.setText(charSequence);
    }

    public final void setTitle(CharSequence charSequence) {
        this.K0.setText(charSequence);
    }

    @Override // android.view.View
    public f81 getBackground() {
        Drawable background = super.getBackground();
        if (background instanceof f81) {
            return (f81) background;
        }
        return null;
    }
}
