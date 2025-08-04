package defpackage;

import defpackage.rf0;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public final /* synthetic */ class ps7 implements of3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ vs7 b;
    public final /* synthetic */ String c;

    public /* synthetic */ ps7(vs7 vs7Var, String str, int i) {
        this.a = i;
        this.b = vs7Var;
        this.c = str;
    }

    @Override // defpackage.of3
    public final void accept(Object obj) {
        final String str = this.c;
        vs7 vs7Var = this.b;
        switch (this.a) {
            case 0:
                on2 on2Var = (on2) obj;
                vs7Var.getClass();
                List<ds8> list = on2Var.c;
                ArrayList arrayList = new ArrayList(list.size());
                for (ds8 ds8Var : list) {
                    try {
                        ym8 ym8Var = ds8Var.b;
                        List list2 = ds8Var.o;
                        arrayList.add(new prc(3, ds8Var.c, (ArrayList) list2, null, null, ym8Var, ds8Var.a, null));
                    } catch (Throwable th) {
                        throw new RuntimeException(th);
                    }
                }
                vs7Var.m.addAll(arrayList);
                ArrayList arrayList2 = vs7Var.p;
                arrayList2.addAll(arrayList);
                String str2 = on2Var.X;
                if (str2 == null || !str2.equals("0")) {
                    vs7Var.r = on2Var.X;
                } else {
                    vs7Var.r = null;
                }
                ms7 ms7Var = vs7Var.h;
                if (ms7Var != null) {
                    ms7Var.g(str, vs7Var.m);
                    ms7 ms7Var2 = vs7Var.h;
                    new ArrayList(arrayList2);
                    ms7Var2.getClass();
                    return;
                }
                return;
            case 1:
                final Throwable th2 = (Throwable) obj;
                vs7Var.getClass();
                udd.s("vs7", "searchChatsAndMessages: exception", th2);
                vs7Var.g.a(new RuntimeException(str, th2) { // from class: ru.ok.tamtam.search.MainSearchLoaderImpl$NotFoundException
                    {
                        super(rf0.h("query is ", str), th2);
                    }
                });
                return;
            default:
                final Throwable th3 = (Throwable) obj;
                vs7Var.getClass();
                udd.s("vs7", "searchChats: exception", th3);
                vs7Var.g.a(new RuntimeException(str, th3) { // from class: ru.ok.tamtam.search.MainSearchLoaderImpl$NotFoundException
                    {
                        super(rf0.h("query is ", str), th3);
                    }
                });
                return;
        }
    }
}
