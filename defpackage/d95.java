package defpackage;

import java.util.List;

/* loaded from: classes2.dex */
public final /* synthetic */ class d95 implements of3, j26 {
    public final /* synthetic */ int a;
    public final /* synthetic */ l95 b;

    public /* synthetic */ d95(l95 l95Var, int i) {
        this.a = i;
        this.b = l95Var;
    }

    @Override // defpackage.of3
    public void accept(Object obj) {
        l95 l95Var = this.b;
        switch (this.a) {
            case 0:
                List list = (List) obj;
                l95Var.getClass();
                udd.p("l95", "onNotifUpdated: updated ids: %s", list);
                l95Var.Z.c(list);
                break;
            case 1:
                List list2 = (List) obj;
                l95Var.getClass();
                udd.p("l95", "on next favorite ids from obs: %s", list2);
                l95Var.Z.c(list2);
                break;
            case 2:
            default:
                q95 q95Var = (q95) obj;
                l95Var.getClass();
                long j = q95Var.b;
                if (j != 0) {
                    udd.p("l95", "loadFromMarker: new marker in response=%d", Long.valueOf(j));
                    l95Var.c(q95Var.b);
                    break;
                }
                break;
            case 3:
                List list3 = (List) obj;
                l95Var.getClass();
                udd.p("l95", "on next favorite sticker sets: %s", list3);
                l95Var.w0.c(list3);
                break;
        }
    }

    @Override // defpackage.j26
    /* renamed from: apply */
    public Object mo45apply(Object obj) {
        switch (this.a) {
            case 2:
                return ((lud) this.b.b.getValue()).c((List) obj);
            case 3:
            default:
                return new w63(((p95) this.b.a.getValue()).a(), 2, new d52(13, (List) obj));
            case 4:
                l95 l95Var = this.b;
                l95Var.getClass();
                return new y63(1, new sz(l95Var, 3, (Long) obj));
        }
    }
}
