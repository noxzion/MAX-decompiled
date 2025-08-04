package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public abstract class cj0 extends FrameLayout {
    public static final w6f A0 = new w6f(1);
    public final ead a;
    public int b;
    public final float c;
    public final float o;
    public final int w0;
    public final int x0;
    public ColorStateList y0;
    public PorterDuff.Mode z0;

    /* JADX WARN: Multi-variable type inference failed */
    public cj0(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        GradientDrawable gradientDrawable;
        super(tw7.a(context, attributeSet, 0, 0), attributeSet);
        Context context2 = getContext();
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, xvb.SnackbarLayout);
        if (typedArrayObtainStyledAttributes.hasValue(xvb.SnackbarLayout_elevation)) {
            float dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(xvb.SnackbarLayout_elevation, 0);
            WeakHashMap weakHashMap = eaf.a;
            t9f.s(this, dimensionPixelSize);
        }
        this.b = typedArrayObtainStyledAttributes.getInt(xvb.SnackbarLayout_animationMode, 0);
        if (typedArrayObtainStyledAttributes.hasValue(xvb.SnackbarLayout_shapeAppearance) || typedArrayObtainStyledAttributes.hasValue(xvb.SnackbarLayout_shapeAppearanceOverlay)) {
            this.a = ead.b(context2, attributeSet, 0, 0).c();
        }
        this.c = typedArrayObtainStyledAttributes.getFloat(xvb.SnackbarLayout_backgroundOverlayColorAlpha, 1.0f);
        setBackgroundTintList(wx3.i(context2, typedArrayObtainStyledAttributes, xvb.SnackbarLayout_backgroundTint));
        setBackgroundTintMode(gwf.F(typedArrayObtainStyledAttributes.getInt(xvb.SnackbarLayout_backgroundTintMode, -1), PorterDuff.Mode.SRC_IN));
        this.o = typedArrayObtainStyledAttributes.getFloat(xvb.SnackbarLayout_actionTextColorAlpha, 1.0f);
        this.w0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(xvb.SnackbarLayout_android_maxWidth, -1);
        this.x0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(xvb.SnackbarLayout_maxActionInlineWidth, -1);
        typedArrayObtainStyledAttributes.recycle();
        setOnTouchListener(A0);
        setFocusable(true);
        if (getBackground() == null) {
            int iC = vx3.C(vx3.r(this, wlb.colorSurface), getBackgroundOverlayColorAlpha(), vx3.r(this, wlb.colorOnSurface));
            ead eadVar = this.a;
            if (eadVar != null) {
                int i = dj0.a;
                lw7 lw7Var = new lw7(eadVar);
                lw7Var.l(ColorStateList.valueOf(iC));
                gradientDrawable = lw7Var;
            } else {
                Resources resources = getResources();
                int i2 = dj0.a;
                float dimension = resources.getDimension(vmb.mtrl_snackbar_background_corner_radius);
                GradientDrawable gradientDrawable2 = new GradientDrawable();
                gradientDrawable2.setShape(0);
                gradientDrawable2.setCornerRadius(dimension);
                gradientDrawable2.setColor(iC);
                gradientDrawable = gradientDrawable2;
            }
            ColorStateList colorStateList = this.y0;
            if (colorStateList != null) {
                um4.h(gradientDrawable, colorStateList);
            }
            WeakHashMap weakHashMap2 = eaf.a;
            setBackground(gradientDrawable);
        }
    }

    private void setBaseTransientBottomBar(dj0 dj0Var) {
    }

    public float getActionTextColorAlpha() {
        return this.o;
    }

    public int getAnimationMode() {
        return this.b;
    }

    public float getBackgroundOverlayColorAlpha() {
        return this.c;
    }

    public int getMaxInlineActionWidth() {
        return this.x0;
    }

    public int getMaxWidth() {
        return this.w0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        WeakHashMap weakHashMap = eaf.a;
        r9f.c(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int i3 = this.w0;
        if (i3 <= 0 || getMeasuredWidth() <= i3) {
            return;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), i2);
    }

    public void setAnimationMode(int i) {
        this.b = i;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable != null && this.y0 != null) {
            drawable = drawable.mutate();
            um4.h(drawable, this.y0);
            um4.i(drawable, this.z0);
        }
        super.setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        this.y0 = colorStateList;
        if (getBackground() != null) {
            Drawable drawableMutate = getBackground().mutate();
            um4.h(drawableMutate, colorStateList);
            um4.i(drawableMutate, this.z0);
            if (drawableMutate != getBackground()) {
                super.setBackgroundDrawable(drawableMutate);
            }
        }
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        this.z0 = mode;
        if (getBackground() != null) {
            Drawable drawableMutate = getBackground().mutate();
            um4.i(drawableMutate, mode);
            if (drawableMutate != getBackground()) {
                super.setBackgroundDrawable(drawableMutate);
            }
        }
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        super.setLayoutParams(layoutParams);
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            new Rect(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
        }
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        setOnTouchListener(onClickListener != null ? null : A0);
        super.setOnClickListener(onClickListener);
    }
}
