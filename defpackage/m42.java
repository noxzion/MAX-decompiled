package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class m42 extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ o42 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m42(o42 o42Var, Continuation continuation) {
        super(2, continuation);
        this.Z = o42Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((m42) n((String) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        m42 m42Var = new m42(this.Z, continuation);
        m42Var.Y = obj;
        return m42Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0140  */
    /* JADX WARN: Type inference failed for: r0v14, types: [mc9] */
    @Override // defpackage.bh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object o(java.lang.Object r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 398
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m42.o(java.lang.Object):java.lang.Object");
    }
}
