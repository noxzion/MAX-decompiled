package defpackage;

import ru.ok.android.externcalls.sdk.api.ApiProtocol;
import ru.ok.tamtam.nano.Tasks;

/* loaded from: classes2.dex */
public final class bm4 extends ol implements tna, qce {
    public final j4a X;
    public final String Y;
    public final long o;

    public bm4(long j, long j2, j4a j4aVar) {
        super(j);
        this.o = j2;
        this.X = j4aVar;
        this.Y = bm4.class.getName();
    }

    @Override // defpackage.qce
    public final void c(lbe lbeVar) {
        cm4 cm4Var = (cm4) lbeVar;
        String str = this.Y;
        udd.q(str, "onSuccess: " + cm4Var);
        t52 t52VarM = m();
        long j = this.o;
        i22 i22VarB = t52VarM.B(j);
        if (i22VarB == null) {
            udd.q(str, "onSuccess: No chat. return");
            return;
        }
        o62 o62Var = i22VarB.b;
        j4a j4aVar = o62Var.f0;
        long j2 = o62Var.g0;
        if (j4aVar == null && j2 > cm4Var.c) {
            udd.T(str, "onSuccess: draft was discarded", new Object[0]);
            return;
        }
        if (j2 > cm4Var.c) {
            udd.T(str, "local draft time more than response, ignore!", new Object[0]);
            return;
        }
        j4a j4aVar2 = this.X;
        if (j4aVar2 == null) {
            udd.T(str, "could not deserialize draft", new Object[0]);
            m().p(j);
            return;
        }
        t52 t52VarM2 = m();
        pl plVar = this.c;
        if (plVar == null) {
            plVar = null;
        }
        t52VarM2.k(this.o, cm4Var.c, ((dm4) plVar.R.getValue()).a(j4aVar2, Long.valueOf(cm4Var.c)));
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
        String str = this.Y;
        if (i22VarB == null) {
            udd.q(str, "onPreExecute: No chat. remove task");
            return 3;
        }
        j4a j4aVar = this.X;
        if (j4aVar == null) {
            udd.q(str, "onPreExecute: could not deserialize draft, remove task");
            return 3;
        }
        if (w10.a(j4aVar.a())) {
            return 1;
        }
        udd.q(str, "onPreExecute: Attaches not ready. skip task");
        return 2;
    }

    @Override // defpackage.tna
    public final void f() {
        udd.s(this.Y, "onMaxFailCount", null);
        t().d(this.a);
    }

    @Override // defpackage.tna
    public final byte[] g() {
        Tasks.DraftSave draftSave = new Tasks.DraftSave();
        draftSave.requestId = this.a;
        draftSave.chatId = this.o;
        draftSave.draft = am4.b(this.X);
        return gr8.toByteArray(draftSave);
    }

    @Override // defpackage.tna
    public final long getId() {
        return this.a;
    }

    @Override // defpackage.tna
    public final una getType() {
        return una.b1;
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
        String str = this.Y;
        if (i22VarB == null) {
            udd.q(str, "createRequest: No chat. return null");
            return null;
        }
        j4a j4aVar = this.X;
        if (j4aVar == null) {
            udd.T(str, "could not deserialize draft", new Object[0]);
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
        pl plVar = this.c;
        if (plVar == null) {
            plVar = null;
        }
        nzc nzcVarF = ((dm4) plVar.R.getValue()).f(j4aVar);
        long j = jLongValue == 0 ? i22VarB.b.a : 0L;
        pn2 pn2Var = new pn2(dfaVar, 12);
        if (jLongValue != 0) {
            pn2Var.n(jLongValue, "userId");
        }
        if (j != 0) {
            pn2Var.n(j, ApiProtocol.PARAM_CHAT_ID);
        }
        pn2Var.p("draft", nzcVarF.a());
        return pn2Var;
    }
}
