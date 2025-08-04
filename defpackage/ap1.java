package defpackage;

import kotlin.coroutines.Continuation;
import ru.ok.android.externcalls.sdk.Conversation;
import ru.ok.android.externcalls.sdk.events.ConversationEventsListener;
import ru.ok.android.externcalls.sdk.factory.AnswerCallParams;

/* loaded from: classes.dex */
public final class ap1 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ df1 Y;
    public final /* synthetic */ ep1 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ap1(df1 df1Var, ep1 ep1Var, Continuation continuation) {
        super(2, continuation);
        this.Y = df1Var;
        this.Z = ep1Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((ap1) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        ap1 ap1Var = new ap1(this.Y, this.Z, continuation);
        ap1Var.X = obj;
        return ap1Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        boolean z;
        Long l;
        Conversation conversationA;
        wx3.H(obj);
        ou3 ou3Var = (ou3) this.X;
        df1 df1Var = this.Y;
        long j = df1Var.b;
        jue jueVar = jue.a;
        ep1 ep1Var = this.Z;
        if (j != 0 && !((kb5) ((jb5) ep1Var.u.getValue())).q()) {
            udd.q("CallEngineTag", "ignore group call push=" + df1Var);
            return jueVar;
        }
        udd.q("CallEngineTag", ou3Var + " showIncomingCall " + df1Var);
        di3 di3Var = (di3) ep1Var.A.getValue();
        long j2 = df1Var.a;
        if (di3Var.m(j2)) {
            xs7.E(ou3Var, ((n3a) ((pae) ep1Var.r.getValue())).a(), null, new zo1(ep1Var, j2, null), 2);
        }
        Conversation conversationA2 = ep1Var.n().a();
        boolean z2 = conversationA2 == null || !conversationA2.isDestroyed();
        Conversation conversationA3 = ep1Var.n().a();
        boolean zIsAnswered = conversationA3 != null ? conversationA3.isAnswered() : false;
        zw3 zw3VarJ = ep1Var.j();
        String str = zw3VarJ.c;
        ete eteVar = zw3VarJ.a;
        vk1 vk1Var = eteVar instanceof vk1 ? (vk1) eteVar : null;
        if (vk1Var != null) {
            z = zIsAnswered;
            l = new Long(vk1Var.c);
        } else {
            z = zIsAnswered;
            l = null;
        }
        String str2 = df1Var.c;
        String str3 = zw3VarJ.c;
        if (str3 != null && !h0e.c0(str3)) {
            if (hhd.f(str, str2) && z2) {
                udd.q("CallEngineTag", ou3Var + " ignore repetitive push " + str2 + " current id " + str);
                return jueVar;
            }
            if (z2 && l != null && j2 == l.longValue() && (conversationA = ep1Var.n().a()) != null && conversationA.isCaller()) {
                StringBuilder sb = new StringBuilder();
                sb.append(ou3Var);
                sb.append(" same incoming call userId=");
                sb.append(j2);
                sb.append(" answered=");
                boolean z3 = z;
                sb.append(z3);
                udd.q("CallEngineTag", sb.toString());
                if (!z3) {
                    ep1Var.e();
                }
                return jueVar;
            }
            if (!hhd.f(str, str2)) {
                udd.q("CallEngineTag", ou3Var + " ignore incoming conversation " + str2 + " we have an active one=" + str + " " + df1Var);
                kp1.a(ep1Var.c).hangup(fe6.b, str2);
                return jueVar;
            }
        }
        udd.q("CallEngineTag", ou3Var + " create conversation for answer " + df1Var);
        ep1Var.i(df1Var);
        l7c l7cVar = new l7c();
        if (str2 == null) {
            str2 = null;
        }
        if (str2 == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        long j3 = df1Var.a;
        boolean z4 = df1Var.f;
        String str4 = df1Var.g;
        final lk lkVar = new lk();
        lkVar.a = j3;
        lkVar.b = str2;
        lkVar.c = str4;
        final to1 to1Var = new to1(ou3Var, l7cVar, ep1Var, 1);
        final f fVar = new f(1, this.Z, ep1.class, "handleCallCreateError", "handleCallCreateError(Ljava/lang/Throwable;)V", 0, 4);
        final l21 l21Var = ep1Var.b;
        final long jC = l21Var.c();
        k21 k21Var = new k21(kp1.a(l21Var.a).answer(new u16() { // from class: j21
            @Override // defpackage.u16
            public final Object invoke(Object obj2) {
                lk lkVar2 = lkVar;
                AnswerCallParams.Builder opponentId = ((AnswerCallParams.Builder) obj2).setOpponentId(xja.c(lkVar2.a));
                String str5 = lkVar2.c;
                if (str5 != null) {
                    opponentId.setConversationParams(str5);
                }
                return opponentId.setConversationId(lkVar2.b).setMyId(xja.c(jC)).setEventListener((ConversationEventsListener) l21Var.b.getValue()).setOnPrepared(to1Var).setOnError(fVar).build();
            }
        }), new vk1(j3, z4), true, true);
        ep1Var.h(k21Var);
        l7cVar.a = k21Var;
        return jueVar;
    }
}
