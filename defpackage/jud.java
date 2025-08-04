package defpackage;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public final /* synthetic */ class jud implements j26 {
    public final /* synthetic */ int a;
    public final /* synthetic */ lud b;
    public final /* synthetic */ List c;

    public /* synthetic */ jud(lud ludVar, List list, int i) {
        this.a = i;
        this.b = ludVar;
        this.c = list;
    }

    @Override // defpackage.j26
    /* renamed from: apply */
    public final Object mo45apply(Object obj) {
        List list = this.c;
        lud ludVar = this.b;
        int i = 0;
        int i2 = this.a;
        List list2 = (List) obj;
        ludVar.getClass();
        switch (i2) {
            case 0:
                if (list2.isEmpty()) {
                    return dhd.g(list);
                }
                an5 an5VarA = an5.a(dhd.g(list), ludVar.d(list2));
                fja.D(Integer.MAX_VALUE, "maxConcurrency");
                return new en5(new pn5(an5VarA), new b36(new ArrayList(list2.size() + list.size())), new xsd(4));
            default:
                return new phd(new ps9(ms9.j(list), new d52(25, list2), 1).v(), new jud(ludVar, list2, i), 0);
        }
    }
}
