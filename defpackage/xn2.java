package defpackage;

import ru.ok.android.externcalls.sdk.api.ApiProtocol;
import ru.ok.tamtam.nano.Tasks;

/* loaded from: classes2.dex */
public final class xn2 extends ol implements qce, tna {
    public final boolean X;
    public final long o;

    public xn2(long j, long j2, boolean z) {
        super(j);
        this.o = j2;
        this.X = z;
    }

    @Override // defpackage.qce
    public final void c(lbe lbeVar) {
    }

    @Override // defpackage.qce
    public final void d(uae uaeVar) {
        l().c(new jh0(this.a, uaeVar));
        if (iu7.F(uaeVar.b)) {
            return;
        }
        f();
    }

    @Override // defpackage.tna
    public final int e() {
        return 1;
    }

    @Override // defpackage.tna
    public final void f() {
        t().d(this.a);
    }

    @Override // defpackage.tna
    public final byte[] g() {
        Tasks.ChatSubscribe chatSubscribe = new Tasks.ChatSubscribe();
        chatSubscribe.requestId = this.a;
        chatSubscribe.chatServerId = this.o;
        chatSubscribe.subscribe = this.X;
        return gr8.toByteArray(chatSubscribe);
    }

    @Override // defpackage.tna
    public final long getId() {
        return this.a;
    }

    @Override // defpackage.tna
    public final una getType() {
        return una.J0;
    }

    @Override // defpackage.tna
    public final int h() {
        return 1000000;
    }

    @Override // defpackage.ol
    public final ibe i() {
        pn2 pn2Var = new pn2((dfa) null, 1);
        pn2Var.n(this.o, ApiProtocol.PARAM_CHAT_ID);
        pn2Var.d("subscribe", this.X);
        return pn2Var;
    }
}
