package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class k14 extends l5e implements u16 {
    public final /* synthetic */ int X;
    public int Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k14(Object obj, Object obj2, Continuation continuation, int i) {
        super(1, continuation);
        this.X = i;
        this.Z = obj;
        this.w0 = obj2;
    }

    @Override // defpackage.u16
    public final Object invoke(Object obj) {
        Continuation continuation = (Continuation) obj;
        switch (this.X) {
            case 0:
                return new k14((m14) this.Z, (zb9) this.w0, continuation, 0).o(jue.a);
            case 1:
                return new k14((rj5) this.Z, (l7c) this.w0, continuation, 1).o(jue.a);
            default:
                return new k14((zec) this.Z, (lxc) ((u16) this.w0), continuation, 2).o(jue.a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0022 A[PHI: r6
  0x0022: PHI (r6v2 long) = (r6v1 long), (r6v7 long) binds: [B:10:0x001e, B:27:0x0095] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0097  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0056 -> B:16:0x0059). Please report as a decompilation issue!!! */
    @Override // defpackage.bh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object o(java.lang.Object r11) {
        /*
            Method dump skipped, instructions count: 292
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k14.o(java.lang.Object):java.lang.Object");
    }
}
