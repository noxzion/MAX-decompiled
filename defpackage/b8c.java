package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class b8c extends l5e implements i26 {
    public int X;
    public final /* synthetic */ jwc Y;
    public final /* synthetic */ c8c Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b8c(jwc jwcVar, c8c c8cVar, Continuation continuation) {
        super(2, continuation);
        this.Y = jwcVar;
        this.Z = c8cVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((b8c) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new b8c(this.Y, this.Z, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00bb  */
    @Override // defpackage.bh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object o(java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 304
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b8c.o(java.lang.Object):java.lang.Object");
    }
}
