package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;

/* loaded from: classes2.dex */
public final class cv3 extends AppCompatTextView implements mhe {
    public final sy2 A0;
    public long y0;
    public final ValueAnimator z0;

    public cv3(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.z0 = ValueAnimator.ofFloat(360.0f, 0.0f);
        sy2 sy2Var = new sy2();
        s59 s59Var = km4.y0;
        sy2Var.a.setColor(s59Var.r(this).h().a);
        this.A0 = sy2Var;
        setBackground(sy2Var);
        nte.n.b(this, yq4.b);
        setTextAlignment(4);
        s59Var.r(this);
        setTextColor(-1);
        setGravity(17);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        long j = this.y0;
        ValueAnimator valueAnimator = this.z0;
        valueAnimator.setDuration(j);
        valueAnimator.addUpdateListener(new c00(5, this));
        valueAnimator.start();
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.z0.cancel();
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        this.A0.a.setColor(pdaVar.h().a);
        setTextColor(-1);
    }

    public final void setMaxValue(long j) {
        this.y0 = j;
    }
}
