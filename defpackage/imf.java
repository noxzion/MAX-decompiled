package defpackage;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class imf extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ kmf Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public imf(kmf kmfVar, Continuation continuation) {
        super(2, continuation);
        this.Y = kmfVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((imf) n((akf) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        imf imfVar = new imf(this.Y, continuation);
        imfVar.X = obj;
        return imfVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        akf akfVar = (akf) this.X;
        kmf kmfVar = this.Y;
        e57 e57Var = (e57) kmfVar.T0.get(new Long(akfVar.a()));
        jue jueVar = jue.a;
        if (e57Var == null) {
            return jueVar;
        }
        boolean z = akfVar instanceof yjf;
        ConcurrentHashMap concurrentHashMap = kmfVar.T0;
        if (z) {
            e57Var.a(yif.SUCCESS);
            concurrentHashMap.remove(new Long(((yjf) akfVar).a));
        } else if (akfVar instanceof xjf) {
            e57Var.a(yif.CANCELLED);
            concurrentHashMap.remove(new Long(((xjf) akfVar).a));
        } else {
            if (!(akfVar instanceof zjf)) {
                throw new NoWhenBranchMatchedException();
            }
            e57Var.b(new cjf());
            concurrentHashMap.remove(new Long(((zjf) akfVar).a));
        }
        return jueVar;
    }
}
