package defpackage;

import android.graphics.Typeface;

/* loaded from: classes.dex */
public final class wv1 extends hwf {
    public final Typeface d;
    public final vv1 e;
    public boolean f;

    public wv1(vv1 vv1Var, Typeface typeface) {
        this.d = typeface;
        this.e = vv1Var;
    }

    @Override // defpackage.hwf
    public final void p(int i) {
        if (this.f) {
            return;
        }
        this.e.r(this.d);
    }

    @Override // defpackage.hwf
    public final void q(Typeface typeface, boolean z) {
        if (this.f) {
            return;
        }
        this.e.r(typeface);
    }
}
