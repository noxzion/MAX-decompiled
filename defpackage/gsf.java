package defpackage;

import android.view.WindowInsets;

/* loaded from: classes.dex */
public abstract class gsf extends fsf {
    public qy6 m;

    public gsf(nsf nsfVar, WindowInsets windowInsets) {
        super(nsfVar, windowInsets);
        this.m = null;
    }

    @Override // defpackage.lsf
    public nsf b() {
        return nsf.f(null, this.c.consumeStableInsets());
    }

    @Override // defpackage.lsf
    public nsf c() {
        return nsf.f(null, this.c.consumeSystemWindowInsets());
    }

    @Override // defpackage.lsf
    public final qy6 h() {
        if (this.m == null) {
            WindowInsets windowInsets = this.c;
            this.m = qy6.b(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        }
        return this.m;
    }

    @Override // defpackage.lsf
    public boolean m() {
        return this.c.isConsumed();
    }
}
