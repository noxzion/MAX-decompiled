package defpackage;

import java.util.Collections;
import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class yj2 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ dk2 Y;
    public final /* synthetic */ long Z;
    public final /* synthetic */ boolean w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yj2(dk2 dk2Var, long j, boolean z, Continuation continuation) {
        super(2, continuation);
        this.Y = dk2Var;
        this.Z = j;
        this.w0 = z;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((yj2) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new yj2(this.Y, this.Z, this.w0, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        if (i == 0) {
            wx3.H(obj);
            dk2 dk2Var = this.Y;
            Long lJ = dk2Var.j();
            if (lJ != null) {
                long jLongValue = lJ.longValue();
                ee4 ee4Var = (ee4) dk2Var.m.getValue();
                List listSingletonList = Collections.singletonList(new Long(this.Z));
                this.X = 1;
                ee4Var.a(dk2Var.a, jLongValue, listSingletonList, this.w0);
                if (jueVar == pu3Var) {
                    return pu3Var;
                }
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
