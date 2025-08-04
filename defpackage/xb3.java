package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class xb3 extends l5e implements i26 {
    public long X;
    public int Y;
    public /* synthetic */ Object Z;
    public final /* synthetic */ zb3 w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xb3(zb3 zb3Var, Continuation continuation) {
        super(2, continuation);
        this.w0 = zb3Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((xb3) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        xb3 xb3Var = new xb3(this.w0, continuation);
        xb3Var.Z = obj;
        return xb3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00d2  */
    @Override // defpackage.bh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object o(java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 240
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xb3.o(java.lang.Object):java.lang.Object");
    }
}
