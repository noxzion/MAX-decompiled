package defpackage;

/* loaded from: classes2.dex */
public final class tm9 extends lbe {
    public e00 X;
    public long c;
    public long o;

    @Override // defpackage.lbe
    public final void b(ws8 ws8Var, String str) {
        str.getClass();
        switch (str) {
            case "chatId":
                this.c = ws8Var.w0();
                break;
            case "userId":
                this.o = ws8Var.w0();
                break;
            case "type":
                String strM = jjd.M(ws8Var);
                if (strM != null) {
                    this.X = e00.a(strM);
                    break;
                }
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
        e00 e00Var = this.X;
        StringBuilder sbK = hr1.k(j, "{chatId=", ", userId=");
        sbK.append(j2);
        sbK.append(", type=");
        sbK.append(e00Var);
        sbK.append("}");
        return sbK.toString();
    }
}
