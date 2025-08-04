package defpackage;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class ao2 extends l5e implements k26 {
    public final /* synthetic */ int X;
    public /* synthetic */ Throwable Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ao2(int i, Continuation continuation, int i2) {
        super(i, continuation);
        this.X = i2;
    }

    @Override // defpackage.k26
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Throwable th = (Throwable) obj2;
        Continuation continuation = (Continuation) obj3;
        switch (this.X) {
            case 0:
                ao2 ao2Var = new ao2(3, continuation, 0);
                ao2Var.Y = th;
                jue jueVar = jue.a;
                ao2Var.o(jueVar);
                return jueVar;
            case 1:
                ao2 ao2Var2 = new ao2(3, continuation, 1);
                ao2Var2.Y = th;
                jue jueVar2 = jue.a;
                ao2Var2.o(jueVar2);
                return jueVar2;
            case 2:
                ao2 ao2Var3 = new ao2(3, continuation, 2);
                ao2Var3.Y = th;
                jue jueVar3 = jue.a;
                ao2Var3.o(jueVar3);
                return jueVar3;
            default:
                ao2 ao2Var4 = new ao2(3, continuation, 3);
                ao2Var4.Y = th;
                jue jueVar4 = jue.a;
                ao2Var4.o(jueVar4);
                return jueVar4;
        }
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        jue jueVar = jue.a;
        switch (this.X) {
            case 0:
                wx3.H(obj);
                udd.s("fo2", "catch error in chatUpdateFlow", this.Y);
                break;
            case 1:
                wx3.H(obj);
                udd.s("ChatVM/MissedContactsController", "fail", this.Y);
                break;
            case 2:
                wx3.H(obj);
                udd.s("MiniChatsUpdated", "fail", this.Y);
                break;
            default:
                wx3.H(obj);
                Throwable th = this.Y;
                if (!(th instanceof CancellationException)) {
                    ((r4a) o2a.a.g()).c(th, false);
                    break;
                }
                break;
        }
        return jueVar;
    }
}
