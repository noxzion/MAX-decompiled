package defpackage;

/* loaded from: classes2.dex */
public final class rj2 extends lbe {
    public j22 c;

    public rj2(ws8 ws8Var) {
        super(ws8Var);
    }

    @Override // defpackage.lbe
    public final void b(ws8 ws8Var, String str) {
        str.getClass();
        if (str.equals("chat")) {
            this.c = j22.a(ws8Var);
        } else {
            ws8Var.z();
        }
    }

    @Override // defpackage.eae
    public final String toString() {
        return "{chat=" + this.c + "}";
    }
}
