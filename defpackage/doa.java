package defpackage;

/* loaded from: classes2.dex */
public final class doa extends lbe {
    public Long X;
    public int Y;
    public String c;
    public uj3 o;

    public doa(ws8 ws8Var) {
        super(ws8Var);
    }

    @Override // defpackage.lbe
    public final void b(ws8 ws8Var, String str) {
        str.getClass();
        switch (str) {
            case "profile":
                this.o = uj3.e(ws8Var);
                break;
            case "phone":
                this.X = Long.valueOf(jjd.J(ws8Var, 0L));
                break;
            case "token":
                this.c = jjd.M(ws8Var);
                break;
            case "tokenType":
                this.Y = us8.v(jjd.M(ws8Var));
                break;
            default:
                ws8Var.z();
                break;
        }
    }

    @Override // defpackage.eae
    public final String toString() {
        return "{token='" + this.c + "', profile=" + this.o + ", phone=" + this.X + ", tokenType=" + us8.q(this.Y) + "}";
    }
}
