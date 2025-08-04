package defpackage;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;
import ru.ok.onechat.reactions.ReactionsViewModel;

/* loaded from: classes2.dex */
public final class f0c extends l5e implements i26 {
    public int X;
    public final /* synthetic */ ReactionsViewModel Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0c(ReactionsViewModel reactionsViewModel, Continuation continuation) {
        super(2, continuation);
        this.Y = reactionsViewModel;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((f0c) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new f0c(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        try {
            if (i == 0) {
                wx3.H(obj);
                fo2 fo2Var = (fo2) this.Y.t.getValue();
                this.X = 1;
                fo2Var.getClass();
                Object objU = xs7.U(fo2Var.l, new co2(fo2Var, null), this);
                if (objU != pu3Var) {
                    objU = jueVar;
                }
                if (objU == pu3Var) {
                    return pu3Var;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                wx3.H(obj);
            }
        } catch (Throwable th) {
            if (!(th instanceof CancellationException)) {
                udd.s("ru.ok.onechat.reactions.ReactionsViewModel", "runChatSubscribeNotifObserving: fail to run()", th);
            }
        }
        return jueVar;
    }
}
