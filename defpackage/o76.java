package defpackage;

/* loaded from: classes.dex */
public final class o76 implements jrd {
    public final qze a;
    public final vde b;

    public o76(qze qzeVar, vde vdeVar) {
        this.a = qzeVar;
        this.b = vdeVar;
    }

    @Override // defpackage.jrd
    public final boolean a(Exception exc) {
        this.b.c(exc);
        return true;
    }

    @Override // defpackage.jrd
    public final boolean b(ha0 ha0Var) {
        if (ha0Var.b != 4 || this.a.a(ha0Var)) {
            return false;
        }
        String str = ha0Var.c;
        if (str == null) {
            throw new NullPointerException("Null token");
        }
        this.b.b(new t90(ha0Var.e, str, ha0Var.f));
        return true;
    }
}
