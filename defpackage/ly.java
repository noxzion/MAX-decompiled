package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class ly extends l5e implements i26 {
    public final /* synthetic */ ny X;
    public final /* synthetic */ vo8 Y;
    public final /* synthetic */ Long Z;
    public final /* synthetic */ boolean w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ly(ny nyVar, vo8 vo8Var, Long l, boolean z, Continuation continuation) {
        super(2, continuation);
        this.X = nyVar;
        this.Y = vo8Var;
        this.Z = l;
        this.w0 = z;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((ly) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new ly(this.X, this.Y, this.Z, this.w0, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x016d  */
    @Override // defpackage.bh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object o(java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 506
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ly.o(java.lang.Object):java.lang.Object");
    }
}
