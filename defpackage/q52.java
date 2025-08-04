package defpackage;

import org.webrtc.RTCStats;

/* loaded from: classes2.dex */
public final /* synthetic */ class q52 implements of3, kh7, n0c, v1b, j26 {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;

    public /* synthetic */ q52() {
        this.a = 5;
        this.b = "payloadType";
    }

    @Override // defpackage.n0c
    public Object T0(Object obj, k77 k77Var) {
        RTCStats rTCStats = (RTCStats) obj;
        switch (this.a) {
            case 5:
                Object obj2 = rTCStats.getMembers().get(this.b);
                if (obj2 != null) {
                    return bxb.c(obj2);
                }
                return null;
            default:
                Object obj3 = rTCStats.getMembers().get(this.b);
                if (obj3 != null) {
                    return obj3.toString();
                }
                return null;
        }
    }

    @Override // defpackage.of3
    public void accept(Object obj) {
        l00 l00Var;
        String str = this.b;
        switch (this.a) {
            case 0:
                ((y52) obj).h = str;
                return;
            case 1:
            default:
                m00 m00Var = (m00) obj;
                l00 l00Var2 = m00Var.e;
                if (l00Var2 == null) {
                    l00Var2 = l00.j;
                }
                if (l00Var2 != null) {
                    k00 k00VarA = l00Var2.a();
                    k00VarA.b = str;
                    l00Var = new l00(k00VarA);
                } else {
                    l00Var = null;
                }
                m00Var.e = l00Var;
                return;
            case 2:
                p10 p10Var = (p10) obj;
                for (int i = 0; i < p10Var.b(); i++) {
                    if (ete.w(str, p10Var.d(i).q)) {
                        if (i < 0 || i >= p10Var.b()) {
                            throw new IllegalArgumentException("index < 0 or index >= attaches.size()");
                        }
                        p10Var.a.remove(i);
                    }
                }
                return;
            case 3:
                udd.r("to8", "Can't update attach async localId = " + str);
                return;
        }
    }

    @Override // defpackage.j26
    /* renamed from: apply */
    public Object mo45apply(Object obj) {
        yxe yxeVar = (yxe) obj;
        yxeVar.getClass();
        return new y63(2, new uh(yxeVar, 27, this.b));
    }

    @Override // defpackage.kh7
    public void invoke(Object obj) {
        ((n35) obj).getClass();
        udd.q("n35", "videoDebugListener.onVideoDecoderInitialized decoder = " + this.b);
    }

    @Override // defpackage.v1b
    public boolean test(Object obj) {
        switch (this.a) {
            case 7:
                return ((ep0) obj).c.contains(this.b);
            case 8:
                return ((ep0) obj).c.equals(this.b);
            default:
                String str = ((qxe) obj).a;
                return str != null && str.equals(this.b);
        }
    }

    public /* synthetic */ q52(fd fdVar, String str, long j, long j2) {
        this.a = 1;
        this.b = str;
    }

    public /* synthetic */ q52(String str, int i) {
        this.a = i;
        this.b = str;
    }
}
