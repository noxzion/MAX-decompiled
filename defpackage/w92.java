package defpackage;

import ru.ok.android.externcalls.sdk.api.ApiProtocol;
import ru.ok.tamtam.nano.Tasks;

/* loaded from: classes2.dex */
public final class w92 extends ol implements qce, tna {
    public final long X;
    public final long o;

    public w92(long j, long j2, long j3) {
        super(j);
        this.o = j2;
        this.X = j3;
    }

    @Override // defpackage.qce
    public final void c(lbe lbeVar) {
        l().c(new x92(this.a, this.o));
    }

    @Override // defpackage.qce
    public final void d(uae uaeVar) {
        if (iu7.F(uaeVar.b)) {
            return;
        }
        f();
    }

    @Override // defpackage.tna
    public final int e() {
        return m().B(this.o) != null ? 1 : 3;
    }

    @Override // defpackage.tna
    public final void f() {
        t().d(this.a);
    }

    @Override // defpackage.tna
    public final byte[] g() {
        Tasks.ChannelLeave channelLeave = new Tasks.ChannelLeave();
        channelLeave.requestId = this.a;
        channelLeave.chatId = this.o;
        channelLeave.chatServerId = this.X;
        return gr8.toByteArray(channelLeave);
    }

    @Override // defpackage.tna
    public final long getId() {
        return this.a;
    }

    @Override // defpackage.tna
    public final una getType() {
        return una.E0;
    }

    @Override // defpackage.tna
    public final int h() {
        return 1000000;
    }

    @Override // defpackage.ol
    public final ibe i() {
        dt dtVar = new dt((dfa) null, 23);
        dtVar.n(this.X, ApiProtocol.PARAM_CHAT_ID);
        return dtVar;
    }
}
