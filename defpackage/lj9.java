package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class lj9 extends LinearLayout {
    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = 0;
        while (true) {
            if (!(i < getChildCount())) {
                return;
            }
            int i2 = i + 1;
            View childAt = getChildAt(i);
            if (childAt == null) {
                throw new IndexOutOfBoundsException();
            }
            ((add) childAt).b.d();
            i = i2;
        }
    }

    public final void setTabs(int i) {
        removeAllViews();
        for (int i2 = 0; i2 < i; i2++) {
            View addVar = new add(getContext());
            ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(a24.X(86 * dh4.c().getDisplayMetrics().density), a24.X(40 * dh4.c().getDisplayMetrics().density));
            float f = 4;
            marginLayoutParams.setMarginStart(a24.X(dh4.c().getDisplayMetrics().density * f));
            marginLayoutParams.setMarginEnd(a24.X(f * dh4.c().getDisplayMetrics().density));
            addVar.setLayoutParams(marginLayoutParams);
            addVar.setOutlineProvider(new eu3(dh4.c().getDisplayMetrics().density * 8.0f));
            addVar.setBackgroundColor(km4.y0.r(addVar).b().i);
            urd.B(new z9(3, (Continuation) null, 24), addVar);
            addView(addVar, i2);
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 0) {
            int i2 = 0;
            while (true) {
                if (!(i2 < getChildCount())) {
                    return;
                }
                int i3 = i2 + 1;
                View childAt = getChildAt(i2);
                if (childAt == null) {
                    throw new IndexOutOfBoundsException();
                }
                ((add) childAt).b.c();
                i2 = i3;
            }
        } else {
            int i4 = 0;
            while (true) {
                if (!(i4 < getChildCount())) {
                    return;
                }
                int i5 = i4 + 1;
                View childAt2 = getChildAt(i4);
                if (childAt2 == null) {
                    throw new IndexOutOfBoundsException();
                }
                ((add) childAt2).b.d();
                i4 = i5;
            }
        }
    }
}
