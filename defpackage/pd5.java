package defpackage;

/* loaded from: classes2.dex */
public final class pd5 extends lbe {
    public String c;

    public pd5(ws8 ws8Var) {
        super(ws8Var);
    }

    @Override // defpackage.lbe
    public final void b(ws8 ws8Var, String str) {
        str.getClass();
        if (str.equals("url")) {
            this.c = jjd.M(ws8Var);
        } else {
            ws8Var.z();
        }
    }

    @Override // defpackage.eae
    public final String toString() {
        return wn6.i("{url='", this.c, "'}");
    }
}
