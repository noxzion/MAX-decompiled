package defpackage;

import java.util.concurrent.Callable;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class zu3 extends l5e implements i26 {
    public final /* synthetic */ Callable X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zu3(Callable callable, Continuation continuation) {
        super(2, continuation);
        this.X = callable;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((zu3) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new zu3(this.X, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        return this.X.call();
    }
}
