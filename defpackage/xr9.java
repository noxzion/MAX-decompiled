package defpackage;

/* loaded from: classes.dex */
public final class xr9 implements l77 {
    public final l77 a = d0e.a;
    public final tyc b = new tyc(d0e.b);

    @Override // defpackage.l77
    public final Object a(b9 b9Var) {
        if (b9Var.r()) {
            return b9Var.u(this.a);
        }
        return null;
    }

    @Override // defpackage.l77
    public final void b(ur3 ur3Var, Object obj) {
        if (obj != null) {
            ur3Var.l(this.a, obj);
        } else {
            ur3Var.h();
        }
    }

    @Override // defpackage.l77
    public final syc d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && xr9.class == obj.getClass() && hhd.f(this.a, ((xr9) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
