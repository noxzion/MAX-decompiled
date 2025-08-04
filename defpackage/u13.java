package defpackage;

import android.graphics.drawable.Animatable;

/* loaded from: classes2.dex */
public final class u13 extends dh0 {
    public final /* synthetic */ v13 b;
    public final /* synthetic */ q13 c;

    public u13(v13 v13Var, q13 q13Var) {
        this.b = v13Var;
        this.c = q13Var;
    }

    @Override // defpackage.dh0, defpackage.bs3
    public final void a(String str, oq6 oq6Var, Animatable animatable) {
        v13 v13Var = this.b;
        v13Var.b.postInvalidate();
        v13Var.g.invoke(this.c.h());
    }

    @Override // defpackage.dh0, defpackage.bs3
    public final void d(String str, Throwable th) {
        udd.s("CollageImageAttachDraweeWrapper", "onFailure", th);
    }
}
