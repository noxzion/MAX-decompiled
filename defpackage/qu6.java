package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class qu6 extends l5e implements i26 {
    public int X;
    public int Y;
    public /* synthetic */ Object Z;
    public final /* synthetic */ o46 w0;
    public final /* synthetic */ int x0;
    public final /* synthetic */ bv6 y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qu6(o46 o46Var, int i, bv6 bv6Var, Continuation continuation) {
        super(2, continuation);
        this.w0 = o46Var;
        this.x0 = i;
        this.y0 = bv6Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((qu6) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        qu6 qu6Var = new qu6(this.w0, this.x0, this.y0, continuation);
        qu6Var.Z = obj;
        return qu6Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0190  */
    @Override // defpackage.bh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object o(java.lang.Object r20) {
        /*
            Method dump skipped, instructions count: 406
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qu6.o(java.lang.Object):java.lang.Object");
    }
}
