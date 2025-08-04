package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class sb2 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ zb2 Y;
    public final /* synthetic */ long Z;
    public final /* synthetic */ String w0;
    public final /* synthetic */ ak4 x0;
    public final /* synthetic */ long y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sb2(zb2 zb2Var, long j, String str, ak4 ak4Var, long j2, Continuation continuation) {
        super(2, continuation);
        this.Y = zb2Var;
        this.Z = j;
        this.w0 = str;
        this.x0 = ak4Var;
        this.y0 = j2;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((sb2) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new sb2(this.Y, this.Z, this.w0, this.x0, this.y0, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00d9 A[RETURN] */
    @Override // defpackage.bh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object o(java.lang.Object r22) {
        /*
            Method dump skipped, instructions count: 365
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sb2.o(java.lang.Object):java.lang.Object");
    }
}
