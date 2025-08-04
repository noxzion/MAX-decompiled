package defpackage;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;

/* loaded from: classes2.dex */
public final class h1b implements View.OnLayoutChangeListener {
    public final /* synthetic */ float a;
    public final /* synthetic */ float b;
    public final /* synthetic */ View c;

    public h1b(View view, float f, float f2) {
        this.a = f;
        this.b = f2;
        this.c = view;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        view.removeOnLayoutChangeListener(this);
        int iX = a24.X(this.a);
        int iX2 = a24.X(this.b);
        View view2 = this.c;
        View rootView = view2.getRootView();
        Rect rect = i1b.a;
        rootView.getWindowVisibleDisplayFrame(rect);
        if (Build.VERSION.SDK_INT >= 30) {
            rect.bottom -= rootView.getRootWindowInsets().getInsets(8).bottom;
        }
        float f = 8;
        int iP = me4.p(f, dh4.c().getDisplayMetrics().density, rect.bottom - iX2);
        int iP2 = me4.p(f, dh4.c().getDisplayMetrics().density, rect.top + iX2);
        int measuredHeight = view2.getMeasuredHeight();
        if (iP > measuredHeight) {
            iX2 = me4.c(f, dh4.c().getDisplayMetrics().density, iX2);
        } else if (iP2 > measuredHeight) {
            iX2 = me4.p(f, dh4.c().getDisplayMetrics().density, iX2 - measuredHeight);
        }
        int measuredWidth = view2.getMeasuredWidth();
        if (iX + measuredWidth >= rootView.getWidth()) {
            iX = (rootView.getWidth() - measuredWidth) - 8;
        }
        view2.setX(iX);
        view2.setY(iX2);
    }
}
