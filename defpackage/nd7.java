package defpackage;

import ru.ok.android.externcalls.sdk.api.ApiProtocol;

/* loaded from: classes2.dex */
public final class nd7 extends ol implements qce {
    public final String X;
    public final boolean Y;
    public final String Z;
    public final /* synthetic */ int o = 1;

    public nd7(long j, String str) {
        super(j);
        this.X = str;
        this.Y = false;
        this.Z = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00b7  */
    @Override // defpackage.qce
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(defpackage.lbe r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 534
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nd7.c(lbe):void");
    }

    @Override // defpackage.qce
    public final void d(uae uaeVar) {
        switch (this.o) {
            case 0:
                l().c(new jh0(this.a, uaeVar));
                break;
            default:
                l().c(new jh0(this.a, uaeVar));
                break;
        }
    }

    @Override // defpackage.ol
    public final ibe i() {
        switch (this.o) {
            case 0:
                return new od7(this.X, this.Y);
            default:
                dt dtVar = new dt((dfa) null, 10);
                dtVar.d("withJoinLink", true);
                dtVar.s(ApiProtocol.PARAM_CONVERSATION_ID, this.X);
                dtVar.s("type", this.Y ? "VIDEO" : "AUDIO");
                String str = this.Z;
                if (!r1g.p(str)) {
                    dtVar.s("sdpOffer", str);
                }
                return dtVar;
        }
    }

    public nd7(long j, String str, boolean z) {
        super(j);
        this.X = str;
        this.Y = z;
        this.Z = nd7.class.getName();
    }
}
