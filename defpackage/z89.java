package defpackage;

import android.content.res.Resources;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import ru.ok.android.externcalls.sdk.api.ApiProtocol;
import ru.ok.tamtam.nano.Tasks;

/* loaded from: classes2.dex */
public final class z89 extends ol implements qce, tna, qyb {
    public final long X;
    public final long Y;
    public final long Z;
    public final long o;
    public final rr8 w0;
    public final String x0;

    public z89(long j, long j2, long j3, long j4, long j5, rr8 rr8Var) {
        super(j);
        this.o = j2;
        this.X = j3;
        this.Y = j4;
        this.Z = j5;
        this.w0 = rr8Var;
        this.x0 = z89.class.getName();
    }

    @Override // defpackage.qce
    public final void c(lbe lbeVar) {
        a99 a99Var = (a99) lbeVar;
        vr8 vr8Var = a99Var.c;
        String str = this.x0;
        if (vr8Var == null) {
            tt0 tt0VarL = l();
            String str2 = a99Var.o;
            if (str2 == null) {
                str2 = "server bug";
            }
            tt0VarL.c(new jh0(this.a, new uae(str2, "", null)));
            udd.T(str, "onSuccess: its server bug!, skip", new Object[0]);
            return;
        }
        udd.q(str, "reactions, reactTamTask onSuccess, reactionInfoTotalCount = " + vr8Var.b + "}");
        pl plVar = this.c;
        ((bs8) (plVar != null ? plVar : null).H.getValue()).f(this.o, Collections.singletonMap(Long.valueOf(this.Z), vr8Var));
    }

    @Override // defpackage.qce
    public final void d(uae uaeVar) {
        udd.u(this.x0, uaeVar.X, "reactions, reactTamTask onFail: %s", uaeVar);
        l().c(new jh0(this.a, uaeVar));
        qyb.a(this, uaeVar);
    }

    @Override // defpackage.tna
    public final int e() {
        to8 to8VarP = p();
        long j = this.X;
        vo8 vo8VarQ = to8VarP.q(j);
        t52 t52VarM = m();
        long j2 = this.o;
        i22 i22VarB = t52VarM.B(j2);
        Iterator it = t().h(this.a, una.d1).iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            String str = this.x0;
            if (!zHasNext) {
                if (vo8VarQ != null) {
                    if (vo8VarQ.z0 != ls8.DELETED && i22VarB != null && (i22VarB.A() || i22VarB.O())) {
                        if (this.Z == 0) {
                            udd.q(str, "onPreExecute: message serverId == 0, REMOVE");
                            return 3;
                        }
                        if (i22VarB.b.a != 0 || m().P(i22VarB)) {
                            udd.q(str, "onPreExecute, READY");
                            return 1;
                        }
                        udd.q(str, "onPreExecute: chat serverId == 0, SKIP");
                        return 2;
                    }
                }
                udd.q(str, "onPreExecute: message or chat not found, REMOVE");
                return 3;
            }
            z89 z89Var = (z89) ((zde) it.next()).f;
            if (z89Var.o == j2 && z89Var.X == j) {
                udd.q(str, "onPreExecute: later react task found, REMOVE");
                return 3;
            }
        }
    }

    @Override // defpackage.tna
    public final void f() throws Resources.NotFoundException {
        yr8 yr8Var;
        t().d(this.a);
        vo8 vo8VarQ = p().q(this.X);
        if (vo8VarQ == null || (yr8Var = vo8VarQ.W0) == null) {
            return;
        }
        pl plVar = this.c;
        if (plVar == null) {
            plVar = null;
        }
        ryb rybVarB = ((zr8) plVar.T.getValue()).b(this.w0.b);
        List list = yr8Var.a;
        if ((list instanceof Collection) && list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (hhd.f(((xr8) it.next()).a.b, rybVarB)) {
                udd.q(this.x0, "reactions, onMaxFailCount, remove reaction from message");
                return;
            }
        }
    }

    @Override // defpackage.tna
    public final byte[] g() {
        Tasks.MsgReact msgReact = new Tasks.MsgReact();
        msgReact.requestId = this.a;
        msgReact.chatId = this.o;
        msgReact.chatServerId = this.Y;
        msgReact.messageId = this.X;
        msgReact.messageServerId = this.Z;
        rr8 rr8Var = this.w0;
        msgReact.reaction = rr8Var.b;
        msgReact.reactionType = rr8Var.a.ordinal();
        return gr8.toByteArray(msgReact);
    }

    @Override // defpackage.tna
    public final long getId() {
        return this.a;
    }

    @Override // defpackage.tna
    public final una getType() {
        return una.d1;
    }

    @Override // defpackage.tna
    public final int h() {
        return 1000000;
    }

    @Override // defpackage.ol
    public final ibe i() {
        pn2 pn2Var = new pn2((dfa) null, 24);
        long j = this.Z;
        if (j == 0) {
            throw new IllegalArgumentException("param messageId can't be 0");
        }
        rr8 rr8Var = this.w0;
        String str = rr8Var.b;
        if (str.length() == 0) {
            throw new IllegalArgumentException("param reaction.id can't be empty");
        }
        pn2Var.n(this.Y, ApiProtocol.PARAM_CHAT_ID);
        pn2Var.n(j, "messageId");
        pn2Var.p("reaction", ju7.T(new wia("reactionType", rr8Var.a.name()), new wia("id", str)));
        return pn2Var;
    }
}
