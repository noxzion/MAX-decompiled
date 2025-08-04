package defpackage;

/* loaded from: classes2.dex */
public final class xl9 extends lbe {
    public em7 X;
    public long c;
    public String o;

    public xl9(ws8 ws8Var) {
        super(ws8Var);
    }

    @Override // defpackage.lbe
    public final void b(ws8 ws8Var, String str) {
        str.getClass();
        switch (str) {
            case "userId":
                this.c = jjd.J(ws8Var, 0L);
                break;
            case "deviceId":
                this.o = jjd.M(ws8Var);
                break;
            case "location":
                this.X = em7.a(ws8Var);
                break;
            default:
                ws8Var.z();
                break;
        }
    }

    @Override // defpackage.eae
    public final String toString() {
        long j = this.c;
        String str = this.o;
        em7 em7Var = this.X;
        StringBuilder sbJ = m4b.j("Response{userId=", j, ", deviceId='", str);
        sbJ.append("', location=");
        sbJ.append(em7Var);
        sbJ.append("}");
        return sbJ.toString();
    }
}
