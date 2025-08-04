package defpackage;

import kotlin.coroutines.Continuation;
import ru.ok.tamtam.workmanager.SdkCoroutineWorker;

/* loaded from: classes2.dex */
public final class rqc extends l5e implements i26 {
    public int X;
    public final /* synthetic */ SdkCoroutineWorker Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rqc(SdkCoroutineWorker sdkCoroutineWorker, Continuation continuation) {
        super(2, continuation);
        this.Y = sdkCoroutineWorker;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((rqc) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new rqc(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        SdkCoroutineWorker sdkCoroutineWorker = this.Y;
        try {
            if (i == 0) {
                wx3.H(obj);
                this.X = 1;
                obj = sdkCoroutineWorker.doWork(this);
                if (obj == pu3Var) {
                    return pu3Var;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                wx3.H(obj);
            }
            sdkCoroutineWorker.future.j((gh7) obj);
        } catch (Throwable th) {
            sdkCoroutineWorker.future.k(th);
        }
        return jue.a;
    }
}
