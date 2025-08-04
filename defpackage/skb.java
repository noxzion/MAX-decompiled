package defpackage;

import java.util.concurrent.ExecutorService;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class skb extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ vkb Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public skb(Continuation continuation, vkb vkbVar) {
        super(2, continuation);
        this.Y = vkbVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        skb skbVar = (skb) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        skbVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        skb skbVar = new skb(continuation, this.Y);
        skbVar.X = obj;
        return skbVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        fkb fkbVar = (fkb) this.X;
        float f = vkb.L0;
        vkb vkbVar = this.Y;
        vkbVar.getClass();
        if (fkbVar instanceof ekb) {
            os1 cameraApi = vkbVar.getCameraApi();
            ExecutorService executorService = vkbVar.w0;
            if (executorService == null) {
                executorService = null;
            }
            cameraApi.d(executorService);
        } else if (fkbVar instanceof ckb) {
            vkbVar.getCameraApi().a(((ckb) fkbVar).a);
        } else {
            if (!(fkbVar instanceof dkb)) {
                throw new NoWhenBranchMatchedException();
            }
            vkbVar.getCameraApi().g();
        }
        return jue.a;
    }
}
