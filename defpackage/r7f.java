package defpackage;

import android.content.Context;
import android.view.View;
import one.me.sdk.uikit.common.views.OneMeDraweeView;

/* loaded from: classes.dex */
public final class r7f extends OneMeDraweeView {
    public final int[] G0;
    public q1f H0;

    public r7f(Context context) {
        super(context);
        this.G0 = new int[2];
    }

    @Override // defpackage.on4, android.widget.ImageView, android.view.View
    public final void onMeasure(int i, int i2) {
        q1f q1fVar = this.H0;
        if (q1fVar == null || View.MeasureSpec.getMode(i2) == 1073741824) {
            super.onMeasure(i, i2);
            return;
        }
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int i3 = q1fVar.c;
        int i4 = q1fVar.d;
        int[] iArr = this.G0;
        oyb.B(size, size2, i3, i4, iArr);
        setMeasuredDimension(iArr[0], iArr[1]);
    }
}
