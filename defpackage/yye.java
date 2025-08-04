package defpackage;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import kotlin.NoWhenBranchMatchedException;
import one.me.sdk.richvector.EnhancedVectorDrawable;

/* loaded from: classes.dex */
public final class yye extends FrameLayout implements mhe {
    public wye a;
    public final AppCompatImageView b;
    public final AppCompatTextView c;
    public final AppCompatImageView o;

    public yye(wye wyeVar, Context context) {
        super(context);
        this.a = wyeVar;
        AppCompatImageView appCompatImageView = new AppCompatImageView(context, null);
        appCompatImageView.setId(View.generateViewId());
        float f = 36;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density));
        float f2 = 12;
        layoutParams.setMarginStart(a24.X(dh4.c().getDisplayMetrics().density * f2));
        layoutParams.gravity = 8388627;
        appCompatImageView.setLayoutParams(layoutParams);
        int iX = a24.X(6 * dh4.c().getDisplayMetrics().density);
        appCompatImageView.setPadding(iX, iX, iX, iX);
        this.b = appCompatImageView;
        AppCompatTextView appCompatTextView = new AppCompatTextView(context, null);
        appCompatTextView.setId(View.generateViewId());
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams2.setMarginEnd(a24.X(52 * dh4.c().getDisplayMetrics().density));
        layoutParams2.gravity = 16;
        appCompatTextView.setLayoutParams(layoutParams2);
        nte.i.b(appCompatTextView, yq4.b);
        this.c = appCompatTextView;
        AppCompatImageView appCompatImageView2 = new AppCompatImageView(context, null);
        appCompatImageView2.setId(View.generateViewId());
        float f3 = 28;
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(a24.X(dh4.c().getDisplayMetrics().density * f3), a24.X(f3 * dh4.c().getDisplayMetrics().density));
        layoutParams3.setMarginEnd(a24.X(f2 * dh4.c().getDisplayMetrics().density));
        layoutParams3.gravity = 8388629;
        appCompatImageView2.setLayoutParams(layoutParams3);
        this.o = appCompatImageView2;
        setId(View.generateViewId());
        setLayoutParams(new FrameLayout.LayoutParams(-1, a24.X(48 * dh4.c().getDisplayMetrics().density)));
        addView(appCompatImageView);
        addView(appCompatTextView);
        addView(appCompatImageView2);
        onThemeChanged(km4.y0.r(this));
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        setBackground(new RippleDrawable(ColorStateList.valueOf(km4.y0.r(this).c().a.f), new ColorDrawable(pdaVar.b().f), new ColorDrawable(-65536)));
        int iOrdinal = this.a.ordinal();
        AppCompatImageView appCompatImageView = this.o;
        AppCompatTextView appCompatTextView = this.c;
        AppCompatImageView appCompatImageView2 = this.b;
        if (iOrdinal == 0 || iOrdinal == 1) {
            appCompatImageView2.setImageTintList(ColorStateList.valueOf(pdaVar.getIcon().f));
            appCompatTextView.setTextColor(pdaVar.getText().e);
            appCompatImageView.setImageTintList(ColorStateList.valueOf(pdaVar.getIcon().f));
            return;
        }
        if (iOrdinal == 2) {
            appCompatImageView2.setImageTintList(ColorStateList.valueOf(-16745729));
            appCompatTextView.setTextColor(-16745729);
            appCompatImageView.setImageTintList(ColorStateList.valueOf(-16745729));
        } else {
            if (iOrdinal != 3) {
                throw new NoWhenBranchMatchedException();
            }
            appCompatImageView2.setImageTintList(ColorStateList.valueOf(pdaVar.getIcon().f));
            appCompatTextView.setTextColor(pdaVar.getText().e);
            Drawable drawable = appCompatImageView.getDrawable();
            EnhancedVectorDrawable enhancedVectorDrawable = drawable instanceof EnhancedVectorDrawable ? (EnhancedVectorDrawable) drawable : null;
            if (enhancedVectorDrawable != null) {
                xs7.P(enhancedVectorDrawable, "background", pdaVar.b().a.f);
                xs7.P(enhancedVectorDrawable, "plus", pdaVar.getIcon().b);
            }
        }
    }

    public final void setActionMenuIconClickListener(u16 u16Var) {
        a24.Z(this.o, 300L, new p7d(u16Var, 12, this));
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public final void setOnDragIconTouchListener(i26 i26Var) {
        this.b.setOnTouchListener(new jg1(5, i26Var));
    }

    public final void setTitle(CharSequence charSequence) {
        this.c.setText(charSequence);
    }

    public final void setType(wye wyeVar) {
        int i;
        this.a = wyeVar;
        AppCompatImageView appCompatImageView = this.b;
        wye wyeVar2 = wye.o;
        int i2 = 0;
        appCompatImageView.setVisibility(wyeVar != wyeVar2 ? 0 : 8);
        int iOrdinal = wyeVar.ordinal();
        if (iOrdinal == 0) {
            i = phc.m1;
        } else if (iOrdinal == 1) {
            i = zhc.a0;
        } else if (iOrdinal == 2) {
            i = zhc.g;
        } else {
            if (iOrdinal != 3) {
                throw new NoWhenBranchMatchedException();
            }
            i = 0;
        }
        appCompatImageView.setImageResource(i);
        ((FrameLayout.LayoutParams) this.c.getLayoutParams()).setMarginStart(wyeVar != wyeVar2 ? a24.X(60 * dh4.c().getDisplayMetrics().density) : a24.X(12 * dh4.c().getDisplayMetrics().density));
        AppCompatImageView appCompatImageView2 = this.o;
        if (wyeVar != wye.b && wyeVar != wyeVar2) {
            i2 = 8;
        }
        appCompatImageView2.setVisibility(i2);
        int iOrdinal2 = wyeVar.ordinal();
        s59 s59Var = km4.y0;
        if (iOrdinal2 == 1) {
            int i3 = s59Var.r(appCompatImageView2).c().a.f;
            ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
            shapeDrawable.getPaint().setColor(-1);
            appCompatImageView2.setBackground(new RippleDrawable(ColorStateList.valueOf(i3), null, shapeDrawable));
            appCompatImageView2.setImageResource(phc.a);
        } else if (iOrdinal2 == 3) {
            appCompatImageView2.setImageDrawable(new EnhancedVectorDrawable(appCompatImageView2.getContext(), snb.ic_add_button_28));
        }
        onThemeChanged(s59Var.r(this));
    }
}
