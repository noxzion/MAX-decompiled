package defpackage;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;

/* loaded from: classes2.dex */
public final class qu7 extends LinearLayout implements xhe {
    public final AppCompatTextView a;
    public boolean b;
    public ObjectAnimator c;

    public qu7(Context context) throws Resources.NotFoundException {
        super(context, null, 0);
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(nmb.markdown_dot_size);
        int dimensionPixelSize2 = (getContext().getResources().getDimensionPixelSize(nmb.markdown_button_size) - dimensionPixelSize) / 2;
        setOrientation(0);
        setGravity(17);
        AppCompatTextView appCompatTextView = new AppCompatTextView(context, null, 0);
        appCompatTextView.setIncludeFontPadding(false);
        appCompatTextView.setTextAlignment(6);
        appCompatTextView.setTextSize(14.0f);
        appCompatTextView.setLineHeight(a24.X(14 * dh4.c().getDisplayMetrics().density));
        appCompatTextView.setGravity(17);
        appCompatTextView.setPaddingRelative(a24.X(16 * dh4.c().getDisplayMetrics().density), appCompatTextView.getPaddingTop(), appCompatTextView.getPaddingEnd(), appCompatTextView.getPaddingBottom());
        this.a = appCompatTextView;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
        layoutParams.gravity = 17;
        layoutParams.setMarginEnd(a24.X(26 * dh4.c().getDisplayMetrics().density));
        addView(appCompatTextView, layoutParams);
        View view = new View(context, null, 0);
        Drawable shapeDrawable = new ShapeDrawable(new OvalShape());
        js.D(shapeDrawable, -1);
        view.setBackground(shapeDrawable);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(new LinearLayout.LayoutParams(dimensionPixelSize, dimensionPixelSize));
        layoutParams2.gravity = 17;
        layoutParams2.setMarginEnd(dimensionPixelSize2);
        addView(view, layoutParams2);
        if (isInEditMode()) {
            appCompatTextView.setText(p0e.O(20, "s"));
            appCompatTextView.setTextColor(-1);
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, cwb.MarkdownItemView);
        if (typedArrayObtainStyledAttributes.hasValue(cwb.MarkdownItemView_miv_title)) {
            setTitle(typedArrayObtainStyledAttributes.getResourceId(cwb.MarkdownItemView_miv_title, 0));
        }
        a(typedArrayObtainStyledAttributes.getBoolean(cwb.MarkdownItemView_miv_highlight_title, false), false);
        typedArrayObtainStyledAttributes.recycle();
        c();
    }

    public final void a(boolean z, boolean z2) {
        this.b = z;
        Float fValueOf = Float.valueOf(0.6f);
        Float fValueOf2 = Float.valueOf(1.0f);
        of ofVar = new of(fValueOf, fValueOf2);
        if (!this.b) {
            ofVar = new of(fValueOf2, fValueOf);
        }
        float alpha = getAlpha();
        Number number = ofVar.b;
        if (alpha == number.floatValue()) {
            return;
        }
        if (isInEditMode() || !z2 || (!bm3.j(this).h())) {
            setAlpha(number.floatValue());
            invalidate();
            return;
        }
        tg tgVarJ = bm3.j(this);
        ObjectAnimator objectAnimator = this.c;
        if (objectAnimator != null && objectAnimator.isRunning()) {
            ObjectAnimator objectAnimator2 = this.c;
            if (objectAnimator2 != null) {
                objectAnimator2.cancel();
            }
            this.c = null;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, (Property<qu7, Float>) LinearLayout.ALPHA, ofVar.a.floatValue(), number.floatValue());
        this.c = objectAnimatorOfFloat;
        objectAnimatorOfFloat.setDuration(tgVarJ.a.b());
        boolean z3 = this.b;
        lg lgVar = tgVarJ.a;
        objectAnimatorOfFloat.setInterpolator(z3 ? lgVar.d() : lgVar.n());
        objectAnimatorOfFloat.addListener(new lf(this, 3, ofVar));
        objectAnimatorOfFloat.start();
    }

    @Override // defpackage.xhe
    public final void c() {
        wce wceVarE;
        if (isInEditMode()) {
            return;
        }
        if (isInEditMode()) {
            wceVarE = db4.e0;
        } else {
            Context context = getContext();
            r7e r7eVar = wce.a0;
            wceVarE = fja.E(context);
        }
        this.a.setTextColor(wceVarE.l);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ObjectAnimator objectAnimator = this.c;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    public final void setTitle(int i) {
        this.a.setText(i);
    }
}
