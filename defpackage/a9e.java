package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class a9e extends l5e implements i26 {
    public long X;
    public int Y;
    public final /* synthetic */ b9e Z;
    public final /* synthetic */ boolean w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a9e(b9e b9eVar, boolean z, Continuation continuation) {
        super(2, continuation);
        this.Z = b9eVar;
        this.w0 = z;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((a9e) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new a9e(this.Z, this.w0, continuation);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:0|2|(1:(1:(1:(2:7|65)(2:8|9))(6:10|46|(1:51)|52|(3:54|(1:62)|(1:64))|65))(1:11))(2:12|(1:14))|15|16|(4:24|(1:29)|30|(2:32|(4:68|35|(1:37)(1:38)|39)))|40|70|41|42|(1:44)(6:45|46|(2:49|51)|52|(0)|65)) */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0160  */
    @Override // defpackage.bh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object o(java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 486
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a9e.o(java.lang.Object):java.lang.Object");
    }
}
