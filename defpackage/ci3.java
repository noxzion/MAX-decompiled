package defpackage;

import java.util.ArrayList;

/* loaded from: classes2.dex */
public final /* synthetic */ class ci3 implements j6 {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ci3(int i, long j, long j2, Object obj) {
        this.a = i;
        this.d = obj;
        this.b = j;
        this.c = j2;
    }

    @Override // defpackage.j6
    public final void run() {
        switch (this.a) {
            case 0:
                di3 di3Var = (di3) this.d;
                di3Var.getClass();
                di3Var.c(this.b, new f00(this.c, 11));
                return;
            default:
                long j = this.b;
                long j2 = this.c;
                y95 y95Var = (y95) this.d;
                aec aecVar = y95Var.a;
                aecVar.c();
                try {
                    ArrayList arrayListC = y95Var.c();
                    int iIndexOf = arrayListC.indexOf(Long.valueOf(j));
                    int iIndexOf2 = arrayListC.indexOf(Long.valueOf(j2));
                    if (iIndexOf >= 0 && iIndexOf2 >= 0) {
                        Object obj = arrayListC.get(iIndexOf);
                        arrayListC.remove(iIndexOf);
                        arrayListC.add(iIndexOf2, obj);
                        y95Var.a(arrayListC);
                    }
                    aecVar.r();
                    return;
                } finally {
                    aecVar.l();
                }
        }
    }
}
