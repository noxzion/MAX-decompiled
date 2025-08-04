package defpackage;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.util.TypedValue;

/* loaded from: classes2.dex */
public abstract class dh4 {
    public static final t97 a = ez3.O(2, new xd3(17));

    public static final int a(Context context) {
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(R.attr.actionBarSize, typedValue, true)) {
            return TypedValue.complexToDimensionPixelSize(typedValue.data, context.getResources().getDisplayMetrics());
        }
        return 0;
    }

    public static final int b(int i) {
        return a24.X(i * c().getDisplayMetrics().density);
    }

    public static final Resources c() {
        return (Resources) a.getValue();
    }

    public static final float d(float f) {
        return TypedValue.applyDimension(2, f, c().getDisplayMetrics());
    }
}
