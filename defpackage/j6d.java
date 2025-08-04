package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class j6d extends l5e implements i26 {
    public int X;
    public final /* synthetic */ k6d Y;
    public final /* synthetic */ long Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j6d(k6d k6dVar, long j, Continuation continuation) {
        super(2, continuation);
        this.Y = k6dVar;
        this.Z = j;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((j6d) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new j6d(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        Object value;
        LinkedHashMap linkedHashMap;
        long j;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        k6d k6dVar = this.Y;
        if (i == 0) {
            wx3.H(obj);
            grd grdVar = k6dVar.x0;
            do {
                value = grdVar.getValue();
                linkedHashMap = new LinkedHashMap((Map) value);
                j = this.Z;
                linkedHashMap.remove(new Long(j));
            } while (!grdVar.b(value, linkedHashMap));
            mn3 mn3Var = (mn3) k6dVar.Z.getValue();
            this.X = 1;
            mn3Var.a(j);
            if (jueVar == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        taf.o(k6dVar.C0, new x5d(new hge(xaa.f)));
        return jueVar;
    }
}
