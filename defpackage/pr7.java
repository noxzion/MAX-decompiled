package defpackage;

import kotlin.coroutines.Continuation;
import one.me.android.MainActivity;

/* loaded from: classes.dex */
public final class pr7 extends l5e implements i26 {
    public final /* synthetic */ MainActivity X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pr7(MainActivity mainActivity, Continuation continuation) {
        super(2, continuation);
        this.X = mainActivity;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        pr7 pr7Var = (pr7) n((to7) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        pr7Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new pr7(this.X, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x00ca  */
    @Override // defpackage.bh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object o(java.lang.Object r20) {
        /*
            Method dump skipped, instructions count: 473
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pr7.o(java.lang.Object):java.lang.Object");
    }
}
