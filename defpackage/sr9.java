package defpackage;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class sr9 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ ur9 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sr9(ur9 ur9Var, Continuation continuation) {
        super(2, continuation);
        this.Y = ur9Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((sr9) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new sr9(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        try {
            if (i == 0) {
                wx3.H(obj);
                ur9 ur9Var = this.Y;
                this.X = 1;
                ur9Var.getClass();
                if (r1g.h(ur9Var.a, new g74(10, ur9Var), this) == pu3Var) {
                    return pu3Var;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                wx3.H(obj);
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Throwable th) {
            udd.s("NotificationsTrackerMessagesDao", "onLogout: failed", th);
        }
        return jue.a;
    }
}
