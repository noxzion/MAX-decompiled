package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class o33 extends l5e implements i26 {
    public final /* synthetic */ s16 A0;
    public final /* synthetic */ k26 B0;
    public final /* synthetic */ rj5 C0;
    public i02 X;
    public byte[] Y;
    public int Z;
    public int w0;
    public int x0;
    public /* synthetic */ Object y0;
    public final /* synthetic */ pj5[] z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o33(rj5 rj5Var, s16 s16Var, k26 k26Var, Continuation continuation, pj5[] pj5VarArr) {
        super(2, continuation);
        this.z0 = pj5VarArr;
        this.A0 = s16Var;
        this.B0 = k26Var;
        this.C0 = rj5Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((o33) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        k26 k26Var = this.B0;
        o33 o33Var = new o33(this.C0, this.A0, k26Var, continuation, this.z0);
        o33Var.y0 = obj;
        return o33Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x00e2, code lost:
    
        if (r9 != 0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00e4, code lost:
    
        r12 = (java.lang.Object[]) r20.A0.invoke();
        r13 = r20.C0;
        r14 = r20.B0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00f0, code lost:
    
        if (r12 != null) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00f2, code lost:
    
        r20.y0 = r10;
        r20.X = r11;
        r20.Y = r2;
        r20.Z = r9;
        r20.w0 = r7;
        r20.x0 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0102, code lost:
    
        if (r14.invoke(r13, r10, r20) != r1) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0104, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0105, code lost:
    
        defpackage.cs.R(0, 0, 14, r10, r12);
        r20.y0 = r10;
        r20.X = r11;
        r20.Y = r2;
        r20.Z = r9;
        r20.w0 = r7;
        r20.x0 = 3;
        r11 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x011b, code lost:
    
        if (r14.invoke(r13, r12, r20) != r1) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x011d, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x009e, code lost:
    
        if (r9 != 0) goto L19;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:40:0x00e2, B:34:0x00d0], limit reached: 52 */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00bd A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00be A[LOOP:0: B:29:0x00be->B:52:?, LOOP_START, PHI: r9 r13
  0x00be: PHI (r9v3 int) = (r9v2 int), (r9v4 int) binds: [B:27:0x00bb, B:52:?] A[DONT_GENERATE, DONT_INLINE]
  0x00be: PHI (r13v5 uv6) = (r13v4 uv6), (r13v12 uv6) binds: [B:27:0x00bb, B:52:?] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v2, types: [us0] */
    /* JADX WARN: Type inference failed for: r11v3, types: [i02, n1c] */
    /* JADX WARN: Type inference failed for: r11v4, types: [i02, n1c] */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v7, types: [i02] */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r12v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v11, types: [int] */
    /* JADX WARN: Type inference failed for: r2v7, types: [int] */
    /* JADX WARN: Type inference failed for: r2v9, types: [int] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x0102 -> B:19:0x009e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x011b -> B:49:0x011e). Please report as a decompilation issue!!! */
    @Override // defpackage.bh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object o(java.lang.Object r21) {
        /*
            Method dump skipped, instructions count: 289
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o33.o(java.lang.Object):java.lang.Object");
    }
}
