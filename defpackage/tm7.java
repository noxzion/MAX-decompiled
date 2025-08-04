package defpackage;

/* loaded from: classes2.dex */
public final class tm7 extends lbe {
    public ym8 c;

    public tm7(ws8 ws8Var) {
        super(ws8Var);
    }

    @Override // defpackage.lbe
    public final void b(ws8 ws8Var, String str) {
        str.getClass();
        if (str.equals("message")) {
            this.c = hhd.H(ws8Var);
        } else {
            ws8Var.z();
        }
    }

    @Override // defpackage.eae
    public final String toString() {
        return "{message=" + this.c + "}";
    }
}
