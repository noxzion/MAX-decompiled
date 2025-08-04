package defpackage;

import java.util.Collections;
import ru.ok.android.externcalls.sdk.api.ApiProtocol;
import ru.ok.tamtam.nano.Tasks;

/* loaded from: classes2.dex */
public final class r42 extends ol implements qce, tna {
    public final long X;
    public final long o;

    public r42(long j, long j2, long j3) {
        super(j);
        this.o = j2;
        this.X = j3;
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
        i22 i22VarB = m().B(this.o);
        if (i22VarB == null) {
            return 1;
        }
        m62 m62Var = i22VarB.b.c;
        return (m62Var == m62.o || m62Var == m62.X) ? 3 : 1;
    }

    @Override // defpackage.tna
    public final void f() {
        m62 m62Var;
        t().d(this.a);
        t52 t52VarM = m();
        long j = this.o;
        i22 i22VarB = t52VarM.B(j);
        if (i22VarB != null && ((m62Var = i22VarB.b.c) == m62.o || m62Var == m62.X)) {
            m().i(j, m62.a);
        }
        l().c(new mw2(Collections.singletonList(Long.valueOf(j)), true, false, null, null, 124));
    }

    @Override // defpackage.tna
    public final byte[] g() {
        Tasks.ChatClose chatClose = new Tasks.ChatClose();
        chatClose.requestId = this.a;
        chatClose.chatId = this.o;
        chatClose.chatServerId = this.X;
        return gr8.toByteArray(chatClose);
    }

    @Override // defpackage.tna
    public final long getId() {
        return this.a;
    }

    @Override // defpackage.tna
    public final una getType() {
        return una.F0;
    }

    @Override // defpackage.tna
    public final int h() {
        return 1000000;
    }

    @Override // defpackage.ol
    public final ibe i() {
        dt dtVar = new dt((dfa) null, 15);
        dtVar.n(this.X, ApiProtocol.PARAM_CHAT_ID);
        return dtVar;
    }
}
