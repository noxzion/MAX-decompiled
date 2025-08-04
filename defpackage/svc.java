package defpackage;

import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class svc extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ fwc Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public svc(Continuation continuation, fwc fwcVar) {
        super(2, continuation);
        this.Y = fwcVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        svc svcVar = (svc) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        svcVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        svc svcVar = new svc(continuation, this.Y);
        svcVar.X = obj;
        return svcVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        this.Y.E((List) this.X);
        return jue.a;
    }
}
