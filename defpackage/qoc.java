package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;

/* loaded from: classes2.dex */
public final class qoc extends FrameLayout implements mhe {
    public final AppCompatImageView a;
    public final t3a b;

    public qoc(Context context) {
        super(context);
        AppCompatImageView appCompatImageView = new AppCompatImageView(context, null);
        float f = 44;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density));
        layoutParams.gravity = 83;
        appCompatImageView.setLayoutParams(layoutParams);
        int iX = a24.X(12 * dh4.c().getDisplayMetrics().density);
        appCompatImageView.setPadding(iX, iX, iX, iX);
        appCompatImageView.setOutlineProvider(new eu3(dh4.c().getDisplayMetrics().density * 48.0f));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        appCompatImageView.setBackground(gradientDrawable);
        this.a = appCompatImageView;
        t3a t3aVar = new t3a(context);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 53;
        t3aVar.setVisibility(8);
        t3aVar.setLayoutParams(layoutParams2);
        this.b = t3aVar;
        float f2 = 46;
        setLayoutParams(new FrameLayout.LayoutParams(a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(f2 * dh4.c().getDisplayMetrics().density)));
        addView(appCompatImageView);
        addView(t3aVar);
        onThemeChanged(km4.y0.r(this));
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        AppCompatImageView appCompatImageView = this.a;
        Drawable background = appCompatImageView.getBackground();
        GradientDrawable gradientDrawable = background instanceof GradientDrawable ? (GradientDrawable) background : null;
        if (gradientDrawable != null) {
            gradientDrawable.setStroke(2, pdaVar.h().k);
        }
        Drawable background2 = appCompatImageView.getBackground();
        GradientDrawable gradientDrawable2 = background2 instanceof GradientDrawable ? (GradientDrawable) background2 : null;
        if (gradientDrawable2 != null) {
            gradientDrawable2.setColor(km4.y0.r(this).a().o().a.h);
        }
        appCompatImageView.setImageTintList(ColorStateList.valueOf(pdaVar.getIcon().f));
        this.b.f(pdaVar);
    }

    public final void setCounter(int i) {
        int i2 = i > 0 ? 0 : 8;
        t3a t3aVar = this.b;
        t3aVar.setVisibility(i2);
        t3aVar.g(i, true);
    }

    public final void setImageDrawable(Drawable drawable) {
        this.a.setImageDrawable(drawable);
    }
}
