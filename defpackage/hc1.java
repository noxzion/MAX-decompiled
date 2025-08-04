package defpackage;

import java.util.Iterator;
import kotlin.coroutines.Continuation;
import one.me.calls.ui.bottomsheet.more.CallMoreBottomSheet;

/* loaded from: classes.dex */
public final class hc1 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ CallMoreBottomSheet Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hc1(Continuation continuation, CallMoreBottomSheet callMoreBottomSheet) {
        super(2, continuation);
        this.Y = callMoreBottomSheet;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        hc1 hc1Var = (hc1) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        hc1Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        hc1 hc1Var = new hc1(continuation, this.Y);
        hc1Var.X = obj;
        return hc1Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        CharSequence charSequence = (CharSequence) this.X;
        k77[] k77VarArr = CallMoreBottomSheet.B0;
        w4c w4cVar = (w4c) this.Y.z0.getValue();
        w4cVar.b = charSequence;
        Iterator it = w4cVar.a.iterator();
        while (it.hasNext()) {
            ((n7d) ((ec1) ((v4c) it.next())).a).setDescription(charSequence);
        }
        return jue.a;
    }
}
