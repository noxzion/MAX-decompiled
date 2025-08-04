package defpackage;

/* loaded from: classes2.dex */
public final class ul9 extends lbe {
    public long X;
    public long c;
    public long o;

    public ul9(ws8 ws8Var) {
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
        StringBuilder sbK = hr1.k(j, "Response{chatId=", ", userId=");
        sbK.append(j2);
        sbK.append(", time=");
        sbK.append(j3);
        sbK.append("}");
        return sbK.toString();
    }
}
