package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public final /* synthetic */ class k92 implements qf3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ k92(Object obj, long j, int i) {
        this.a = i;
        this.c = obj;
        this.b = j;
    }

    @Override // defpackage.qf3
    public final void accept(Object obj) {
        Object obj2 = this.c;
        switch (this.a) {
            case 0:
                Collection collection = (Collection) obj;
                l92 l92Var = (l92) obj2;
                l92Var.getClass();
                udd.p("l92", "ValidateMessagesTimeUseCase found some items for delete, size = %d", Integer.valueOf(collection.size()));
                l92Var.h.b(new v82(l92Var, this.b, collection, 1));
                break;
            default:
                Iterator it = ((List) obj).iterator();
                while (it.hasNext()) {
                    ((nec) obj2).g((xga) it.next(), this.b);
                }
                break;
        }
    }
}
