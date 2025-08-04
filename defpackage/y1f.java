package defpackage;

/* loaded from: classes2.dex */
public final class y1f {
    public final /* synthetic */ int a = 0;
    public String b;
    public long c;
    public long d;
    public ci9 e;
    public String f;
    public int g;

    public /* synthetic */ y1f() {
    }

    public static y1f a(ws8 ws8Var) {
        int iK = jjd.K(ws8Var);
        if (iK == 0) {
            return null;
        }
        y1f y1fVar = new y1f();
        for (int i = 0; i < iK; i++) {
            String strZ0 = ws8Var.z0();
            strZ0.getClass();
            switch (strZ0) {
                case "conversationId":
                    y1fVar.b = ws8Var.z0();
                    break;
                case "chatId":
                    y1fVar.d = ws8Var.w0();
                    break;
                case "callerId":
                    y1fVar.c = ws8Var.w0();
                    break;
                case "type":
                    String strZ02 = ws8Var.z0();
                    strZ02.getClass();
                    y1fVar.g = !strZ02.equals("AUDIO") ? !strZ02.equals("VIDEO") ? 1 : 3 : 2;
                    break;
                case "turnServer":
                    y1fVar.e = ci9.h(ws8Var);
                    break;
                case "sdpOffer":
                    y1fVar.f = jjd.M(ws8Var);
                    break;
                default:
                    ws8Var.z();
                    break;
            }
        }
        return new y1f(y1fVar);
    }

    public String toString() {
        switch (this.a) {
            case 1:
                return "{conversationId='" + this.b + "', callerId=" + this.c + ", chatId=" + this.d + ", turnServer=" + this.e + ", sdpOffer='" + this.f + "', type=" + rf0.p(this.g) + "}";
            default:
                return super.toString();
        }
    }

    public y1f(y1f y1fVar) {
        this.b = y1fVar.b;
        this.c = y1fVar.c;
        this.d = y1fVar.d;
        this.e = y1fVar.e;
        this.f = y1fVar.f;
        this.g = y1fVar.g;
    }
}
