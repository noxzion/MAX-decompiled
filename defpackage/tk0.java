package defpackage;

import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class tk0 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ vk0 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tk0(vk0 vk0Var, Continuation continuation) {
        super(2, continuation);
        this.Y = vk0Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((tk0) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new tk0(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        grd grdVar;
        Object value;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        vk0 vk0Var = this.Y;
        if (i == 0) {
            wx3.H(obj);
            long j = vk0Var.l.get();
            this.X = 1;
            obj = vk0.f(vk0Var, null, j, this);
            if (obj == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        wia wiaVar = (wia) obj;
        jue jueVar = jue.a;
        if (wiaVar == null) {
            return jueVar;
        }
        long jLongValue = ((Number) wiaVar.a).longValue();
        List list = (List) wiaVar.b;
        vk0Var.l.set(jLongValue);
        do {
            grdVar = vk0Var.h;
            value = grdVar.getValue();
        } while (!grdVar.b(value, o23.i0((List) value, list)));
        return jueVar;
    }
}
