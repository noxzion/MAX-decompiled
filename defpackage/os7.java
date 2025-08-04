package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/* loaded from: classes2.dex */
public final /* synthetic */ class os7 implements of3, j26 {
    public final /* synthetic */ int a;
    public final /* synthetic */ vs7 b;

    public /* synthetic */ os7(vs7 vs7Var, int i) {
        this.a = i;
        this.b = vs7Var;
    }

    @Override // defpackage.of3
    public void accept(Object obj) {
        switch (this.a) {
            case 0:
                vs7 vs7Var = this.b;
                vs7Var.getClass();
                vs7Var.n = ((us7) obj).c;
                break;
            default:
                Throwable th = (Throwable) obj;
                vs7 vs7Var2 = this.b;
                vs7Var2.getClass();
                udd.s("vs7", "searchMessages: exception", th);
                vs7Var2.g.a(th);
                break;
        }
    }

    @Override // defpackage.j26
    /* renamed from: apply */
    public Object mo45apply(Object obj) {
        switch (this.a) {
            case 2:
                vs7 vs7Var = this.b;
                xib xibVar = (xib) obj;
                vs7Var.getClass();
                List list = xibVar.c;
                List list2 = vs7Var.n;
                vj9 vj9Var = gsc.b;
                list.removeAll((List) list.stream().filter(new esc(list2, (List) list2.stream().filter(new ei3(3)).map(new fi3(6)).collect(Collectors.toList()), (List) list2.stream().filter(new ei3(4)).map(new fi3(7)).collect(Collectors.toList()), 1)).collect(Collectors.toList()));
                int i = xibVar.o;
                Long l = xibVar.X;
                xib xibVar2 = new xib();
                xibVar2.c = list;
                xibVar2.o = i;
                xibVar2.X = l;
                return xibVar2;
            default:
                on2 on2Var = (on2) obj;
                vs7 vs7Var2 = this.b;
                vs7Var2.getClass();
                List<ds8> list3 = on2Var.c;
                ArrayList arrayList = new ArrayList(list3.size());
                for (ds8 ds8Var : list3) {
                    try {
                        ym8 ym8Var = ds8Var.b;
                        List list4 = ds8Var.o;
                        arrayList.add(new prc(3, ds8Var.c, (ArrayList) list4, null, null, ym8Var, ds8Var.a, null));
                    } catch (Throwable th) {
                        throw new RuntimeException(th);
                    }
                }
                String str = on2Var.X;
                if (str == null || !str.equals("0")) {
                    vs7Var2.r = on2Var.X;
                } else {
                    vs7Var2.r = null;
                }
                return arrayList;
        }
    }
}
