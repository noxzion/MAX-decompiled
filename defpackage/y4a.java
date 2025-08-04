package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class y4a extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ c5a Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y4a(c5a c5aVar, Continuation continuation) {
        super(2, continuation);
        this.Y = c5aVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        y4a y4aVar = (y4a) n((List) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        y4aVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        y4a y4aVar = new y4a(this.Y, continuation);
        y4aVar.X = obj;
        return y4aVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        List list = (List) this.X;
        c5a c5aVar = this.Y;
        HashSet hashSetQ0 = o23.q0(list);
        qod qodVar = c5aVar.h;
        if (qodVar != null) {
            qodVar.cancel((CancellationException) null);
        }
        c5aVar.h = null;
        ju3 ju3VarLimitedParallelism = ((n3a) c5aVar.b).a().limitedParallelism(1, "folders-counters");
        ArrayList arrayList = new ArrayList(q23.H(hashSetQ0, 10));
        Iterator it = hashSetQ0.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            arrayList.add(hhd.f(str, "all.chat.folder") ? new tj5(3, new z4a(str, dv3.b)) : new we7(new lp5(str, c5aVar.c, c5aVar.a, c5aVar.d, ju3VarLimitedParallelism).e, str, 1));
        }
        c5aVar.h = ez3.N(new ck5(new kf4((pj5[]) o23.s0(arrayList).toArray(new pj5[0]), 2), new tg9(2, c5aVar.e, mc9.class, "emit", "emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, 2), 5), c5aVar.g);
        return jue.a;
    }
}
