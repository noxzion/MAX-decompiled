package defpackage;

import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;

/* loaded from: classes.dex */
public final class fp5 extends chd {
    public static final ShapeDrawable J0;

    static {
        ShapeDrawable shapeDrawable = new ShapeDrawable();
        float f = dh4.c().getDisplayMetrics().density * 16.0f;
        float[] fArr = new float[8];
        for (int i = 0; i < 8; i++) {
            fArr[i] = f;
        }
        shapeDrawable.setShape(new RoundRectShape(fArr, null, null));
        J0 = shapeDrawable;
    }

    @Override // defpackage.chd
    public final void A(pg7 pg7Var) {
    }
}
