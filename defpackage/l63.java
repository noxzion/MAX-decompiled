package defpackage;

import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import one.me.complaintbottomsheet.ComplaintBottomSheet;

/* loaded from: classes.dex */
public final class l63 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ComplaintBottomSheet Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l63(Continuation continuation, ComplaintBottomSheet complaintBottomSheet) {
        super(2, continuation);
        this.Y = complaintBottomSheet;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        l63 l63Var = (l63) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        l63Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        l63 l63Var = new l63(continuation, this.Y);
        l63Var.X = obj;
        return l63Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        if (!hhd.f((s63) this.X, s63.a)) {
            throw new NoWhenBranchMatchedException();
        }
        ((hba) this.Y.o.getValue()).j();
        return jue.a;
    }
}
