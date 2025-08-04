package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class m41 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ c41 Y;
    public final /* synthetic */ r41 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m41(c41 c41Var, r41 r41Var, Continuation continuation) {
        super(2, continuation);
        this.Y = c41Var;
        this.Z = r41Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((m41) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new m41(this.Y, this.Z, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.bh0
    public final Object o(Object obj) {
        Object value;
        LinkedHashMap linkedHashMap;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        c41 c41Var = this.Y;
        if (i == 0) {
            wx3.H(obj);
            long jLongValue = ((ndf) c41Var).b.longValue();
            this.X = 1;
            if (ek8.q(jLongValue, this) == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        grd grdVar = this.Z.o;
        do {
            value = grdVar.getValue();
            linkedHashMap = new LinkedHashMap((Map) value);
            linkedHashMap.remove(Integer.valueOf(c41Var.getPriority()));
        } while (!grdVar.b(value, ju7.W(linkedHashMap)));
        return jue.a;
    }
}
