package defpackage;

import android.view.WindowInsets;

/* loaded from: classes.dex */
public class csf extends esf {
    public final WindowInsets.Builder c;

    public csf() {
        this.c = new WindowInsets.Builder();
    }

    @Override // defpackage.esf
    public nsf b() {
        a();
        nsf nsfVarF = nsf.f(null, this.c.build());
        nsfVarF.a.p(this.b);
        return nsfVarF;
    }

    @Override // defpackage.esf
    public void d(qy6 qy6Var) {
        this.c.setMandatorySystemGestureInsets(qy6Var.d());
    }

    @Override // defpackage.esf
    public void e(qy6 qy6Var) {
        this.c.setSystemGestureInsets(qy6Var.d());
    }

    @Override // defpackage.esf
    public void f(qy6 qy6Var) {
        this.c.setSystemWindowInsets(qy6Var.d());
    }

    @Override // defpackage.esf
    public void g(qy6 qy6Var) {
        this.c.setTappableElementInsets(qy6Var.d());
    }

    public void i(qy6 qy6Var) {
        this.c.setStableInsets(qy6Var.d());
    }

    public csf(nsf nsfVar) {
        WindowInsets.Builder builder;
        super(nsfVar);
        WindowInsets windowInsetsE = nsfVar.e();
        if (windowInsetsE != null) {
            builder = new WindowInsets.Builder(windowInsetsE);
        } else {
            builder = new WindowInsets.Builder();
        }
        this.c = builder;
    }
}
