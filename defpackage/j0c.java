package defpackage;

import kotlin.coroutines.Continuation;
import ru.ok.onechat.reactions.ReactionsViewModel;

/* loaded from: classes2.dex */
public final class j0c extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ k0c Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0c(k0c k0cVar, Continuation continuation) {
        super(2, continuation);
        this.Y = k0cVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        j0c j0cVar = (j0c) n((i22) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        j0cVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        j0c j0cVar = new j0c(this.Y, continuation);
        j0cVar.X = obj;
        return j0cVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        i22 i22Var = (i22) this.X;
        ReactionsViewModel reactionsViewModelQ = this.Y.q();
        long j = i22Var.b.l0;
        tkc tkcVar = reactionsViewModelQ.g;
        if (tkcVar != null) {
            tkcVar.b(Long.valueOf(j), "lastReactedMessageId");
        }
        return jue.a;
    }
}
