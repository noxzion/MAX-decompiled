package defpackage;

import android.os.Bundle;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class cb6 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ eb6 Y;
    public final /* synthetic */ Bundle Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cb6(eb6 eb6Var, Bundle bundle, Continuation continuation) {
        super(2, continuation);
        this.Y = eb6Var;
        this.Z = bundle;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((cb6) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new cb6(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            String string = this.Z.getString("com.google.android.gms.auth.api.phone.EXTRA_SMS_MESSAGE");
            this.X = 1;
            if (eb6.a(this.Y, string, this) == pu3Var) {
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
