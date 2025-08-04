package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class kr9 extends l5e implements i26 {
    public int X;
    public int Y;
    public final /* synthetic */ long Z;
    public final /* synthetic */ mr9 w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kr9(long j, mr9 mr9Var, Continuation continuation) {
        super(2, continuation);
        this.Z = j;
        this.w0 = mr9Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((kr9) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new kr9(this.Z, this.w0, continuation);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:48|(1:(1:(8:6|45|7|47|35|(1:40)|41|42)(2:13|14))(1:15))(3:21|22|(1:24))|52|26|50|27|(1:29)(6:30|47|35|(2:38|40)|41|42)) */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0097, code lost:
    
        r0 = r10;
        r10 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x009b, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b4  */
    @Override // defpackage.bh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object o(java.lang.Object r10) {
        /*
            Method dump skipped, instructions count: 232
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kr9.o(java.lang.Object):java.lang.Object");
    }
}
