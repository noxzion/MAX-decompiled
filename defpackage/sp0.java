package defpackage;

import android.content.Context;
import android.graphics.drawable.Animatable;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes.dex */
public final class sp0 extends ConstraintLayout implements mhe {
    public final TextView K0;
    public final AppCompatImageView L0;
    public final t3a M0;
    public int N0;
    public final rp0 O0;
    public k26 P0;

    public sp0(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TextView textView = new TextView(context);
        textView.setId(qhc.e);
        textView.setVisibility(0);
        textView.setLayoutParams(new re3(-2, -2));
        nte.v.b(textView, yq4.b);
        this.K0 = textView;
        AppCompatImageView appCompatImageView = new AppCompatImageView(context, null);
        appCompatImageView.setId(qhc.d);
        float f = 28;
        appCompatImageView.setLayoutParams(new ViewGroup.LayoutParams(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density)));
        appCompatImageView.setVisibility(0);
        this.L0 = appCompatImageView;
        t3a t3aVar = new t3a(context);
        t3aVar.setId(qhc.b);
        t3aVar.setLayoutParams(new re3(-2, -2));
        t3aVar.setAppearance(o3a.o);
        t3aVar.setHasBackgroundStroke(true);
        t3aVar.setVisibility(8);
        this.M0 = t3aVar;
        f4a f4aVar = new f4a(context);
        f4aVar.setId(qhc.c);
        float f2 = 6;
        re3 re3Var = new re3(a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(dh4.c().getDisplayMetrics().density * f2));
        re3Var.setMarginStart(a24.X(7 * dh4.c().getDisplayMetrics().density));
        f4aVar.setLayoutParams(re3Var);
        f4aVar.setAppearance(e4a.c);
        f4aVar.setVisibility(8);
        this.N0 = 2;
        rp0 rp0Var = new rp0(0, this);
        this.O0 = rp0Var;
        this.P0 = rp0Var;
        setLayoutParams(new ViewGroup.LayoutParams(0, -1));
        addView(appCompatImageView);
        addView(t3aVar);
        addView(f4aVar);
        addView(textView);
        bf3 bf3VarP = a06.p(this);
        int id = appCompatImageView.getId();
        bf3VarP.d(id, 3, 0, 3);
        new hw9(bf3VarP, 3, id, 4).e(a24.X(f2 * dh4.c().getDisplayMetrics().density));
        bf3VarP.d(id, 6, 0, 6);
        bf3VarP.d(id, 7, 0, 7);
        int id2 = textView.getId();
        bf3VarP.d(id2, 6, 0, 6);
        bf3VarP.d(id2, 7, 0, 7);
        bf3VarP.d(id2, 3, appCompatImageView.getId(), 4);
        float f3 = 2;
        new hw9(bf3VarP, 3, id2, 4).e(a24.X(dh4.c().getDisplayMetrics().density * f3));
        int id3 = t3aVar.getId();
        bf3VarP.d(id3, 6, appCompatImageView.getId(), 6);
        new hw9(bf3VarP, 6, id3, 4).e(a24.X(14 * dh4.c().getDisplayMetrics().density));
        bf3VarP.d(id3, 4, appCompatImageView.getId(), 4);
        new hw9(bf3VarP, 4, id3, 4).e(a24.X(9 * dh4.c().getDisplayMetrics().density));
        int id4 = f4aVar.getId();
        bf3VarP.d(id4, 3, appCompatImageView.getId(), 3);
        bf3VarP.d(id4, 7, appCompatImageView.getId(), 7);
        new hw9(bf3VarP, 7, id4, 4).e(-a24.X(f3 * dh4.c().getDisplayMetrics().density));
        bf3VarP.a(this);
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        w();
    }

    public final void setCounter(int i) {
        int i2 = i > 0 ? 0 : 8;
        t3a t3aVar = this.M0;
        t3aVar.setVisibility(i2);
        t3aVar.g(i, true);
        if (i > 0) {
            w();
        }
    }

    public final void setIcon(int i) {
        this.L0.setImageDrawable(am7.n(getContext(), i));
        this.P0 = this.O0;
        w();
    }

    @Override // android.view.View
    public void setSelected(boolean z) {
        this.N0 = z ? 1 : 2;
        w();
        if (z) {
            Object drawable = this.L0.getDrawable();
            Animatable animatable = drawable instanceof Animatable ? (Animatable) drawable : null;
            if (animatable != null) {
                animatable.start();
            }
        }
        super.setSelected(z);
    }

    public final void setText(int i) {
        this.K0.setText(i);
    }

    public final void w() {
        int i;
        TextView textView = this.K0;
        int i2 = this.N0;
        s59 s59Var = km4.y0;
        pda pdaVarR = s59Var.r(this);
        int iT = hr1.t(i2);
        if (iT == 0) {
            i = -16745729;
        } else {
            if (iT != 1) {
                throw new NoWhenBranchMatchedException();
            }
            i = pdaVarR.getText().f;
        }
        textView.setTextColor(i);
        this.P0.invoke(this.L0, Boolean.valueOf(this.N0 == 1), s59Var.r(this));
        this.M0.f(s59Var.r(this));
        invalidate();
    }

    public final void setText(CharSequence charSequence) {
        this.K0.setText(charSequence);
    }
}
