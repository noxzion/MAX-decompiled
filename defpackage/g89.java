package defpackage;

import java.util.Collections;
import java.util.Iterator;
import ru.ok.android.externcalls.sdk.api.ApiProtocol;
import ru.ok.tamtam.nano.Tasks;

/* loaded from: classes2.dex */
public final class g89 extends ol implements qce, tna, qyb {
    public static final /* synthetic */ int w0 = 0;
    public final long X;
    public final long Y;
    public final long Z;
    public final long o;

    public g89(long j, long j2, long j3, long j4, long j5) {
        super(j);
        this.o = j2;
        this.X = j3;
        this.Y = j4;
        this.Z = j5;
    }

    @Override // defpackage.qce
    public final void c(lbe lbeVar) {
        vr8 vr8Var = ((h89) lbeVar).c;
        udd.q("g89", "reactions, cancelTask onSuccess, reactionInfoTotalCount = " + (vr8Var != null ? Integer.valueOf(vr8Var.b) : null) + "}");
        pl plVar = this.c;
        ((bs8) (plVar != null ? plVar : null).H.getValue()).f(this.o, Collections.singletonMap(Long.valueOf(this.Z), vr8Var));
    }

    @Override // defpackage.qce
    public final void d(uae uaeVar) {
        udd.u("g89", uaeVar.X, "reactions, cancelTask onFail %s", uaeVar);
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
        Iterator it = t().h(this.a, una.e1).iterator();
        while (it.hasNext()) {
            g89 g89Var = (g89) ((zde) it.next()).f;
            if (g89Var.o == j2 && g89Var.X == j) {
                udd.q("g89", "onPreExecute: later cancel_reaction task found, REMOVE");
                return 3;
            }
        }
        if (vo8VarQ != null) {
            if (vo8VarQ.z0 != ls8.DELETED && i22VarB != null && (i22VarB.A() || i22VarB.O())) {
                if (this.Z == 0) {
                    udd.q("g89", "onPreExecute: message serverId == 0, REMOVE");
                    return 3;
                }
                if (i22VarB.b.a != 0 || m().P(i22VarB)) {
                    return 1;
                }
                udd.q("g89", "onPreExecute: chat serverId == 0, SKIP");
                return 2;
            }
        }
        udd.q("g89", "onPreExecute: message or chat not found, REMOVE");
        return 3;
    }

    @Override // defpackage.tna
    public final void f() {
        t().d(this.a);
    }

    @Override // defpackage.tna
    public final byte[] g() {
        Tasks.MsgCancelReaction msgCancelReaction = new Tasks.MsgCancelReaction();
        msgCancelReaction.requestId = this.a;
        msgCancelReaction.chatId = this.o;
        msgCancelReaction.chatServerId = this.Y;
        msgCancelReaction.messageId = this.X;
        msgCancelReaction.messageServerId = this.Z;
        return gr8.toByteArray(msgCancelReaction);
    }

    @Override // defpackage.tna
    public final long getId() {
        return this.a;
    }

    @Override // defpackage.tna
    public final una getType() {
        return una.e1;
    }

    @Override // defpackage.tna
    public final int h() {
        return 1000000;
    }

    @Override // defpackage.ol
    public final ibe i() {
        pn2 pn2Var = new pn2((dfa) null, 17);
        long j = this.Z;
        if (j == 0) {
            throw new IllegalArgumentException("param messageId can't be 0".toString());
        }
        pn2Var.n(this.Y, ApiProtocol.PARAM_CHAT_ID);
        pn2Var.n(j, "messageId");
        return pn2Var;
    }
}
