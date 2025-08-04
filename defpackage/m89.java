package defpackage;

import java.util.Collections;
import ru.ok.android.externcalls.sdk.api.ApiProtocol;
import ru.ok.tamtam.nano.Tasks;

/* loaded from: classes2.dex */
public final class m89 extends ol implements qce, tna {
    public final long X;
    public final long Y;
    public final md4 Z;
    public final long o;
    public long w0;

    public m89(long j, long j2, long j3, long j4, md4 md4Var) {
        super(j);
        this.o = j2;
        this.X = j3;
        this.Y = j4;
        this.Z = md4Var;
    }

    @Override // defpackage.qce
    public final void c(lbe lbeVar) throws Throwable {
        n89 n89Var = (n89) lbeVar;
        pl plVar = this.c;
        if (plVar == null) {
            plVar = null;
        }
        plVar.d().b(this.o, this.X, this.Y);
        pl plVar2 = this.c;
        (plVar2 != null ? plVar2 : null).c().c0(Collections.singletonList(n89Var.c));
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
        pl plVar = this.c;
        if (plVar == null) {
            plVar = null;
        }
        i22 i22VarB = plVar.c().B(this.o);
        if (i22VarB == null) {
            return 3;
        }
        this.w0 = i22VarB.b.a;
        return 1;
    }

    @Override // defpackage.tna
    public final void f() {
        pl plVar = this.c;
        if (plVar == null) {
            plVar = null;
        }
        plVar.e().d(this.a);
    }

    @Override // defpackage.tna
    public final byte[] g() {
        Tasks.MsgDeleteRange msgDeleteRange = new Tasks.MsgDeleteRange();
        msgDeleteRange.requestId = this.a;
        msgDeleteRange.chatId = this.o;
        msgDeleteRange.startTime = this.X;
        msgDeleteRange.endTime = this.Y;
        msgDeleteRange.itemTypeId = this.Z.a;
        return gr8.toByteArray(msgDeleteRange);
    }

    @Override // defpackage.tna
    public final long getId() {
        return this.a;
    }

    @Override // defpackage.tna
    public final una getType() {
        return una.N0;
    }

    @Override // defpackage.tna
    public final int h() {
        return 1000000;
    }

    @Override // defpackage.ol
    public final ibe i() {
        long j = this.w0;
        pn2 pn2Var = new pn2(dfa.d1, 19);
        pn2Var.n(j, ApiProtocol.PARAM_CHAT_ID);
        pn2Var.n(this.X, "startTime");
        pn2Var.n(this.Y, "endTime");
        pn2Var.s("itemType", this.Z.name());
        return pn2Var;
    }
}
