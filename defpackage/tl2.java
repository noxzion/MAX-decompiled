package defpackage;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.widget.FrameLayout;

/* loaded from: classes.dex */
public final class tl2 extends FrameLayout {
    @Override // android.view.ViewGroup
    public final void measureChildWithMargins(View view, int i, int i2, int i3, int i4) {
        if (view == null || view.getId() != j2a.b) {
            super.measureChildWithMargins(view, i, i2, i3, i4);
            return;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE);
        int measuredHeight = findViewById(j2a.o).getMeasuredHeight();
        int measuredHeight2 = findViewById(j2a.l).getMeasuredHeight();
        int i5 = Build.VERSION.SDK_INT;
        super.measureChildWithMargins(view, i, i2, iMakeMeasureSpec, Math.max(i4, measuredHeight + measuredHeight2 + (i5 >= 30 ? getRootWindowInsets().getInsetsIgnoringVisibility(WindowInsets.Type.systemBars()).top : getRootWindowInsets().getStableInsetTop()) + (i5 >= 30 ? getRootWindowInsets().getInsetsIgnoringVisibility(WindowInsets.Type.systemBars()).bottom : getRootWindowInsets().getStableInsetBottom())));
    }
}
