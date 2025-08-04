package defpackage;

/* loaded from: classes2.dex */
public final class zl9 extends lbe {
    public long X;
    public int Y;
    public long c;
    public long o;

    @Override // defpackage.lbe
    public final void b(ws8 ws8Var, String str) {
        str.getClass();
        switch (str) {
            case "chatId":
                this.c = ws8Var.w0();
                break;
            case "unread":
                this.Y = ws8Var.v0();
                break;
            case "userId":
                this.o = ws8Var.w0();
                break;
            case "mark":
                this.X = ws8Var.w0();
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
        int i = this.Y;
        StringBuilder sbK = hr1.k(j, "{chatId=", ", userId=");
        sbK.append(j2);
        hr1.s(sbK, ", mark=", j3, ", unread=");
        return wn6.j(sbK, i, "}");
    }
}
