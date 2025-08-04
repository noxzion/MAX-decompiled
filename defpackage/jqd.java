package defpackage;

import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;

/* loaded from: classes2.dex */
public final class jqd extends LinearLayout implements mhe {
    public static final /* synthetic */ k77[] y0;
    public final StateListDrawable a;
    public final t97 b;
    public final r7e c;
    public final yj o;
    public ValueAnimator w0;
    public int x0;

    static {
        hc9 hc9Var = new hc9(jqd.class, "expandableState", "getExpandableState()Lone/me/sdk/uikit/common/chat/StartMiniAppActionView$ExpandableState;");
        m7c.a.getClass();
        y0 = new k77[]{hc9Var};
    }

    public jqd(Context context) {
        super(context, null);
        StateListDrawable stateListDrawable = new StateListDrawable();
        int[] iArr = {R.attr.state_enabled};
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(dh4.c().getDisplayMetrics().density * 20.0f);
        stateListDrawable.addState(iArr, gradientDrawable);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setCornerRadius(dh4.c().getDisplayMetrics().density * 20.0f);
        stateListDrawable.addState(new int[]{-16842910}, gradientDrawable2);
        this.a = stateListDrawable;
        this.b = ez3.O(3, new u5b(24, this));
        AppCompatImageView appCompatImageView = new AppCompatImageView(context, null);
        appCompatImageView.setId(qhc.S);
        appCompatImageView.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        appCompatImageView.setImageDrawable(getLeftOuterDrawable());
        this.c = new r7e(new shd(context, 7));
        this.o = new yj(this);
        setMinimumWidth(a24.X(44 * dh4.c().getDisplayMetrics().density));
        setOrientation(0);
        addView(appCompatImageView);
        onThemeChanged(km4.y0.r(this));
        setBackground(stateListDrawable);
        float f = 10;
        float f2 = 6;
        setPaddingRelative(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(f * dh4.c().getDisplayMetrics().density), a24.X(f2 * dh4.c().getDisplayMetrics().density));
    }

    public static final void a(jqd jqdVar) {
        r7e r7eVar = jqdVar.c;
        if (r7eVar.a()) {
            TextView textView = (TextView) r7eVar.getValue();
            jqdVar.x0 = textView.getMeasuredWidth();
            ValueAnimator valueAnimator = jqdVar.w0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator valueAnimatorB = b(jqdVar, textView, true);
            jqdVar.w0 = valueAnimatorB;
            valueAnimatorB.start();
        }
    }

    public static final ValueAnimator b(jqd jqdVar, TextView textView, boolean z) {
        int i = 0;
        int i2 = z ? jqdVar.x0 : 0;
        if (z) {
            jqdVar.getClass();
        } else {
            i = jqdVar.x0;
        }
        ValueAnimator duration = ValueAnimator.ofInt(i2, i).setDuration(150L);
        duration.addUpdateListener(new c00(19, textView));
        duration.addListener(new iqd(z, textView, 1));
        duration.addListener(new iqd(z, textView, 0));
        return duration;
    }

    private final Drawable getLeftOuterDrawable() {
        return (Drawable) this.b.getValue();
    }

    public final hqd getExpandableState() {
        k77 k77Var = y0[0];
        return (hqd) this.o.b;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(a24.X(36 * dh4.c().getDisplayMetrics().density), 1073741824));
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        Drawable leftOuterDrawable = getLeftOuterDrawable();
        pdaVar.getIcon();
        js.D(leftOuterDrawable, -1);
        int[] iArr = {R.attr.state_enabled};
        StateListDrawable stateListDrawable = this.a;
        GradientDrawable gradientDrawable = (GradientDrawable) stateListDrawable.getStateDrawable(stateListDrawable.findStateDrawableIndex(iArr));
        pdaVar.b().a.getClass();
        gradientDrawable.setColor(-16745729);
        ((GradientDrawable) stateListDrawable.getStateDrawable(stateListDrawable.findStateDrawableIndex(new int[]{-16842910}))).setColor(pdaVar.c().a.r);
    }

    public final void setExpandableState(hqd hqdVar) {
        this.o.o1(this, y0[0], hqdVar);
    }

    public final void setText(CharSequence charSequence) {
        r7e r7eVar = this.c;
        if (charSequence != null && charSequence.length() != 0) {
            ek8.d(this, (View) r7eVar.getValue(), -1);
            ((TextView) r7eVar.getValue()).setText(charSequence);
            ((View) r7eVar.getValue()).setVisibility(0);
        } else if (r7eVar.a()) {
            a(this);
        }
    }
}
