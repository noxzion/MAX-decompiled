package defpackage;

/* loaded from: classes2.dex */
public final class jl9 extends lbe {
    public long X;
    public long Y;
    public ci9 Z;
    public String c;
    public String o;
    public String w0;
    public int x0;

    public jl9(ws8 ws8Var) {
        super(ws8Var);
    }

    @Override // defpackage.lbe
    public final void b(ws8 ws8Var, String str) {
        int i;
        i = 3;
        str.getClass();
        switch (str) {
            case "conversationId":
                this.c = jjd.M(ws8Var);
                break;
            case "chatId":
                this.Y = jjd.J(ws8Var, 0L);
                break;
            case "callerId":
                this.X = jjd.J(ws8Var, 0L);
                break;
            case "vcp":
                this.o = jjd.M(ws8Var);
                break;
            case "type":
                String strM = jjd.M(ws8Var);
                strM.getClass();
                if (strM.equals("AUDIO")) {
                    i = 2;
                } else if (!strM.equals("VIDEO")) {
                    i = 1;
                }
                this.x0 = i;
                break;
            case "turnServer":
                this.Z = ci9.h(ws8Var);
                break;
            case "sdpOffer":
                this.w0 = jjd.M(ws8Var);
                break;
            default:
                ws8Var.z();
                break;
        }
    }

    @Override // defpackage.eae
    public final String toString() {
        String str = this.c;
        String str2 = this.o;
        long j = this.X;
        long j2 = this.Y;
        ci9 ci9Var = this.Z;
        String str3 = this.w0;
        int i = this.x0;
        StringBuilder sbJ = c3d.j("{conversationId='", str, "'convParams='", str2, "', callerId=");
        sbJ.append(j);
        hr1.s(sbJ, ", chatId=", j2, ", turnServer=");
        sbJ.append(ci9Var);
        sbJ.append(", sdpOffer='");
        sbJ.append(str3);
        sbJ.append("', callType=");
        sbJ.append(rf0.p(i));
        sbJ.append("}");
        return sbJ.toString();
    }
}
