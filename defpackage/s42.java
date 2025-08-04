package defpackage;

import ru.ok.android.externcalls.sdk.api.ApiProtocol;
import ru.ok.tamtam.nano.Tasks;

/* loaded from: classes2.dex */
public final class s42 extends ol implements qce, tna {
    public final j63 X;
    public final String Y;
    public final long o;

    public s42(long j, long j2, j63 j63Var) {
        super(j);
        this.o = j2;
        this.X = j63Var;
        this.Y = s42.class.getName();
    }

    @Override // defpackage.qce
    public final void c(lbe lbeVar) {
        l().c(new t42(this.a, this.o));
    }

    @Override // defpackage.qce
    public final void d(uae uaeVar) {
        if (iu7.F(uaeVar.b)) {
            return;
        }
        f();
        l().c(new jh0(uaeVar));
    }

    @Override // defpackage.tna
    public final int e() {
        m62 m62Var;
        i22 i22VarB = m().B(this.o);
        return (i22VarB == null || (m62Var = i22VarB.b.c) == m62.o || m62Var == m62.X) ? 3 : 1;
    }

    @Override // defpackage.tna
    public final void f() {
        t().d(this.a);
    }

    @Override // defpackage.tna
    public final byte[] g() {
        Tasks.ChatComplain chatComplain = new Tasks.ChatComplain();
        chatComplain.requestId = this.a;
        chatComplain.chatId = this.o;
        j63 j63Var = this.X;
        chatComplain.complaint = j63Var == null ? "" : j63Var.a;
        return gr8.toByteArray(chatComplain);
    }

    @Override // defpackage.tna
    public final long getId() {
        return this.a;
    }

    @Override // defpackage.tna
    public final una getType() {
        return una.O0;
    }

    @Override // defpackage.tna
    public final int h() {
        return 1000000;
    }

    @Override // defpackage.ol
    public final ibe i() {
        i22 i22VarB = m().B(this.o);
        if (i22VarB == null) {
            udd.q(this.Y, "chat is null");
            return null;
        }
        long j = i22VarB.b.a;
        dt dtVar = new dt((dfa) null, 16);
        dtVar.n(j, ApiProtocol.PARAM_CHAT_ID);
        j63 j63Var = this.X;
        if (j63Var != null) {
            dtVar.s("complaint", j63Var.a);
        }
        return dtVar;
    }
}
