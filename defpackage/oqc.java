package defpackage;

import kotlin.coroutines.Continuation;
import ru.ok.tamtam.workmanager.SdkCoroutineWorker;

/* loaded from: classes2.dex */
public final class oqc extends l5e implements i26 {
    public s37 X;
    public int Y;
    public final /* synthetic */ s37 Z;
    public final /* synthetic */ SdkCoroutineWorker w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oqc(s37 s37Var, SdkCoroutineWorker sdkCoroutineWorker, Continuation continuation) {
        super(2, continuation);
        this.Z = s37Var;
        this.w0 = sdkCoroutineWorker;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((oqc) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new oqc(this.Z, this.w0, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        s37 s37Var;
        pu3 pu3Var = pu3.a;
        int i = this.Y;
        if (i == 0) {
            wx3.H(obj);
            s37 s37Var2 = this.Z;
            this.X = s37Var2;
            this.Y = 1;
            Object foregroundInfo = this.w0.getForegroundInfo(this);
            if (foregroundInfo == pu3Var) {
                return pu3Var;
            }
            obj = foregroundInfo;
            s37Var = s37Var2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s37Var = this.X;
            wx3.H(obj);
        }
        s37Var.a.j(obj);
        return jue.a;
    }
}
