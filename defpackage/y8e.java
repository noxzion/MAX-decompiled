package defpackage;

import kotlin.coroutines.Continuation;
import one.me.sdk.vendor.SystemServicesManager$PushTokenGeneratedListener;

/* loaded from: classes2.dex */
public final class y8e extends l5e implements i26 {
    public int X;
    public final /* synthetic */ b9e Y;
    public final /* synthetic */ SystemServicesManager$PushTokenGeneratedListener Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y8e(b9e b9eVar, SystemServicesManager$PushTokenGeneratedListener systemServicesManager$PushTokenGeneratedListener, Continuation continuation) {
        super(2, continuation);
        this.Y = b9eVar;
        this.Z = systemServicesManager$PushTokenGeneratedListener;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((y8e) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new y8e(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            this.X = 1;
            if (this.Y.e(this.Z, this) == pu3Var) {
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
