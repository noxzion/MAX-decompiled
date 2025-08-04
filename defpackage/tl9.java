package defpackage;

/* loaded from: classes2.dex */
public final class tl9 extends lbe {
    public long X;
    public nzc Y;
    public long c;
    public long o;

    public tl9(ws8 ws8Var) {
        super(ws8Var);
    }

    @Override // defpackage.lbe
    public final void b(ws8 ws8Var, String str) {
        str.getClass();
        switch (str) {
            case "chatId":
                this.c = jjd.J(ws8Var, 0L);
                break;
            case "userId":
                this.o = jjd.J(ws8Var, 0L);
                break;
            case "time":
                this.X = jjd.J(ws8Var, 0L);
                break;
            case "draft":
                this.Y = lp.B(ws8Var);
                break;
            default:
                ws8Var.z();
                break;
        }
    }

    @Override // defpackage.eae
    public final String toString() {
        long j = this.c;
        long j2 = this.o;
        long j3 = this.X;
        nzc nzcVar = this.Y;
        StringBuilder sbK = hr1.k(j, "Response{chatId=", "userId=");
        sbK.append(j2);
        hr1.s(sbK, ", time=", j3, ", draft=");
        sbK.append(nzcVar);
        sbK.append("}");
        return sbK.toString();
    }
}
