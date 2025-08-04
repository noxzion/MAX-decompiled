package defpackage;

/* loaded from: classes.dex */
public final class un1 extends n3 {
    public final /* synthetic */ vn1 w0;

    public un1(vn1 vn1Var) {
        this.w0 = vn1Var;
    }

    @Override // defpackage.n3
    public final String g() {
        sn1 sn1Var = (sn1) this.w0.a.get();
        if (sn1Var == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return "tag=[" + sn1Var.a + "]";
    }
}
