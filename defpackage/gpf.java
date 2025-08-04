package defpackage;

import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class gpf extends l5e implements i26 {
    public int X;
    public final /* synthetic */ int Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ ipf w0;
    public final /* synthetic */ List x0;
    public ahf y0;
    public int z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gpf(int i, Object obj, Continuation continuation, ipf ipfVar, List list) {
        super(2, continuation);
        this.Y = i;
        this.Z = obj;
        this.w0 = ipfVar;
        this.x0 = list;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((gpf) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new gpf(this.Y, this.Z, continuation, this.w0, this.x0);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        ahf ahfVar;
        Object objA;
        int i;
        pu3 pu3Var = pu3.a;
        int i2 = this.X;
        int i3 = 1;
        if (i2 == 0) {
            wx3.H(obj);
            ahfVar = (ahf) this.Z;
            b96 b96Var = (b96) this.w0.o.getValue();
            long j = ahfVar.c;
            fj0 fj0Var = fj0.a;
            this.y0 = ahfVar;
            int i4 = this.Y;
            this.z0 = i4;
            this.X = 1;
            objA = b96Var.a(j, fj0Var, this);
            if (objA == pu3Var) {
                return pu3Var;
            }
            i = i4;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = this.z0;
            ahfVar = this.y0;
            wx3.H(obj);
            objA = obj;
        }
        y86 y86Var = (y86) objA;
        o7d o7dVar = new o7d(ahfVar.c, 0, new lge(y86Var.a), null, null, null, w6d.a, null, null, 0, new r6d(y86Var.c, y86Var.b), 952);
        List list = this.x0;
        if (list.size() == 1) {
            i3 = 4;
        } else if (i != 0) {
            i3 = i == p23.A(list) ? 3 : 2;
        }
        int i5 = i3;
        lkf.c.getClass();
        return new xof(o7dVar, new a34(":settings/webapp?bot_id=" + ahfVar.c), ahfVar.c, i5);
    }
}
