package defpackage;

import me.leolin.shortcutbadger.impl.NewHtcHomeBadger;
import ru.ok.android.externcalls.sdk.api.ApiProtocol;

/* loaded from: classes2.dex */
public final class b99 extends ol implements qce {
    public final String X;
    public final int Y;
    public final long Z;
    public final long o;
    public final String w0;

    public b99(String str, long j, long j2, long j3) {
        super(j);
        this.o = j2;
        this.X = str;
        this.Y = 100;
        this.Z = j3;
        this.w0 = b99.class.getName();
    }

    @Override // defpackage.qce
    public final void c(lbe lbeVar) {
        c99 c99Var = (c99) lbeVar;
        l().c(new li2(this.a, this.X, c99Var.c, c99Var.o, c99Var.X));
    }

    @Override // defpackage.qce
    public final void d(uae uaeVar) {
        l().c(new jh0(this.a, uaeVar));
    }

    @Override // defpackage.ol
    public final ibe i() {
        i22 i22VarB = m().B(this.o);
        if (i22VarB != null) {
            o62 o62Var = i22VarB.b;
            if (o62Var.a != 0 || m().P(i22VarB)) {
                pn2 pn2Var = new pn2((dfa) null, 25);
                pn2Var.n(o62Var.a, ApiProtocol.PARAM_CHAT_ID);
                pn2Var.s("query", this.X);
                pn2Var.g(this.Y, NewHtcHomeBadger.COUNT);
                long j = this.Z;
                if (j != 0) {
                    pn2Var.n(j, "marker");
                }
                return pn2Var;
            }
        }
        udd.s(this.w0, "createRequest: No chat or serverId == 0. return null", null);
        return null;
    }
}
