package defpackage;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;

/* loaded from: classes.dex */
public abstract class oi0 {
    public int a;
    public int b;
    public int[] c;
    public int d;
    public int e;
    public int f;
    public int g;

    public oi0(Context context, AttributeSet attributeSet, int i, int i2) throws Resources.NotFoundException {
        this.c = new int[0];
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(vmb.mtrl_progress_track_thickness);
        int[] iArr = xvb.BaseProgressIndicator;
        she.a(context, attributeSet, i, i2);
        she.b(context, attributeSet, iArr, i, i2, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i, i2);
        this.a = wx3.j(context, typedArrayObtainStyledAttributes, xvb.BaseProgressIndicator_trackThickness, dimensionPixelSize);
        this.b = Math.min(wx3.j(context, typedArrayObtainStyledAttributes, xvb.BaseProgressIndicator_trackCornerRadius, 0), this.a / 2);
        this.e = typedArrayObtainStyledAttributes.getInt(xvb.BaseProgressIndicator_showAnimationBehavior, 0);
        this.f = typedArrayObtainStyledAttributes.getInt(xvb.BaseProgressIndicator_hideAnimationBehavior, 0);
        this.g = typedArrayObtainStyledAttributes.getDimensionPixelSize(xvb.BaseProgressIndicator_indicatorTrackGapSize, 0);
        if (!typedArrayObtainStyledAttributes.hasValue(xvb.BaseProgressIndicator_indicatorColor)) {
            this.c = new int[]{vx3.p(wlb.colorPrimary, -1, context)};
        } else if (typedArrayObtainStyledAttributes.peekValue(xvb.BaseProgressIndicator_indicatorColor).type != 1) {
            this.c = new int[]{typedArrayObtainStyledAttributes.getColor(xvb.BaseProgressIndicator_indicatorColor, -1)};
        } else {
            int[] intArray = context.getResources().getIntArray(typedArrayObtainStyledAttributes.getResourceId(xvb.BaseProgressIndicator_indicatorColor, -1));
            this.c = intArray;
            if (intArray.length == 0) {
                throw new IllegalArgumentException("indicatorColors cannot be empty when indicatorColor is not used.");
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(xvb.BaseProgressIndicator_trackColor)) {
            this.d = typedArrayObtainStyledAttributes.getColor(xvb.BaseProgressIndicator_trackColor, -1);
        } else {
            this.d = this.c[0];
            TypedArray typedArrayObtainStyledAttributes2 = context.getTheme().obtainStyledAttributes(new int[]{R.attr.disabledAlpha});
            float f = typedArrayObtainStyledAttributes2.getFloat(0, 0.2f);
            typedArrayObtainStyledAttributes2.recycle();
            this.d = vx3.j(this.d, (int) (f * 255.0f));
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public void a() {
        if (this.g < 0) {
            throw new IllegalArgumentException("indicatorTrackGapSize must be >= 0.");
        }
    }
}
