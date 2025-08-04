package defpackage;

import kotlin.coroutines.Continuation;
import one.me.android.deeplink.LinkInterceptorWidget;

/* loaded from: classes.dex */
public final class if7 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ LinkInterceptorWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public if7(LinkInterceptorWidget linkInterceptorWidget, Continuation continuation) {
        super(2, continuation);
        this.Y = linkInterceptorWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        if7 if7Var = (if7) n((ne7) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        if7Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        if7 if7Var = new if7(this.Y, continuation);
        if7Var.X = obj;
        return if7Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x0318  */
    @Override // defpackage.bh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object o(java.lang.Object r26) {
        /*
            Method dump skipped, instructions count: 1197
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.if7.o(java.lang.Object):java.lang.Object");
    }
}
