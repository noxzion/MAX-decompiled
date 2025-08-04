package defpackage;

import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class xwc extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ywc Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xwc(ywc ywcVar, Continuation continuation) {
        super(2, continuation);
        this.Y = ywcVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        xwc xwcVar = (xwc) n((List) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        xwcVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        xwc xwcVar = new xwc(this.Y, continuation);
        xwcVar.X = obj;
        return xwcVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        List<vwc> list = (List) this.X;
        ywc ywcVar = this.Y;
        ywcVar.a.clear();
        for (vwc vwcVar : list) {
            ywcVar.a.put(new Long(vwcVar.a), vwcVar);
        }
        return jue.a;
    }
}
