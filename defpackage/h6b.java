package defpackage;

/* loaded from: classes2.dex */
public final class h6b extends lbe {
    public uj3 c;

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
