package defpackage;

import android.content.res.Resources;
import android.view.View;

/* loaded from: classes.dex */
public final class nr5 extends p4a {
    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final void onMeasure(int i, int i2) throws Resources.NotFoundException, NumberFormatException {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(rf0.l(12, dh4.c().getDisplayMetrics().density, 2, View.MeasureSpec.getSize(i2)) - a24.X(128 * dh4.c().getDisplayMetrics().density), 1073741824));
    }
}
