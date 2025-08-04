package defpackage;

import android.graphics.Bitmap;
import com.facebook.imagepipeline.image.CloseableStaticBitmap;

/* loaded from: classes.dex */
public abstract class sg0 extends gh0 {
    @Override // defpackage.gh0
    public final void f(g0 g0Var) {
        if (g0Var.h()) {
            e13 e13Var = (e13) g0Var.e();
            try {
                g((e13Var == null || !(e13Var.e0() instanceof CloseableStaticBitmap)) ? null : ((CloseableStaticBitmap) e13Var.e0()).getUnderlyingBitmap());
            } finally {
                e13.S(e13Var);
            }
        }
    }

    public abstract void g(Bitmap bitmap);
}
