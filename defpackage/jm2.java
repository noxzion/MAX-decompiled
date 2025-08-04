package defpackage;

import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class jm2 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ nn2 Y;
    public final /* synthetic */ Long Z;
    public final /* synthetic */ Long w0;
    public final /* synthetic */ CharSequence x0;
    public final /* synthetic */ List y0;
    public final /* synthetic */ boolean z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jm2(nn2 nn2Var, Long l, Long l2, CharSequence charSequence, List list, boolean z, Continuation continuation) {
        super(2, continuation);
        this.Y = nn2Var;
        this.Z = l;
        this.w0 = l2;
        this.x0 = charSequence;
        this.y0 = list;
        this.z0 = z;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((jm2) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new jm2(this.Y, this.Z, this.w0, this.x0, this.y0, this.z0, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            yr4 yr4Var = this.Y.X;
            long jLongValue = this.Z.longValue();
            long jLongValue2 = this.w0.longValue();
            this.X = 1;
            if (yr4Var.a(jLongValue, jLongValue2, this.x0, this.y0, this.z0, this) == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return jue.a;
    }
}
