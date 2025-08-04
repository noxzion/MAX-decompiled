package defpackage;

/* loaded from: classes2.dex */
public final class nm9 extends lbe {
    public long X;
    public j22 c;
    public long o;

    public nm9(ws8 ws8Var) {
        super(ws8Var);
    }

    @Override // defpackage.lbe
    public final void b(ws8 ws8Var, String str) {
        str.getClass();
        switch (str) {
            case "startTime":
                this.o = jjd.J(ws8Var, 0L);
                break;
            case "endTime":
                this.X = jjd.J(ws8Var, 0L);
                break;
            case "chat":
                this.c = j22.a(ws8Var);
                break;
            default:
                ws8Var.z();
                break;
        }
    }

    @Override // defpackage.eae
    public final String toString() {
        long j = this.o;
        long j2 = this.X;
        j22 j22Var = this.c;
        StringBuilder sbK = hr1.k(j, "{startTime=", ", endTime=");
        sbK.append(j2);
        sbK.append(", chat=");
        sbK.append(j22Var);
        sbK.append("}");
        return sbK.toString();
    }
}
