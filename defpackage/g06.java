package defpackage;

import android.graphics.drawable.Animatable;

/* loaded from: classes.dex */
public final class g06 implements eo7, bs3 {
    public final /* synthetic */ dh0 a = new dh0();
    public final bs b = kjd.d("WrappingUtils");
    public int c = 6;

    @Override // defpackage.bs3
    public final void a(String str, oq6 oq6Var, Animatable animatable) {
        this.a.getClass();
    }

    @Override // defpackage.eo7
    public final void b(String str) {
        new f06();
        if (o23.R(this.b, str)) {
            return;
        }
        "Fresco:".concat(str);
    }

    @Override // defpackage.eo7
    public final void c(String str, String str2, Throwable th) {
        if (o23.R(this.b, str)) {
            return;
        }
        udd.T("Fresco:".concat(str), str2 + (th instanceof f06 ? "" : dr9.j(th)), new Object[0]);
    }

    @Override // defpackage.bs3
    public final void d(String str, Throwable th) {
        udd.s("Fresco:".concat("ControllerListener"), "onFailure " + str, th);
    }

    @Override // defpackage.bs3
    public final void e(Object obj, String str) {
        this.a.getClass();
    }

    @Override // defpackage.eo7
    public final void f(String str, String str2) {
        c(str, str2, new f06());
    }

    @Override // defpackage.bs3
    public final void g(String str) {
        this.a.getClass();
    }

    @Override // defpackage.bs3
    public final void h(String str, oq6 oq6Var) {
        this.a.getClass();
    }

    @Override // defpackage.eo7
    public final boolean i(int i) {
        return this.c <= i;
    }

    @Override // defpackage.eo7
    public final void j(int i) {
        this.c = i;
    }

    @Override // defpackage.bs3
    public final void k(String str, Throwable th) {
        udd.s("Fresco:".concat("ControllerListener"), "onIntermediateImageFailed " + str, th);
    }

    @Override // defpackage.eo7
    public final void w(String str, String str2, Throwable th) {
        if (o23.R(this.b, str)) {
            return;
        }
        udd.T("Fresco:".concat(str), str2 + (th instanceof f06 ? "" : dr9.j(th)), new Object[0]);
    }

    @Override // defpackage.eo7
    public final void e(String str, String str2, Throwable th) {
        if (o23.R(this.b, str)) {
            return;
        }
        udd.u("Fresco:".concat(str), th, str2, new Object[0]);
    }

    @Override // defpackage.eo7
    public final void d(String str, String str2, Throwable th) {
        if (o23.R(this.b, str)) {
            return;
        }
        udd.q("Fresco:".concat(str), str2 + (th instanceof f06 ? "" : dr9.j(th)));
    }

    @Override // defpackage.eo7
    public final void e(String str, String str2) {
        e(str, str2, new f06());
    }

    @Override // defpackage.eo7
    public final void w(String str, String str2) {
        w(str, str2, new f06());
    }

    @Override // defpackage.eo7
    public final void d(String str, String str2) {
        d(str, str2, new f06());
    }
}
