package defpackage;

import ru.ok.tamtam.android.db.room.OneMeRoomDatabase;

/* loaded from: classes2.dex */
public final /* synthetic */ class l52 implements j6 {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ l52(aa5 aa5Var) {
        this.a = 3;
        this.c = aa5Var;
        this.b = 0L;
    }

    @Override // defpackage.j6
    public final void run() {
        long j = this.b;
        Object obj = this.c;
        switch (this.a) {
            case 0:
                t52 t52Var = (t52) obj;
                t52Var.e();
                t52Var.f0("localRemoveChat", new q50(t52Var, j, 3));
                xdc xdcVar = ((hz3) ((a04) t52Var.l.get())).b;
                xdcVar.getClass();
                ((OneMeRoomDatabase) xdcVar.a.m()).p(new wdc(0, new nv2(xdcVar, j, 2)));
                to8 to8Var = (to8) t52Var.s.get();
                to8Var.getClass();
                udd.q("to8", "deleteMessages %d, all!");
                ((hz3) to8Var.a).c.d().e(j);
                break;
            case 1:
                di3 di3Var = (di3) obj;
                di3Var.c(j, new f00(((j2b) di3Var.h).a.m(), 13));
                break;
            case 2:
                ((gy9) ((w95) obj).a).g(5, j);
                break;
            default:
                ((gy9) ((aa5) obj).a).g(4, j);
                break;
        }
    }

    public /* synthetic */ l52(Object obj, long j, int i) {
        this.a = i;
        this.c = obj;
        this.b = j;
    }
}
