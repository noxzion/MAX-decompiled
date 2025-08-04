package defpackage;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public final /* synthetic */ class wsd implements j26 {
    public final /* synthetic */ int a;
    public final /* synthetic */ zsd b;
    public final /* synthetic */ List c;

    public /* synthetic */ wsd(zsd zsdVar, List list, int i) {
        this.a = i;
        this.b = zsdVar;
        this.c = list;
    }

    @Override // defpackage.j26
    /* renamed from: apply */
    public final Object mo45apply(Object obj) {
        List list = this.c;
        zsd zsdVar = this.b;
        int i = 1;
        int i2 = this.a;
        List list2 = (List) obj;
        zsdVar.getClass();
        switch (i2) {
            case 0:
                return new phd(new ps9(ms9.j(list), new d52(23, list2), 1).v(), new wsd(zsdVar, list2, i), 0);
            default:
                if (list2.isEmpty()) {
                    return dhd.g(list);
                }
                an5 an5VarA = an5.a(dhd.g(list), zsdVar.d(list2));
                fja.D(Integer.MAX_VALUE, "maxConcurrency");
                return new en5(new pn5(an5VarA), new b36(new ArrayList()), new xsd(4));
        }
    }
}
