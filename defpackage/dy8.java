package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class dy8 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ yt0 Y;
    public final /* synthetic */ zz8 Z;
    public final /* synthetic */ long w0;
    public final /* synthetic */ vw6 x0;
    public final /* synthetic */ eu0 y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dy8(yt0 yt0Var, zz8 zz8Var, long j, vw6 vw6Var, eu0 eu0Var, Continuation continuation) {
        super(2, continuation);
        this.Y = yt0Var;
        this.Z = zz8Var;
        this.w0 = j;
        this.x0 = vw6Var;
        this.y0 = eu0Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((dy8) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new dy8(this.Y, this.Z, this.w0, this.x0, this.y0, continuation);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006d  */
    @Override // defpackage.bh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object o(java.lang.Object r20) {
        /*
            Method dump skipped, instructions count: 332
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dy8.o(java.lang.Object):java.lang.Object");
    }
}
