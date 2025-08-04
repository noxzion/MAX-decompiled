package defpackage;

import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public abstract class n27 {
    public int a = -1;
    public final int b;
    public final int c;
    public static final l27 o = new l27(0);
    public static final l27 X = new l27(1);

    public n27(int i, int i2) {
        this.b = i2;
        this.c = i;
    }

    public static int b(int i, int i2) {
        int i3;
        int i4 = i & 3158064;
        if (i4 == 0) {
            return i;
        }
        int i5 = i & (~i4);
        if (i2 == 0) {
            i3 = i4 >> 2;
        } else {
            int i6 = i4 >> 1;
            i5 |= (-3158065) & i6;
            i3 = (i6 & 3158064) >> 2;
        }
        return i5 | i3;
    }

    public static int c(int i, int i2) {
        int i3;
        int i4 = i & 789516;
        if (i4 == 0) {
            return i;
        }
        int i5 = i & (~i4);
        if (i2 == 0) {
            i3 = i4 << 2;
        } else {
            int i6 = i4 << 1;
            i5 |= (-789517) & i6;
            i3 = (i6 & 789516) << 2;
        }
        return i5 | i3;
    }

    public void a(RecyclerView recyclerView, b7c b7cVar) {
        View view = b7cVar.a;
        Object tag = view.getTag(hob.item_touch_helper_previous_elevation);
        if (tag instanceof Float) {
            float fFloatValue = ((Float) tag).floatValue();
            WeakHashMap weakHashMap = eaf.a;
            t9f.s(view, fFloatValue);
        }
        view.setTag(hob.item_touch_helper_previous_elevation, null);
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
    }

    public float d(float f) {
        return f;
    }

    public float e() {
        return 0.5f;
    }

    public final int f(RecyclerView recyclerView, int i, int i2, long j) {
        if (this.a == -1) {
            this.a = recyclerView.getResources().getDimensionPixelSize(umb.item_touch_helper_max_drag_scroll_per_frame);
        }
        int interpolation = (int) (o.getInterpolation(j <= 2000 ? j / 2000.0f : 1.0f) * ((int) (X.getInterpolation(Math.min(1.0f, (Math.abs(i2) * 1.0f) / i)) * ((int) Math.signum(i2)) * this.a)));
        return interpolation == 0 ? i2 > 0 ? 1 : -1 : interpolation;
    }

    public boolean g() {
        return true;
    }

    public void h(Canvas canvas, RecyclerView recyclerView, b7c b7cVar, float f, float f2, int i, boolean z) {
        View view = b7cVar.a;
        if (z && view.getTag(hob.item_touch_helper_previous_elevation) == null) {
            WeakHashMap weakHashMap = eaf.a;
            Float fValueOf = Float.valueOf(t9f.i(view));
            int childCount = recyclerView.getChildCount();
            float f3 = 0.0f;
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = recyclerView.getChildAt(i2);
                if (childAt != view) {
                    WeakHashMap weakHashMap2 = eaf.a;
                    float fI = t9f.i(childAt);
                    if (fI > f3) {
                        f3 = fI;
                    }
                }
            }
            t9f.s(view, f3 + 1.0f);
            view.setTag(hob.item_touch_helper_previous_elevation, fValueOf);
        }
        view.setTranslationX(f);
        view.setTranslationY(f2);
    }

    public abstract boolean i(b7c b7cVar, b7c b7cVar2);

    public void j(b7c b7cVar, int i) {
    }
}
