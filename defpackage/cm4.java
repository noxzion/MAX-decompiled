package defpackage;

/* loaded from: classes2.dex */
public final class cm4 extends lbe {
    public long c;

    public cm4(ws8 ws8Var) {
        super(ws8Var);
    }

    @Override // defpackage.lbe
    public final void b(ws8 ws8Var, String str) {
        if (str.equals("time")) {
            this.c = jjd.J(ws8Var, 0L);
        } else {
            ws8Var.z();
        }
    }

    @Override // defpackage.eae
    public final String toString() {
        return us8.j(this.c, "Response{time=", "}");
    }
}
