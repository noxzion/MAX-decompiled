package defpackage;

import android.graphics.Bitmap;

/* loaded from: classes.dex */
public final class gs extends mxa {
    public final cn0 a;
    public final lv1 b;

    public gs(cn0 cn0Var, lv1 lv1Var) {
        this.a = cn0Var;
        this.b = lv1Var;
    }

    @Override // defpackage.mxa
    public final e13 c(int i, int i2, Bitmap.Config config) {
        int iC = mn0.c(i, i2, config);
        cn0 cn0Var = this.a;
        Bitmap bitmap = (Bitmap) cn0Var.get(iC);
        if (bitmap.getAllocationByteCount() < mn0.b(config) * i * i2) {
            throw new IllegalStateException("Check failed.".toString());
        }
        bitmap.reconfigure(i, i2, config);
        return e13.p0(bitmap, cn0Var, (nfc) this.b.b);
    }
}
