package defpackage;

import java.util.Arrays;
import ru.ok.android.externcalls.sdk.api.ApiProtocol;
import ru.ok.tamtam.nano.Tasks;

/* loaded from: classes2.dex */
public final class xl4 extends ol implements tna, qce {
    public final long X;
    public final String Y;
    public final long o;

    public xl4(long j, long j2, long j3) {
        super(j);
        this.o = j2;
        this.X = j3;
        this.Y = xl4.class.getName();
    }

    @Override // defpackage.qce
    public final void c(lbe lbeVar) {
        String str = this.Y;
        udd.q(str, "onSuccess: " + lbeVar);
        i22 i22VarB = m().B(this.o);
        if (i22VarB == null) {
            udd.H(str, "no chat, ignore!", null);
            return;
        }
        o62 o62Var = i22VarB.b;
        if (o62Var.f0 == null) {
            udd.H(str, "draft already is null, ignore!", null);
            m().k(this.o, this.X, null);
            return;
        }
        long j = o62Var.g0;
        if (j == 0) {
            udd.H(str, "local draft not yet sync, ignore!", null);
            return;
        }
        long j2 = this.X;
        if (j < j2) {
            m().k(this.o, this.X, null);
            udd.R(str, null, "chat has server draft older than current DRAFT_DISCARD server time, diff = %d, clear it", Arrays.copyOf(new Object[]{Long.valueOf(j2 - j)}, 1));
        }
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
        return 1;
    }

    @Override // defpackage.tna
    public final void f() {
        udd.s(this.Y, "onMaxFailCount", null);
        t().d(this.a);
    }

    @Override // defpackage.tna
    public final byte[] g() {
        Tasks.DraftDiscard draftDiscard = new Tasks.DraftDiscard();
        draftDiscard.requestId = this.a;
        draftDiscard.chatId = this.o;
        draftDiscard.serverTime = this.X;
        return gr8.toByteArray(draftDiscard);
    }

    @Override // defpackage.tna
    public final long getId() {
        return this.a;
    }

    @Override // defpackage.tna
    public final una getType() {
        return una.c1;
    }

    @Override // defpackage.tna
    public final int h() {
        return 1000000;
    }

    @Override // defpackage.ol
    public final ibe i() {
        long jLongValue;
        i22 i22VarB = m().B(this.o);
        dfa dfaVar = null;
        if (i22VarB == null) {
            udd.q(this.Y, "createRequest: No chat. return null");
            return null;
        }
        if (i22VarB.J()) {
            tf3 tf3VarK = i22VarB.k();
            Long lValueOf = tf3VarK != null ? Long.valueOf(tf3VarK.n()) : null;
            if (lValueOf == null) {
                throw new IllegalArgumentException("Required value was null.".toString());
            }
            jLongValue = lValueOf.longValue();
        } else {
            jLongValue = 0;
        }
        long j = jLongValue == 0 ? i22VarB.b.a : 0L;
        pn2 pn2Var = new pn2(dfaVar, 11);
        if (jLongValue != 0) {
            pn2Var.n(jLongValue, "userId");
        }
        if (j != 0) {
            pn2Var.n(j, ApiProtocol.PARAM_CHAT_ID);
        }
        long j2 = this.X;
        if (j2 != 0) {
            pn2Var.n(j2, "time");
        }
        return pn2Var;
    }
}
