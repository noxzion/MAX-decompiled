package defpackage;

/* loaded from: classes2.dex */
public final class ol9 extends lbe {
    public ra3 c;

    @Override // defpackage.lbe
    public final void b(ws8 ws8Var, String str) {
        str.getClass();
        if (str.equals("config")) {
            this.c = wx3.y(ws8Var);
        } else {
            ws8Var.z();
        }
    }

    @Override // defpackage.eae
    public final String toString() {
        return "{config=" + this.c + "}";
    }
}
