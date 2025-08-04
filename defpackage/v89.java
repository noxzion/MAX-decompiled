package defpackage;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import ru.ok.android.externcalls.sdk.api.ApiProtocol;

/* loaded from: classes2.dex */
public final class v89 extends ol implements qce {
    public final long X;
    public final List Y;
    public final String Z;
    public final long o;

    public v89(long j, long j2, long j3, List list) {
        super(j);
        this.o = j2;
        this.X = j3;
        this.Y = list;
        this.Z = v89.class.getName();
    }

    @Override // defpackage.qce
    public final void c(lbe lbeVar) {
        Map map = ((w89) lbeVar).c;
        udd.q(this.Z, wn6.h(map.keySet().size(), "reactions: onSuccess: reactionsCount = "));
        List list = this.Y;
        int iS = ju7.S(q23.H(list, 10));
        if (iS < 16) {
            iS = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iS);
        for (Object obj : list) {
            linkedHashMap.put(obj, (vr8) map.get(Long.valueOf(((Number) obj).longValue())));
        }
        pl plVar = this.c;
        if (plVar == null) {
            plVar = null;
        }
        ((bs8) plVar.H.getValue()).f(this.o, linkedHashMap);
    }

    @Override // defpackage.qce
    public final void d(uae uaeVar) {
        udd.u(this.Z, uaeVar.X, "reactions, onFail %s", uaeVar);
        l().c(new jh0(this.a, uaeVar));
    }

    @Override // defpackage.ol
    public final ibe i() {
        List list = this.Y;
        if (!(!list.isEmpty())) {
            throw new IllegalArgumentException("messageIds is empty, MsgGetReactions requires at least one messageId".toString());
        }
        pn2 pn2Var = new pn2(dfa.e1, 23);
        if (!(!list.isEmpty())) {
            throw new IllegalArgumentException("mesageIds can't be empty".toString());
        }
        pn2Var.n(this.X, ApiProtocol.PARAM_CHAT_ID);
        pn2Var.h("messageIds", list);
        return pn2Var;
    }
}
