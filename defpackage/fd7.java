package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class fd7 extends ni0 {
    public static final int E0 = kvb.Widget_MaterialComponents_LinearProgressIndicator;

    @Override // defpackage.ni0
    public final oi0 a(Context context, AttributeSet attributeSet) {
        int i = wlb.linearProgressIndicatorStyle;
        int i2 = E0;
        gd7 gd7Var = new gd7(context, attributeSet, i, i2);
        int[] iArr = xvb.LinearProgressIndicator;
        int i3 = wlb.linearProgressIndicatorStyle;
        she.a(context, attributeSet, i3, i2);
        she.b(context, attributeSet, iArr, i3, i2, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i3, i2);
        gd7Var.h = typedArrayObtainStyledAttributes.getInt(xvb.LinearProgressIndicator_indeterminateAnimationType, 1);
        gd7Var.i = typedArrayObtainStyledAttributes.getInt(xvb.LinearProgressIndicator_indicatorDirectionLinear, 0);
        gd7Var.k = Math.min(typedArrayObtainStyledAttributes.getDimensionPixelSize(xvb.LinearProgressIndicator_trackStopIndicatorSize, 0), gd7Var.a);
        typedArrayObtainStyledAttributes.recycle();
        gd7Var.a();
        gd7Var.j = gd7Var.i == 1;
        return gd7Var;
    }

    @Override // defpackage.ni0
    public final void b(int i) {
        oi0 oi0Var = this.a;
        if (oi0Var != null && ((gd7) oi0Var).h == 0 && isIndeterminate()) {
            return;
        }
        super.b(i);
    }

    public int getIndeterminateAnimationType() {
        return ((gd7) this.a).h;
    }

    public int getIndicatorDirection() {
        return ((gd7) this.a).i;
    }

    public int getTrackStopIndicatorSize() {
        return ((gd7) this.a).k;
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        oi0 oi0Var = this.a;
        gd7 gd7Var = (gd7) oi0Var;
        boolean z2 = true;
        if (((gd7) oi0Var).i != 1) {
            WeakHashMap weakHashMap = eaf.a;
            if ((getLayoutDirection() != 1 || ((gd7) oi0Var).i != 2) && (getLayoutDirection() != 0 || ((gd7) oi0Var).i != 3)) {
                z2 = false;
            }
        }
        gd7Var.j = z2;
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        int paddingRight = i - (getPaddingRight() + getPaddingLeft());
        int paddingBottom = i2 - (getPaddingBottom() + getPaddingTop());
        pv6 indeterminateDrawable = getIndeterminateDrawable();
        if (indeterminateDrawable != null) {
            indeterminateDrawable.setBounds(0, 0, paddingRight, paddingBottom);
        }
        df4 progressDrawable = getProgressDrawable();
        if (progressDrawable != null) {
            progressDrawable.setBounds(0, 0, paddingRight, paddingBottom);
        }
    }

    public void setIndeterminateAnimationType(int i) {
        oi0 oi0Var = this.a;
        if (((gd7) oi0Var).h == i) {
            return;
        }
        if (c() && isIndeterminate()) {
            throw new IllegalStateException("Cannot change indeterminate animation type while the progress indicator is show in indeterminate mode.");
        }
        ((gd7) oi0Var).h = i;
        ((gd7) oi0Var).a();
        if (i == 0) {
            pv6 indeterminateDrawable = getIndeterminateDrawable();
            xc7 xc7Var = new xc7((gd7) oi0Var);
            indeterminateDrawable.B0 = xc7Var;
            xc7Var.b = indeterminateDrawable;
        } else {
            pv6 indeterminateDrawable2 = getIndeterminateDrawable();
            zc7 zc7Var = new zc7(getContext(), (gd7) oi0Var);
            indeterminateDrawable2.B0 = zc7Var;
            zc7Var.b = indeterminateDrawable2;
        }
        invalidate();
    }

    @Override // defpackage.ni0
    public void setIndicatorColor(int... iArr) {
        super.setIndicatorColor(iArr);
        ((gd7) this.a).a();
    }

    public void setIndicatorDirection(int i) {
        oi0 oi0Var = this.a;
        ((gd7) oi0Var).i = i;
        gd7 gd7Var = (gd7) oi0Var;
        boolean z = true;
        if (i != 1) {
            WeakHashMap weakHashMap = eaf.a;
            if ((getLayoutDirection() != 1 || ((gd7) oi0Var).i != 2) && (getLayoutDirection() != 0 || i != 3)) {
                z = false;
            }
        }
        gd7Var.j = z;
        invalidate();
    }

    @Override // defpackage.ni0
    public void setTrackCornerRadius(int i) {
        super.setTrackCornerRadius(i);
        ((gd7) this.a).a();
        invalidate();
    }

    public void setTrackStopIndicatorSize(int i) {
        oi0 oi0Var = this.a;
        if (((gd7) oi0Var).k != i) {
            ((gd7) oi0Var).k = Math.min(i, ((gd7) oi0Var).a);
            ((gd7) oi0Var).a();
            invalidate();
        }
    }
}
