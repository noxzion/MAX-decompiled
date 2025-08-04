package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.coroutines.Continuation;
import one.me.sdk.messagewrite.MessageWriteWidget;

/* loaded from: classes2.dex */
public final class nv8 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ MessageWriteWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nv8(Continuation continuation, MessageWriteWidget messageWriteWidget) {
        super(2, continuation);
        this.Y = messageWriteWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        nv8 nv8Var = (nv8) n((r2e) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        nv8Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        nv8 nv8Var = new nv8(continuation, this.Y);
        nv8Var.X = obj;
        return nv8Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        r2e r2eVar = (r2e) this.X;
        MessageWriteWidget messageWriteWidget = this.Y;
        nq3 nq3Var = messageWriteWidget.F0;
        if (nq3Var != null) {
            nq3Var.dismiss();
        }
        if (r2eVar != null) {
            x2e x2eVar = r2eVar.b;
            if (!x2eVar.Y.isEmpty()) {
                List list = x2eVar.Y;
                ArrayList arrayList = new ArrayList(q23.H(list, 10));
                int i = 0;
                for (Object obj2 : list) {
                    int i2 = i + 1;
                    if (i < 0) {
                        p23.G();
                        throw null;
                    }
                    arrayList.add(new pq3(i, new lge((String) obj2), (Integer) null, (Integer) null, 28));
                    i = i2;
                }
                nq3 nq3VarBuild = pfa.a(1).j(r2eVar.a).e(arrayList).b().build();
                nq3VarBuild.q(messageWriteWidget);
                messageWriteWidget.F0 = nq3VarBuild;
            }
        }
        return jue.a;
    }
}
