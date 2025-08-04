package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class xm2 extends l5e implements i26 {
    public long X;
    public int Y;
    public final /* synthetic */ nn2 Z;
    public final /* synthetic */ Uri w0;
    public final /* synthetic */ Long x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xm2(nn2 nn2Var, Uri uri, Long l, Continuation continuation) {
        super(2, continuation);
        this.Z = nn2Var;
        this.w0 = uri;
        this.x0 = l;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((xm2) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new xm2(this.Z, this.w0, this.x0, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        long j;
        Object objA;
        pu3 pu3Var = pu3.a;
        int i = this.Y;
        jue jueVar = jue.a;
        nn2 nn2Var = this.Z;
        if (i == 0) {
            wx3.H(obj);
            i22 i22Var = (i22) nn2Var.Z0.a.getValue();
            if (i22Var != null) {
                qxc qxcVar = (qxc) nn2Var.F0.getValue();
                List listSingletonList = Collections.singletonList(new ugd(1, this.w0.toString()));
                long j2 = i22Var.a;
                this.X = j2;
                this.Y = 1;
                if (qxcVar.a(j2, null, listSingletonList, false, this.x0, null, this) == pu3Var) {
                    return pu3Var;
                }
                j = j2;
            }
            return jueVar;
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
            objA = obj;
            taf.o(nn2Var.c1, (yl2) objA);
            return jueVar;
        }
        long j3 = this.X;
        wx3.H(obj);
        j = j3;
        ns7 ns7Var = yl2.d;
        et0 et0VarQ = nn2.q(nn2Var);
        this.Y = 2;
        objA = ns7Var.a(j, 1, et0VarQ, null, true, this);
        if (objA == pu3Var) {
            return pu3Var;
        }
        taf.o(nn2Var.c1, (yl2) objA);
        return jueVar;
    }
}
