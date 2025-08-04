package defpackage;

import java.util.List;
import kotlin.coroutines.Continuation;
import ru.ok.onechat.reactions.ReactionsViewModel;

/* loaded from: classes2.dex */
public final class b0c extends l5e implements i26 {
    public final /* synthetic */ ReactionsViewModel X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0c(ReactionsViewModel reactionsViewModel, Continuation continuation) {
        super(2, continuation);
        this.X = reactionsViewModel;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        b0c b0cVar = (b0c) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        b0cVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new b0c(this.X, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        ReactionsViewModel reactionsViewModel = this.X;
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, "ru.ok.onechat.reactions.ReactionsViewModel", wn6.i("defaultReactions = [", o23.c0(o23.n0((List) reactionsViewModel.q.getValue(), 8), null, null, null, null, 63), "]"), null);
        }
        i22 i22VarI = this.X.i();
        if (i22VarI != null) {
            ReactionsViewModel reactionsViewModel2 = this.X;
            long j = i22VarI.b.l0;
            tkc tkcVar = reactionsViewModel2.g;
            if (tkcVar != null) {
                tkcVar.b(Long.valueOf(j), "lastReactedMessageId");
            }
        }
        return jue.a;
    }
}
