package defpackage;

/* loaded from: classes2.dex */
public final class lk1 extends lbe {
    public ci9 X;
    public String Y;
    public String c;
    public long o;

    public lk1(ws8 ws8Var) {
        super(ws8Var);
    }

    @Override // defpackage.lbe
    public final void b(ws8 ws8Var, String str) {
        str.getClass();
        switch (str) {
            case "conversationId":
                this.c = jjd.M(ws8Var);
                break;
            case "joinLink":
                this.Y = jjd.M(ws8Var);
                break;
            case "peerId":
                this.o = jjd.J(ws8Var, 0L);
                break;
            case "turnServer":
                this.X = ci9.h(ws8Var);
                break;
            default:
                ws8Var.z();
                break;
        }
    }

    @Override // defpackage.eae
    public final String toString() {
        return "{conversationId='" + this.c + "', peerId=" + this.o + ", turnServer=" + this.X + ", joinLink=" + this.Y + "}";
    }
}
