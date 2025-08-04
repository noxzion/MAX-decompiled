package defpackage;

import android.view.WindowInsets;

/* loaded from: classes.dex */
public class isf extends hsf {
    public qy6 n;
    public qy6 o;
    public qy6 p;

    public isf(nsf nsfVar, WindowInsets windowInsets) {
        super(nsfVar, windowInsets);
        this.n = null;
        this.o = null;
        this.p = null;
    }

    @Override // defpackage.lsf
    public qy6 g() {
        if (this.o == null) {
            this.o = qy6.c(this.c.getMandatorySystemGestureInsets());
        }
        return this.o;
    }

    @Override // defpackage.lsf
    public qy6 i() {
        if (this.n == null) {
            this.n = qy6.c(this.c.getSystemGestureInsets());
        }
        return this.n;
    }

    @Override // defpackage.lsf
    public qy6 k() {
        if (this.p == null) {
            this.p = qy6.c(this.c.getTappableElementInsets());
        }
        return this.p;
    }

    @Override // defpackage.lsf
    public nsf l(int i, int i2, int i3, int i4) {
        return nsf.f(null, this.c.inset(i, i2, i3, i4));
    }
}
