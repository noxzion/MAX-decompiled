package defpackage;

import java.util.List;
import ru.ok.android.externcalls.sdk.api.ApiProtocol;
import ru.ok.tamtam.nano.Tasks;

/* loaded from: classes2.dex */
public final class j89 extends ol implements qce, tna {
    public static final /* synthetic */ int A0 = 0;
    public final long X;
    public final List Y;
    public final List Z;
    public final long o;
    public final j63 w0;
    public final boolean x0;
    public final md4 y0;
    public final boolean z0;

    public j89(long j, long j2, long j3, List list, List list2, j63 j63Var, boolean z, md4 md4Var, boolean z2) {
        super(j);
        this.o = j2;
        this.X = j3;
        this.Y = list;
        this.Z = list2;
        this.w0 = j63Var;
        this.x0 = z;
        this.y0 = md4Var;
        this.z0 = z2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:137:0x04be  */
    @Override // defpackage.qce
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(defpackage.lbe r104) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1248
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j89.c(lbe):void");
    }

    @Override // defpackage.qce
    public final void d(uae uaeVar) {
        if (iu7.F(uaeVar.b)) {
            return;
        }
        f();
        pl plVar = this.c;
        if (plVar == null) {
            plVar = null;
        }
        plVar.b().c(new jh0(this.a, uaeVar));
    }

    @Override // defpackage.tna
    public final int e() {
        pl plVar = this.c;
        if (plVar == null) {
            plVar = null;
        }
        return plVar.c().B(this.o) != null ? 1 : 3;
    }

    @Override // defpackage.tna
    public final void f() {
        udd.q("j89", "onMaxFailCount");
        pl plVar = this.c;
        if (plVar == null) {
            plVar = null;
        }
        plVar.e().d(this.a);
        u(this.Y);
    }

    @Override // defpackage.tna
    public final byte[] g() {
        Tasks.MsgDelete msgDelete = new Tasks.MsgDelete();
        msgDelete.requestId = this.a;
        msgDelete.chatId = this.o;
        msgDelete.chatServerId = this.X;
        msgDelete.messagesId = ek8.n(this.Y);
        msgDelete.messagesServerId = ek8.n(this.Z);
        msgDelete.forMe = this.x0;
        msgDelete.itemTypeId = this.y0.a;
        msgDelete.notDeleteMessageFromDb = this.z0;
        j63 j63Var = this.w0;
        if (j63Var != null) {
            msgDelete.complaint = j63Var.a;
        }
        return gr8.toByteArray(msgDelete);
    }

    @Override // defpackage.tna
    public final long getId() {
        return this.a;
    }

    @Override // defpackage.tna
    public final una getType() {
        return una.c;
    }

    @Override // defpackage.tna
    public final int h() {
        return 1000000;
    }

    @Override // defpackage.ol
    public final ibe i() {
        pl plVar = this.c;
        pn2 pn2Var = null;
        if (plVar == null) {
            plVar = null;
        }
        i22 i22VarB = plVar.c().B(this.o);
        if (i22VarB != null) {
            boolean z = !i22VarB.G() && this.x0;
            pn2Var = new pn2(dfa.b1, 18);
            pn2Var.n(this.X, ApiProtocol.PARAM_CHAT_ID);
            pn2Var.h("messageIds", o23.s0(this.Z));
            j63 j63Var = this.w0;
            if (j63Var != null) {
                pn2Var.s("complaint", j63Var.a);
            }
            pn2Var.d("forMe", z);
            pn2Var.s("itemType", this.y0.name());
        }
        return pn2Var;
    }

    public final void u(List list) {
        udd.q("j89", "returnToActiveMessages, messageIds = " + list.size());
        pl plVar = this.c;
        if (plVar == null) {
            plVar = null;
        }
        ((hz3) plVar.d().a).c.d().o(this.o, list, ls8.ACTIVE);
    }
}
