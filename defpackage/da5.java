package defpackage;

import java.util.List;

/* loaded from: classes2.dex */
public final /* synthetic */ class da5 implements of3, j26 {
    public final /* synthetic */ int a;
    public final /* synthetic */ fa5 b;

    public /* synthetic */ da5(fa5 fa5Var, int i) {
        this.a = i;
        this.b = fa5Var;
    }

    @Override // defpackage.of3
    public void accept(Object obj) {
        fa5 fa5Var = this.b;
        switch (this.a) {
            case 0:
                List list = (List) obj;
                fa5Var.getClass();
                udd.p("fa5", "onNotifUpdated: updated ids: %s", list);
                fa5Var.i.c(list);
                break;
            case 1:
                List list2 = (List) obj;
                fa5Var.getClass();
                udd.p("fa5", "on next favorite sticker ids from obs: %s", list2);
                fa5Var.i.c(list2);
                break;
            case 2:
            default:
                fa5Var.getClass();
                long j = ((z95) obj).b;
                if (j != 0) {
                    fa5Var.b(j);
                    break;
                }
                break;
            case 3:
                List list3 = (List) obj;
                fa5Var.getClass();
                udd.p("fa5", "on next favorite sticker: %s", list3);
                fa5Var.j.c(list3);
                break;
        }
    }

    @Override // defpackage.j26
    /* renamed from: apply */
    public Object mo45apply(Object obj) {
        switch (this.a) {
            case 2:
                return ((zsd) this.b.b.get()).b((List) obj);
            case 3:
            default:
                return new w63(((a95) this.b.a.get()).a(), 2, new d52(7, (List) obj));
            case 4:
                fa5 fa5Var = this.b;
                fa5Var.getClass();
                return new y63(1, new sz(fa5Var, 4, (Long) obj));
        }
    }
}
