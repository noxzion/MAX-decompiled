package defpackage;

import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes2.dex */
public final /* synthetic */ class ev2 implements u16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ kv2 b;
    public final /* synthetic */ long c;

    public /* synthetic */ ev2(kv2 kv2Var, long j, int i) {
        this.a = i;
        this.b = kv2Var;
        this.c = j;
    }

    @Override // defpackage.u16
    public final Object invoke(Object obj) {
        switch (this.a) {
            case 0:
                kv2 kv2Var = this.b;
                ConcurrentHashMap concurrentHashMap = ((t52) ((t97) kv2Var.c).getValue()).f;
                long j = this.c;
                grd grdVarA = hrd.a((i22) concurrentHashMap.get(Long.valueOf(j)));
                i22 i22Var = (i22) grdVarA.getValue();
                if (i22Var == null) {
                    xs7.E((ou3) ((r7e) kv2Var.X).getValue(), null, null, new hv2(grdVarA, null, kv2Var, j), 3);
                } else {
                    ((mc9) ((ConcurrentHashMap) kv2Var.Z).computeIfAbsent(Long.valueOf(i22Var.b.a), new jv2(new ty0(3, i22Var)))).setValue(i22Var);
                }
                return grdVarA;
            default:
                kv2 kv2Var2 = this.b;
                ConcurrentHashMap concurrentHashMap2 = ((t52) ((t97) kv2Var2.c).getValue()).g;
                long j2 = this.c;
                grd grdVarA2 = hrd.a((i22) concurrentHashMap2.get(Long.valueOf(j2)));
                i22 i22Var2 = (i22) grdVarA2.getValue();
                if (i22Var2 == null) {
                    xs7.E((ou3) ((r7e) kv2Var2.X).getValue(), null, null, new iv2(grdVarA2, null, kv2Var2, j2), 3);
                } else {
                    ((mc9) ((ConcurrentHashMap) kv2Var2.Y).computeIfAbsent(Long.valueOf(i22Var2.a), new jv2(new ty0(3, i22Var2)))).setValue(i22Var2);
                }
                return grdVarA2;
        }
    }
}
