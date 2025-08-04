package defpackage;

/* loaded from: classes.dex */
public final class h86 implements jrd {
    public final vde a;

    public h86(vde vdeVar) {
        this.a = vdeVar;
    }

    @Override // defpackage.jrd
    public final boolean a(Exception exc) {
        return false;
    }

    @Override // defpackage.jrd
    public final boolean b(ha0 ha0Var) {
        int i = ha0Var.b;
        if (i != 3 && i != 4 && i != 5) {
            return false;
        }
        this.a.d(ha0Var.a);
        return true;
    }
}
