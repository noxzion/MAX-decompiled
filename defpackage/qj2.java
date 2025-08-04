package defpackage;

import java.util.Collections;
import java.util.Iterator;
import ru.ok.android.externcalls.sdk.api.ApiProtocol;
import ru.ok.tamtam.nano.Tasks;

/* loaded from: classes2.dex */
public final class qj2 extends ol implements qce, tna {
    public final boolean X;
    public final long o;

    public qj2(long j, long j2, boolean z) {
        super(j);
        this.o = j2;
        this.X = z;
    }

    @Override // defpackage.qce
    public final void c(lbe lbeVar) {
        rj2 rj2Var = (rj2) lbeVar;
        if (rj2Var.c != null) {
            m().W(this.o, z52.o);
            m().c0(Collections.singletonList(rj2Var.c));
        }
    }

    @Override // defpackage.qce
    public final void d(uae uaeVar) {
        if (!iu7.F(uaeVar.b)) {
            f();
        }
        l().c(new jh0(this.a, uaeVar));
    }

    @Override // defpackage.tna
    public final int e() {
        jee jeeVarT = t();
        una unaVar = una.K0;
        long j = this.a;
        Iterator it = jeeVarT.h(j, unaVar).iterator();
        while (it.hasNext()) {
            qj2 qj2Var = (qj2) ((zde) it.next()).f;
            if (qj2Var.o == this.o && qj2Var.a > j) {
                return 3;
            }
        }
        return 1;
    }

    @Override // defpackage.tna
    public final void f() {
        m().W(this.o, z52.o);
        t().d(this.a);
    }

    @Override // defpackage.tna
    public final byte[] g() {
        Tasks.ChatPinSetVisibility chatPinSetVisibility = new Tasks.ChatPinSetVisibility();
        chatPinSetVisibility.requestId = this.a;
        chatPinSetVisibility.chatServerId = this.o;
        chatPinSetVisibility.show = this.X;
        return gr8.toByteArray(chatPinSetVisibility);
    }

    @Override // defpackage.tna
    public final long getId() {
        return this.a;
    }

    @Override // defpackage.tna
    public final una getType() {
        return una.K0;
    }

    @Override // defpackage.ol
    public final ibe i() {
        dt dtVar = new dt((dfa) null, 28);
        dtVar.n(this.o, ApiProtocol.PARAM_CHAT_ID);
        dtVar.d("show", this.X);
        return dtVar;
    }
}
