package defpackage;

/* loaded from: classes2.dex */
public final class il9 extends lbe {
    public long X;
    public String Y;
    public long c;
    public long o;

    @Override // defpackage.lbe
    public final void b(ws8 ws8Var, String str) {
        str.getClass();
        switch (str) {
            case "fileId":
                this.X = jjd.J(ws8Var, 0L);
                break;
            case "audioId":
                this.c = jjd.J(ws8Var, 0L);
                break;
            case "error":
                this.Y = jjd.M(ws8Var);
                break;
            case "videoId":
                this.o = jjd.J(ws8Var, 0L);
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
        String str = this.Y;
        StringBuilder sbK = hr1.k(j, "{audioId=", ", videoId=");
        sbK.append(j2);
        hr1.s(sbK, ", fileId=", j3, ", error='");
        return wn6.l(sbK, str, "'}");
    }
}
