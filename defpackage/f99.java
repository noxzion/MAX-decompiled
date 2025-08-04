package defpackage;

/* loaded from: classes2.dex */
public final class f99 extends lbe {
    public String X;
    public ym8 c;
    public j22 o;

    public f99(ws8 ws8Var) {
        super(ws8Var);
    }

    @Override // defpackage.lbe
    public final void b(ws8 ws8Var, String str) {
        str.getClass();
        switch (str) {
            case "chatAccessToken":
                this.X = jjd.M(ws8Var);
                break;
            case "chat":
                this.o = j22.a(ws8Var);
                break;
            case "message":
                this.c = hhd.H(ws8Var);
                break;
            default:
                ws8Var.z();
                break;
        }
    }

    @Override // defpackage.eae
    public final String toString() {
        return "Response{, message=" + this.c + ", chat=" + this.o + "}";
    }
}
