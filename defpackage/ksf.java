package defpackage;

import android.view.View;
import android.view.WindowInsets;

/* loaded from: classes.dex */
public final class ksf extends isf {
    public static final nsf q = nsf.f(null, WindowInsets.CONSUMED);

    public ksf(nsf nsfVar, WindowInsets windowInsets) {
        super(nsfVar, windowInsets);
    }

    @Override // defpackage.fsf, defpackage.lsf
    public final void d(View view) {
    }

    @Override // defpackage.fsf, defpackage.lsf
    public qy6 f(int i) {
        return qy6.c(this.c.getInsets(msf.a(i)));
    }

    @Override // defpackage.fsf, defpackage.lsf
    public boolean o(int i) {
        return this.c.isVisible(msf.a(i));
    }
}
