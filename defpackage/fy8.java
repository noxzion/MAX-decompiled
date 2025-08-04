package defpackage;

import android.net.Uri;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class fy8 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ zz8 Y;
    public final /* synthetic */ long Z;
    public final /* synthetic */ String w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fy8(zz8 zz8Var, long j, String str, Continuation continuation) {
        super(2, continuation);
        this.Y = zz8Var;
        this.Z = j;
        this.w0 = str;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((fy8) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new fy8(this.Y, this.Z, this.w0, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        zz8 zz8Var = this.Y;
        if (i == 0) {
            wx3.H(obj);
            bv2 bv2Var = zz8Var.w0;
            this.X = 1;
            obj = ((aw2) bv2Var).k(this.Z, this);
            if (obj == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        i22 i22Var = (i22) obj;
        if (i22Var == null || !i22Var.G() || (i22Var.W() && !i22Var.b0())) {
            String str = this.w0;
            if (i22Var == null && str == null) {
                taf.o(zz8Var.y1, new ked(new hge(c7a.P0), 0, null, 6));
            } else if (str != null) {
                ef7 ef7Var = (ef7) zz8Var.a1.getValue();
                ef7Var.getClass();
                ef7Var.e(Uri.parse(str));
            } else {
                taf.o(zz8Var.y1, new ked(new hge(c7a.Q0), 0, null, 6));
            }
        } else {
            taf.o(zz8Var.B1, bx8.c.a2(i22Var.a));
        }
        return jue.a;
    }
}
