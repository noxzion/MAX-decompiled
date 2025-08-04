package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class m78 extends l5e implements i26 {
    public final /* synthetic */ Object X;
    public final /* synthetic */ r78 Y;
    public final /* synthetic */ xm8 Z;
    public final /* synthetic */ Long w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m78(Object obj, Continuation continuation, r78 r78Var, xm8 xm8Var, Long l) {
        super(2, continuation);
        this.X = obj;
        this.Y = r78Var;
        this.Z = xm8Var;
        this.w0 = l;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((m78) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new m78(this.X, continuation, this.Y, this.Z, this.w0);
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x011d  */
    @Override // defpackage.bh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object o(java.lang.Object r21) {
        /*
            Method dump skipped, instructions count: 326
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m78.o(java.lang.Object):java.lang.Object");
    }
}
