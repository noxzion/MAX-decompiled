package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;

/* loaded from: classes.dex */
public final class uy2 extends oi0 {
    public int h;
    public int i;
    public int j;

    /* JADX WARN: Illegal instructions before constructor call */
    public uy2(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        int i = wlb.circularProgressIndicatorStyle;
        int i2 = ty2.E0;
        super(context, attributeSet, i, i2);
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(vmb.mtrl_progress_circular_size_medium);
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(vmb.mtrl_progress_circular_inset_medium);
        int[] iArr = xvb.CircularProgressIndicator;
        she.a(context, attributeSet, i, i2);
        she.b(context, attributeSet, iArr, i, i2, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i, i2);
        this.h = Math.max(wx3.j(context, typedArrayObtainStyledAttributes, xvb.CircularProgressIndicator_indicatorSize, dimensionPixelSize), this.a * 2);
        this.i = wx3.j(context, typedArrayObtainStyledAttributes, xvb.CircularProgressIndicator_indicatorInset, dimensionPixelSize2);
        this.j = typedArrayObtainStyledAttributes.getInt(xvb.CircularProgressIndicator_indicatorDirectionCircular, 0);
        typedArrayObtainStyledAttributes.recycle();
        a();
    }
}
