package defpackage;

import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class j59 extends l5e implements i26 {
    public final /* synthetic */ long A0;
    public Object X;
    public Object Y;
    public r59 Z;
    public int w0;
    public /* synthetic */ Object x0;
    public final /* synthetic */ List y0;
    public final /* synthetic */ r59 z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j59(List list, r59 r59Var, long j, Continuation continuation) {
        super(2, continuation);
        this.y0 = list;
        this.z0 = r59Var;
        this.A0 = j;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((j59) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        j59 j59Var = new j59(this.y0, this.z0, this.A0, continuation);
        j59Var.x0 = obj;
        return j59Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00f3 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0119  */
    @Override // defpackage.bh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object o(java.lang.Object r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 359
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j59.o(java.lang.Object):java.lang.Object");
    }
}
