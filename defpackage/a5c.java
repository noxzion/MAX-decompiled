package defpackage;

import kotlin.coroutines.Continuation;
import one.me.calls.ui.bottomsheet.exit.RecordExitBottomSheet;

/* loaded from: classes.dex */
public final class a5c extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ RecordExitBottomSheet Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a5c(Continuation continuation, RecordExitBottomSheet recordExitBottomSheet) {
        super(2, continuation);
        this.Y = recordExitBottomSheet;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        a5c a5cVar = (a5c) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        a5cVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        a5c a5cVar = new a5c(continuation, this.Y);
        a5cVar.X = obj;
        return a5cVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        CharSequence charSequence = (CharSequence) this.X;
        k77[] k77VarArr = RecordExitBottomSheet.K0;
        this.Y.C0().setDescription(charSequence);
        return jue.a;
    }
}
