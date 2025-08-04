package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class jkc extends l5e implements i26 {
    public final /* synthetic */ v2b X;
    public final /* synthetic */ byte[] Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jkc(v2b v2bVar, byte[] bArr, Continuation continuation) {
        super(2, continuation);
        this.X = v2bVar;
        this.Y = bArr;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((jkc) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new jkc(this.X, this.Y, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0074, code lost:
    
        r14 = 0;
        r10 = r11;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0071 A[EDGE_INSN: B:76:0x0071->B:32:0x0071 BREAK  A[LOOP:0: B:3:0x0020->B:9:0x0035], EDGE_INSN: B:77:0x0071->B:32:0x0071 BREAK  A[LOOP:0: B:3:0x0020->B:9:0x0035]] */
    @Override // defpackage.bh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object o(java.lang.Object r21) {
        /*
            Method dump skipped, instructions count: 275
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jkc.o(java.lang.Object):java.lang.Object");
    }
}
