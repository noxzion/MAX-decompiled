package defpackage;

import java.util.ArrayList;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class ui extends l5e implements i26 {
    public ArrayList X;
    public int Y;
    public final /* synthetic */ zb9 Z;
    public final /* synthetic */ gj w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ui(gj gjVar, zb9 zb9Var, Continuation continuation) {
        super(2, continuation);
        this.Z = zb9Var;
        this.w0 = gjVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((ui) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new ui(this.w0, this.Z, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0136 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0137 A[RETURN] */
    @Override // defpackage.bh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object o(java.lang.Object r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 312
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ui.o(java.lang.Object):java.lang.Object");
    }
}
