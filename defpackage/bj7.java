package defpackage;

import android.content.Context;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class bj7 extends l5e implements i26 {
    public ud0 X;
    public e0f Y;
    public int Z;
    public final /* synthetic */ stf w0;
    public final /* synthetic */ Context x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bj7(stf stfVar, Context context, Continuation continuation) {
        super(2, continuation);
        this.w0 = stfVar;
        this.x0 = context;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((bj7) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new bj7(this.w0, this.x0, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.bh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object o(java.lang.Object r10) {
        /*
            Method dump skipped, instructions count: 304
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bj7.o(java.lang.Object):java.lang.Object");
    }
}
