package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RatingBar;

/* loaded from: classes.dex */
public final class on extends RatingBar {
    public final mn a;

    /* JADX WARN: Illegal instructions before constructor call */
    public on(Context context, AttributeSet attributeSet) {
        int i = ylb.ratingBarStyle;
        super(context, attributeSet, i);
        vhe.a(getContext(), this);
        mn mnVar = new mn(0, this);
        this.a = mnVar;
        mnVar.Q(attributeSet, i);
    }

    @Override // android.widget.RatingBar, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final synchronized void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        Bitmap bitmap = (Bitmap) this.a.c;
        if (bitmap != null) {
            setMeasuredDimension(View.resolveSizeAndState(bitmap.getWidth() * getNumStars(), i, 0), getMeasuredHeight());
        }
    }
}
