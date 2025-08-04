package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class ky extends l5e implements i26 {
    public final /* synthetic */ ny X;
    public final /* synthetic */ xm8 Y;
    public final /* synthetic */ Long Z;
    public final /* synthetic */ int w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ky(ny nyVar, xm8 xm8Var, Long l, int i, Continuation continuation) {
        super(2, continuation);
        this.X = nyVar;
        this.Y = xm8Var;
        this.Z = l;
        this.w0 = i;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((ky) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new ky(this.X, this.Y, this.Z, this.w0, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x00d3  */
    @Override // defpackage.bh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object o(java.lang.Object r22) {
        /*
            Method dump skipped, instructions count: 563
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ky.o(java.lang.Object):java.lang.Object");
    }
}
