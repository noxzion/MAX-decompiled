package defpackage;

import java.util.Collections;
import ru.ok.android.externcalls.sdk.api.ApiProtocol;
import ru.ok.tamtam.nano.Tasks;

/* loaded from: classes2.dex */
public final class c92 extends ol implements qce, tna {
    public final long X;
    public final String Y;
    public final long o;

    public c92(long j, long j2, long j3) {
        super(j);
        this.o = j2;
        this.X = j3;
        this.Y = c92.class.getName();
    }

    @Override // defpackage.qce
    public final void c(lbe lbeVar) {
        l().c(new mw2(Collections.singletonList(Long.valueOf(this.o)), true, false, null, null, 124));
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
        long j = this.a;
        udd.t(this.Y, "onMaxFailCount: remove task, requestId = %d", Long.valueOf(j));
        t().d(j);
    }

    @Override // defpackage.tna
    public final byte[] g() {
        Tasks.ChatHide chatHide = new Tasks.ChatHide();
        chatHide.requestId = this.a;
        chatHide.chatId = this.o;
        chatHide.chatServerId = this.X;
        return gr8.toByteArray(chatHide);
    }

    @Override // defpackage.tna
    public final long getId() {
        return this.a;
    }

    @Override // defpackage.tna
    public final una getType() {
        return una.a1;
    }

    @Override // defpackage.tna
    public final int h() {
        return 1000000;
    }

    @Override // defpackage.ol
    public final ibe i() {
        dt dtVar = new dt((dfa) null, 19);
        dtVar.n(this.X, ApiProtocol.PARAM_CHAT_ID);
        return dtVar;
    }
}
