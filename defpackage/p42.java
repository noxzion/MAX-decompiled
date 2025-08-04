package defpackage;

import java.util.Collections;
import ru.ok.android.externcalls.sdk.api.ApiProtocol;
import ru.ok.tamtam.nano.Tasks;

/* loaded from: classes2.dex */
public final class p42 extends ol implements qce, tna {
    public final long X;
    public final long Y;
    public final boolean Z;
    public final long o;

    public p42(long j, long j2, long j3, long j4, boolean z) {
        super(j);
        this.o = j2;
        this.X = j3;
        this.Y = j4;
        this.Z = z;
    }

    @Override // defpackage.qce
    public final void c(lbe lbeVar) {
        pl plVar = this.c;
        if (plVar == null) {
            plVar = null;
        }
        ((jz2) plVar.K.getValue()).a(this.o, this.Y);
    }

    @Override // defpackage.qce
    public final void d(uae uaeVar) {
        if (uaeVar instanceof lae) {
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
        t().d(this.a);
        p().y(this.o, this.Y, ls8.ACTIVE);
        t52 t52VarM = m();
        long j = this.o;
        t52VarM.v(j);
        l().c(new mw2(Collections.singletonList(Long.valueOf(j)), true, false, null, null, 124));
    }

    @Override // defpackage.tna
    public final byte[] g() {
        Tasks.ChatClear chatClear = new Tasks.ChatClear();
        chatClear.requestId = this.a;
        chatClear.chatId = this.o;
        chatClear.chatServerId = this.X;
        chatClear.lastEventTime = this.Y;
        chatClear.forAll = this.Z;
        return gr8.toByteArray(chatClear);
    }

    @Override // defpackage.tna
    public final long getId() {
        return this.a;
    }

    @Override // defpackage.tna
    public final una getType() {
        return una.z0;
    }

    @Override // defpackage.tna
    public final int h() {
        return 1000000;
    }

    @Override // defpackage.ol
    public final ibe i() {
        dt dtVar = new dt((dfa) null, 14);
        dtVar.n(this.X, ApiProtocol.PARAM_CHAT_ID);
        dtVar.n(this.Y, "lastEventTime");
        dtVar.d("forAll", this.Z);
        return dtVar;
    }
}
