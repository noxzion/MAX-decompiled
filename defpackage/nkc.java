package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class nkc extends l5e implements i26 {
    public int X;
    public final /* synthetic */ okc Y;
    public final /* synthetic */ long Z;
    public final /* synthetic */ long w0;
    public final /* synthetic */ String x0;
    public final /* synthetic */ long y0;
    public final /* synthetic */ boolean z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nkc(okc okcVar, long j, long j2, String str, long j3, boolean z, Continuation continuation) {
        super(2, continuation);
        this.Y = okcVar;
        this.Z = j;
        this.w0 = j2;
        this.x0 = str;
        this.y0 = j3;
        this.z0 = z;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((nkc) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new nkc(this.Y, this.Z, this.w0, this.x0, this.y0, this.z0, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        if (i == 0) {
            wx3.H(obj);
            String str = this.Y.a;
            long j = this.w0;
            String str2 = this.x0;
            long j2 = this.y0;
            fn6 fn6Var = udd.e;
            if (fn6Var != null && fn6Var.c()) {
                tn7 tn7Var = tn7.X;
                StringBuilder sbJ = m4b.j("Save new position:", j, " for video:", str2);
                sbJ.append(" in msg:");
                sbJ.append(j2);
                fn6Var.d(tn7Var, str, sbJ.toString(), null);
            }
            long j3 = this.Z;
            long j4 = 0;
            if (j3 == 0) {
                return jueVar;
            }
            long j5 = this.w0;
            if (j5 >= j3) {
                String str3 = this.Y.a;
                fn6 fn6Var2 = udd.e;
                if (fn6Var2 != null && fn6Var2.c()) {
                    fn6Var2.d(tn7.X, str3, wn6.k(hr1.k(j5, "Can't save this startTime:", " because it's more or equals with duration:"), j3, ". Reset initPos."), null);
                }
            } else {
                j4 = j5;
            }
            x2f x2fVar = (x2f) this.Y.c.getValue();
            String str4 = this.x0;
            x2fVar.getClass();
            v2f v2fVarA = x2f.a(str4);
            if (v2fVarA != null) {
                udd.q(this.Y.a, "Save new position. VideoContent in cache exist");
                x2f x2fVar2 = (x2f) this.Y.c.getValue();
                String str5 = this.x0;
                v2f v2fVarA2 = v2fVarA.a(j4);
                x2fVar2.getClass();
                x2f.a.put(str5, new w2f(v2fVarA2, System.currentTimeMillis()));
            }
            b29 b29Var = (b29) this.Y.b.getValue();
            long j6 = this.y0;
            String str6 = this.x0;
            final long j7 = this.Z;
            final boolean z = this.z0;
            final long j8 = j4;
            u16 u16Var = new u16() { // from class: mkc
                @Override // defpackage.u16
                public final Object invoke(Object obj2) {
                    urd.K((m00) obj2, j8, j7, z);
                    return jue.a;
                }
            };
            this.X = 1;
            b29Var.getClass();
            b29Var.a.n(j6, new w48(str6, 11, u16Var));
            if (jueVar == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return jueVar;
    }
}
