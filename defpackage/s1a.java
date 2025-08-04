package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.Shape;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;

/* loaded from: classes2.dex */
public final class s1a extends LinearLayout implements mhe, gdc {
    public final ShapeDrawable a;
    public final AppCompatTextView b;
    public final AppCompatTextView c;

    public s1a(Context context) {
        super(context, null);
        this.a = new ShapeDrawable();
        AppCompatTextView appCompatTextView = new AppCompatTextView(context, null);
        nte.i.b(appCompatTextView, yq4.b);
        addView(appCompatTextView);
        this.b = appCompatTextView;
        AppCompatTextView appCompatTextView2 = new AppCompatTextView(context, null);
        nte.m.b(appCompatTextView2, yq4.b);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(((ViewGroup.MarginLayoutParams) layoutParams).leftMargin, a24.X(2 * dh4.c().getDisplayMetrics().density), ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin);
        appCompatTextView2.setLayoutParams(layoutParams);
        addView(appCompatTextView2, appCompatTextView2.getLayoutParams());
        this.c = appCompatTextView2;
        setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        setMinimumHeight(a24.X(64 * dh4.c().getDisplayMetrics().density));
        setOrientation(1);
        setGravity(16);
        float f = 12;
        setPadding(a24.X(dh4.c().getDisplayMetrics().density * f), getPaddingTop(), a24.X(f * dh4.c().getDisplayMetrics().density), getPaddingBottom());
        onThemeChanged(km4.y0.r(this));
    }

    public final CharSequence getTextSubtitle() {
        return this.c.getText();
    }

    public final CharSequence getTextTitle() {
        return this.b.getText();
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        this.b.setTextColor(pdaVar.getText().e);
        this.c.setTextColor(pdaVar.getText().f);
        setBackground(new RippleDrawable(ColorStateList.valueOf(pdaVar.c().a.f), null, this.a));
    }

    @Override // defpackage.gdc
    public void setRippleMask(Shape shape) {
        this.a.setShape(shape);
    }

    public final void setTextSubtitle(CharSequence charSequence) {
        this.c.setText(charSequence);
    }

    public final void setTextTitle(CharSequence charSequence) {
        this.b.setText(charSequence);
    }
}
