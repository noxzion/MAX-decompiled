package defpackage;

import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class o49 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ q49 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o49(q49 q49Var, Continuation continuation) {
        super(2, continuation);
        this.Y = q49Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) throws InterruptedException {
        o49 o49Var = (o49) n((List) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        o49Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        o49 o49Var = new o49(this.Y, continuation);
        o49Var.X = obj;
        return o49Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) throws InterruptedException {
        wx3.H(obj);
        List list = (List) this.X;
        s5a s5aVar = this.Y.a;
        fn6 fn6Var = udd.e;
        if (fn6Var != null) {
            s5aVar.getClass();
            if (fn6Var.c()) {
                fn6Var.d(tn7.X, "OneMeInitialDataStorage", wn6.h(list.size(), "updateMiniChats by count: "), null);
            }
        }
        ((AtomicReference) ((h49) s5aVar.b.getValue()).c).set(list);
        ((h49) s5aVar.b.getValue()).G();
        return jue.a;
    }
}
