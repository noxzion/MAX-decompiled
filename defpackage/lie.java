package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class lie extends l5e implements i26 {
    public final /* synthetic */ mie X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lie(mie mieVar, Continuation continuation) {
        super(2, continuation);
        this.X = mieVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        lie lieVar = (lie) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        lieVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new lie(this.X, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b3  */
    @Override // defpackage.bh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object o(java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 223
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lie.o(java.lang.Object):java.lang.Object");
    }
}
