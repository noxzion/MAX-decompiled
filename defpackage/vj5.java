package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class vj5 extends l5e implements u16 {
    public final /* synthetic */ int X;
    public int Y;
    public final /* synthetic */ n1c Z;
    public final /* synthetic */ int w0;
    public final /* synthetic */ d5b x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vj5(n1c n1cVar, int i, d5b d5bVar, Continuation continuation, int i2) {
        super(1, continuation);
        this.X = i2;
        this.Z = n1cVar;
        this.w0 = i;
        this.x0 = d5bVar;
    }

    @Override // defpackage.u16
    public final Object invoke(Object obj) {
        switch (this.X) {
            case 0:
                return new vj5(this.Z, this.w0, this.x0, (Continuation) obj, 0).o(jue.a);
            default:
                return new vj5(this.Z, this.w0, this.x0, (Continuation) obj, 1).o(jue.a);
        }
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) throws Throwable {
        switch (this.X) {
            case 0:
                pu3 pu3Var = pu3.a;
                int i = this.Y;
                if (i == 0) {
                    wx3.H(obj);
                    List listM = vx3.m(this.Z, this.w0);
                    if (!((ArrayList) listM).isEmpty()) {
                        this.Y = 1;
                        if (((a5b) this.x0).a.o(listM, this) == pu3Var) {
                            return pu3Var;
                        }
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    wx3.H(obj);
                }
                return Boolean.FALSE;
            default:
                pu3 pu3Var2 = pu3.a;
                int i2 = this.Y;
                if (i2 == 0) {
                    wx3.H(obj);
                    List listM2 = vx3.m(this.Z, this.w0);
                    if (!((ArrayList) listM2).isEmpty()) {
                        this.Y = 1;
                        if (((a5b) this.x0).a.o(listM2, this) == pu3Var2) {
                            return pu3Var2;
                        }
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    wx3.H(obj);
                }
                return Boolean.TRUE;
        }
    }
}
