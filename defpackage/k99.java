package defpackage;

/* loaded from: classes2.dex */
public final class k99 extends lbe {
    public zy c;

    public k99(ws8 ws8Var) {
        super(ws8Var);
    }

    @Override // defpackage.lbe
    public final void b(ws8 ws8Var, String str) {
        str.getClass();
        if (str.equals("attachments")) {
            this.c = zy.a(ws8Var);
        } else {
            ws8Var.z();
        }
    }

    @Override // defpackage.eae
    public final String toString() {
        return "{attaches=" + this.c + "}";
    }
}
