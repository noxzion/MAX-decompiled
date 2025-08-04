package defpackage;

import ru.ok.android.externcalls.sdk.api.ApiProtocol;
import ru.ok.tamtam.nano.Tasks;

/* loaded from: classes2.dex */
public final class u62 extends ol implements qce, tna {
    public final long X;
    public final long Y;
    public final boolean Z;
    public final long o;

    public u62(long j, long j2, long j3, long j4, boolean z) {
        super(j);
        this.o = j2;
        this.X = j3;
        this.Y = j4;
        this.Z = z;
    }

    @Override // defpackage.qce
    public final void c(lbe lbeVar) {
        t52 t52VarM = m();
        m62 m62Var = m62.o;
        long j = this.o;
        t52VarM.i(j, m62Var);
        pl plVar = this.c;
        if (plVar == null) {
            plVar = null;
        }
        ((jz2) plVar.K.getValue()).a(j, this.Y);
        l().c(new w8c(j));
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
        t52 t52VarM = m();
        long j = this.o;
        i22 i22VarB = t52VarM.B(j);
        if (i22VarB == null || i22VarB.b.c != m62.o) {
            return 1;
        }
        pl plVar = this.c;
        if (plVar == null) {
            plVar = null;
        }
        ((jz2) plVar.K.getValue()).a(j, this.Y);
        return 3;
    }

    @Override // defpackage.tna
    public final void f() {
        t().d(this.a);
    }

    @Override // defpackage.tna
    public final byte[] g() {
        Tasks.ChatDelete chatDelete = new Tasks.ChatDelete();
        chatDelete.requestId = this.a;
        chatDelete.chatId = this.o;
        chatDelete.chatServerId = this.X;
        chatDelete.lastEventTime = this.Y;
        chatDelete.forAll = this.Z;
        return gr8.toByteArray(chatDelete);
    }

    @Override // defpackage.tna
    public final long getId() {
        return this.a;
    }

    @Override // defpackage.tna
    public final una getType() {
        return una.w0;
    }

    @Override // defpackage.tna
    public final int h() {
        return 1000000;
    }

    @Override // defpackage.ol
    public final ibe i() {
        dt dtVar = new dt((dfa) null, 18);
        dtVar.n(this.X, ApiProtocol.PARAM_CHAT_ID);
        dtVar.n(this.Y, "lastEventTime");
        dtVar.d("forAll", this.Z);
        return dtVar;
    }
}
