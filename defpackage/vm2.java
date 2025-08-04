package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class vm2 extends l5e implements i26 {
    public final /* synthetic */ List A0;
    public final /* synthetic */ jv5 B0;
    public Serializable X;
    public Serializable Y;
    public int Z;
    public final /* synthetic */ nn2 w0;
    public final /* synthetic */ long x0;
    public final /* synthetic */ Long y0;
    public final /* synthetic */ List z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vm2(nn2 nn2Var, long j, Long l, ArrayList arrayList, ArrayList arrayList2, jv5 jv5Var, Continuation continuation) {
        super(2, continuation);
        this.w0 = nn2Var;
        this.x0 = j;
        this.y0 = l;
        this.z0 = arrayList;
        this.A0 = arrayList2;
        this.B0 = jv5Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((vm2) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new vm2(this.w0, this.x0, this.y0, (ArrayList) this.z0, (ArrayList) this.A0, this.B0, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0171 A[RETURN] */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.util.Queue] */
    @Override // defpackage.bh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object o(java.lang.Object r20) {
        /*
            Method dump skipped, instructions count: 380
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vm2.o(java.lang.Object):java.lang.Object");
    }
}
