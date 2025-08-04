package defpackage;

import java.util.ArrayList;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class wi extends l5e implements i26 {
    public ArrayList X;
    public int Y;
    public final /* synthetic */ gj Z;
    public final /* synthetic */ zb9 w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wi(gj gjVar, zb9 zb9Var, Continuation continuation) {
        super(2, continuation);
        this.Z = gjVar;
        this.w0 = zb9Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((wi) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new wi(this.Z, this.w0, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00f6 A[LOOP:0: B:37:0x00f0->B:39:0x00f6, LOOP_END] */
    @Override // defpackage.bh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object o(java.lang.Object r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 266
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wi.o(java.lang.Object):java.lang.Object");
    }
}
