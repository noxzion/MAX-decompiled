package defpackage;

import android.graphics.Bitmap;

/* loaded from: classes2.dex */
public final class p8c extends sg0 {
    public final /* synthetic */ gx7 a;

    public p8c(ex7 ex7Var) {
        this.a = ex7Var;
    }

    @Override // defpackage.gh0
    public final void e(g0 g0Var) {
        gx7 gx7Var = this.a;
        if (((ex7) gx7Var).h()) {
            return;
        }
        ((ex7) gx7Var).onError(g0Var.c());
    }

    @Override // defpackage.sg0
    public final void g(Bitmap bitmap) {
        gx7 gx7Var = this.a;
        if (((ex7) gx7Var).h()) {
            if (bitmap != null) {
                bitmap.recycle();
            }
        } else if (bitmap == null) {
            ((ex7) gx7Var).b();
        } else {
            ((ex7) gx7Var).a(bitmap);
        }
    }
}
