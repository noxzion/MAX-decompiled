package defpackage;

import ru.ok.android.externcalls.sdk.api.ApiProtocol;
import ru.ok.tamtam.nano.Tasks;

/* loaded from: classes2.dex */
public final class qa2 extends ol implements qce, tna {
    public final long X;
    public final long Y;
    public final boolean Z;
    public final long o;
    public final boolean w0;
    public final boolean x0;
    public final String y0;

    public qa2(long j, long j2, long j3, long j4, boolean z, boolean z2, boolean z3) {
        super(j);
        this.o = j2;
        this.X = j3;
        this.Y = j4;
        this.Z = z;
        this.w0 = z2;
        this.x0 = z3;
        this.y0 = qa2.class.getName();
    }

    @Override // defpackage.qce
    public final void c(lbe lbeVar) {
        xm8 xm8Var;
        ra2 ra2Var = (ra2) lbeVar;
        i22 i22VarY = m().y(this.o);
        if (ra2Var.c < this.X && !this.Z) {
            udd.q(this.y0, "onSuccess, received read mark less than our read mark");
        } else if (i22VarY != null) {
            m().p0(i22VarY.a, ((j2b) r()).a.s(), ra2Var.c, ra2Var.o, true);
        }
        if (i22VarY == null || ra2Var.o <= 0 || (xm8Var = i22VarY.c) == null) {
            return;
        }
        vo8 vo8Var = xm8Var.a;
        if (vo8Var.o == ra2Var.c) {
            pl plVar = this.c;
            if (plVar == null) {
                plVar = null;
            }
            j92 j92Var = (j92) plVar.J.getValue();
            o62 o62Var = i22VarY.b;
            j92.a(j92Var, i22VarY.a, o62Var.a, vo8Var.o, 0L, md4.REGULAR);
            ((gy9) j()).j(o62Var.a);
        }
    }

    @Override // defpackage.qce
    public final void d(uae uaeVar) {
        l().c(new jh0(this.a, uaeVar));
        if (iu7.F(uaeVar.b)) {
            return;
        }
        f();
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x00aa, code lost:
    
        if (r10 < (r0.o(ru.ok.tamtam.android.prefs.PmsKey.f106setunreadtimeout, 31536000) * 1000)) goto L40;
     */
    @Override // defpackage.tna
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int e() {
        /*
            Method dump skipped, instructions count: 263
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qa2.e():int");
    }

    @Override // defpackage.tna
    public final void f() {
        t().d(this.a);
    }

    @Override // defpackage.tna
    public final byte[] g() {
        Tasks.ChatMark chatMark = new Tasks.ChatMark();
        chatMark.requestId = this.a;
        chatMark.chatId = 0L;
        chatMark.chatServerId = this.o;
        chatMark.mark = this.X;
        chatMark.messageId = this.Y;
        chatMark.setAsUnread = this.Z;
        chatMark.awaitChatInCache = this.w0;
        chatMark.isReadReaction = this.x0;
        return gr8.toByteArray(chatMark);
    }

    @Override // defpackage.tna
    public final long getId() {
        return this.a;
    }

    @Override // defpackage.tna
    public final una getType() {
        return una.B0;
    }

    @Override // defpackage.tna
    public final int h() {
        return 1000000;
    }

    @Override // defpackage.ol
    public final ibe i() {
        dt dtVar = new dt((dfa) null, 24);
        dtVar.n(this.o, ApiProtocol.PARAM_CHAT_ID);
        dtVar.n(this.X, "mark");
        long j = this.Y;
        if (j != -1) {
            dtVar.n(j, "messageId");
        }
        dtVar.s("type", this.Z ? "SET_AS_UNREAD" : this.x0 ? "READ_REACTION" : "READ_MESSAGE");
        return dtVar;
    }
}
