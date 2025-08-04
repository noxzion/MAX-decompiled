package defpackage;

import kotlin.coroutines.Continuation;
import ru.ok.onechat.reactions.ReactionsViewModel;

/* loaded from: classes2.dex */
public final class e0c extends l5e implements i26 {
    public int X;
    public final /* synthetic */ ReactionsViewModel Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0c(ReactionsViewModel reactionsViewModel, Continuation continuation) {
        super(2, continuation);
        this.Y = reactionsViewModel;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((e0c) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new e0c(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        jue jueVar = jue.a;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            fo2 fo2Var = (fo2) this.Y.t.getValue();
            this.X = 1;
            fo2Var.j = true;
            try {
                g37 g37Var = fo2Var.f;
                if (g37Var != null) {
                    g37Var.cancel(null);
                }
            } catch (Throwable th) {
                udd.s("fo2", "cancel fail!", th);
            }
            fo2Var.e(this);
            if (jueVar == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return jueVar;
    }
}
