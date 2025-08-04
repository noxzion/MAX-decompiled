package defpackage;

import java.util.ArrayList;
import java.util.Map;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class ra extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ sa Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ra(sa saVar, Continuation continuation) {
        super(2, continuation);
        this.Y = saVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        ra raVar = (ra) n((Map) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        raVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        ra raVar = new ra(this.Y, continuation);
        raVar.X = obj;
        return raVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        Object value;
        mge hgeVar;
        ArrayList arrayListG;
        wx3.H(obj);
        Map map = (Map) this.X;
        sa saVar = this.Y;
        grd grdVar = saVar.o;
        do {
            value = grdVar.getValue();
            qa qaVar = (qa) value;
            hgeVar = map.isEmpty() ? new hge(r1a.S1) : new dge(q1a.a, map.size());
            saVar.b.getClass();
            arrayListG = m54.g(map);
            qaVar.getClass();
        } while (!grdVar.b(value, new qa(hgeVar, arrayListG)));
        return jue.a;
    }
}
