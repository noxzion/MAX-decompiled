package defpackage;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;

/* loaded from: classes2.dex */
public final class kn8 extends dh0 {
    public final xm8 b;
    public final o10 c;
    public boolean d = false;
    public final /* synthetic */ mn8 e;

    public kn8(mn8 mn8Var, xm8 xm8Var, o10 o10Var) {
        this.e = mn8Var;
        this.b = xm8Var;
        this.c = o10Var;
    }

    @Override // defpackage.dh0, defpackage.bs3
    public final void a(String str, oq6 oq6Var, Animatable animatable) {
        if (this.d) {
            return;
        }
        this.d = true;
        boolean z = oq6Var instanceof z03;
        o10 o10Var = this.c;
        if (z) {
            xs7.f((z03) oq6Var, o10Var);
        }
        if (ete.G(o10Var) || ete.J(o10Var) || o10Var.n.c()) {
            return;
        }
        g10 g10Var = g10.c;
        mn8 mn8Var = this.e;
        long j = mn8Var.C0.a.b;
        xm8 xm8Var = this.b;
        mn8Var.U(xm8Var, o10Var, g10Var, j == xm8Var.a.b);
        if (((o2a) mn8Var.a).n().c.g.getBoolean("app.media.save.to.gallery", false)) {
            sz szVar = new sz(this, 6, oq6Var);
            be8 be8Var = new be8(10);
            mbe mbeVarQ = ((o2a) mn8Var.a).q();
            mbeVarQ.getClass();
            tic.a(szVar, ((nbe) mbeVarQ).a(), null, be8Var, null);
        }
    }

    @Override // defpackage.dh0, defpackage.bs3
    public final void d(String str, Throwable th) {
        Drawable drawable = mn8.Z0;
        StringBuilder sb = new StringBuilder("Set photo attach failed, messageId ");
        mn8 mn8Var = this.e;
        sb.append(mn8Var.C0.a.b);
        udd.s("mn8", sb.toString(), th);
        if (th instanceof NullPointerException) {
            return;
        }
        g10 g10Var = g10.o;
        long j = mn8Var.C0.a.b;
        xm8 xm8Var = this.b;
        mn8Var.U(xm8Var, this.c, g10Var, j == xm8Var.a.b);
    }
}
