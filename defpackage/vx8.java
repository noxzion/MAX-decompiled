package defpackage;

import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class vx8 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ zz8 Y;
    public final /* synthetic */ long Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vx8(zz8 zz8Var, long j, Continuation continuation) {
        super(2, continuation);
        this.Y = zz8Var;
        this.Z = j;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        vx8 vx8Var = (vx8) n((tt3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        vx8Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        vx8 vx8Var = new vx8(this.Y, this.Z, continuation);
        vx8Var.X = obj;
        return vx8Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        ked kedVar;
        wx3.H(obj);
        tt3 tt3Var = (tt3) this.X;
        if (tt3Var instanceof st3) {
            kedVar = new ked(((st3) tt3Var).a, 0, null, 6);
        } else {
            if (!(tt3Var instanceof rt3)) {
                throw new NoWhenBranchMatchedException();
            }
            kedVar = new ked(((rt3) tt3Var).a, 0, null, 6);
        }
        zz8 zz8Var = this.Y;
        taf.o(zz8Var.y1, kedVar);
        zz8Var.D1.remove(new Long(this.Z));
        return jue.a;
    }
}
