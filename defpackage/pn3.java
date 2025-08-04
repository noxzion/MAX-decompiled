package defpackage;

/* loaded from: classes2.dex */
public final class pn3 extends lbe {
    public uj3 c;

    @Override // defpackage.lbe
    public final void b(ws8 ws8Var, String str) {
        str.getClass();
        if (str.equals("contact")) {
            this.c = uj3.e(ws8Var);
        } else {
            ws8Var.z();
        }
    }

    @Override // defpackage.eae
    public final String toString() {
        return "{contact=" + this.c + "}";
    }
}
