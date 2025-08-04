package defpackage;

import kotlin.coroutines.Continuation;
import ru.ok.onechat.reactions.ReactionsViewModel;

/* loaded from: classes2.dex */
public final class c0c extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ ReactionsViewModel Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0c(ReactionsViewModel reactionsViewModel, Continuation continuation) {
        super(2, continuation);
        this.Z = reactionsViewModel;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((c0c) n((d0c) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        c0c c0cVar = new c0c(this.Z, continuation);
        c0cVar.Y = obj;
        return c0cVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            d0c d0cVar = (d0c) this.Y;
            this.X = 1;
            if (ReactionsViewModel.e(this.Z, d0cVar, this) == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return jue.a;
    }
}
