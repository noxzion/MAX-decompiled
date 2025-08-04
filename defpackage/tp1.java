package defpackage;

import java.util.UUID;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class tp1 extends l5e implements i26 {
    public final /* synthetic */ nxc X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tp1(nxc nxcVar, Continuation continuation) {
        super(2, continuation);
        this.X = nxcVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((tp1) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new tp1(this.X, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        String string = UUID.randomUUID().toString();
        gy9 gy9Var = (gy9) ((pk) ((t97) this.X.a).getValue());
        return new Long(gy9.v(gy9Var, new nd7(((j2b) gy9Var.z()).a.n(), string)));
    }
}
