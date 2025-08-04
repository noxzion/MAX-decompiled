package defpackage;

import kotlin.coroutines.Continuation;
import one.me.android.MainActivity;

/* loaded from: classes.dex */
public final class rr7 extends l5e implements i26 {
    public final /* synthetic */ MainActivity X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rr7(MainActivity mainActivity, Continuation continuation) {
        super(2, continuation);
        this.X = mainActivity;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        rr7 rr7Var = (rr7) n(Integer.valueOf(((Number) obj).intValue()), (Continuation) obj2);
        jue jueVar = jue.a;
        rr7Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new rr7(this.X, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        MainActivity mainActivity = this.X;
        mainActivity.b1.b(mainActivity);
        return jue.a;
    }
}
