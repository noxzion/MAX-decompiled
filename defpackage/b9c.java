package defpackage;

/* loaded from: classes2.dex */
public final class b9c extends lbe {
    public uj3 c;

    public b9c(ws8 ws8Var) {
        super(ws8Var);
    }

    @Override // defpackage.lbe
    public final void b(ws8 ws8Var, String str) {
        if (str.equals("profile")) {
            this.c = uj3.e(ws8Var);
        } else {
            ws8Var.z();
        }
    }

    @Override // defpackage.eae
    public final String toString() {
        return "{contactInfo=" + this.c + "}";
    }
}
