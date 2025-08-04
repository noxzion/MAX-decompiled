package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class o2e extends l5e implements i26 {
    public final /* synthetic */ yha X;
    public final /* synthetic */ Set Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o2e(yha yhaVar, LinkedHashSet linkedHashSet, Continuation continuation) {
        super(2, continuation);
        this.X = yhaVar;
        this.Y = linkedHashSet;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((o2e) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new o2e(this.X, (LinkedHashSet) this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        yha yhaVar = this.X;
        boolean z = ((n62) yhaVar.a) == n62.b;
        Set set = this.Y;
        List listB = z ? ((h3e) yhaVar.c).b((LinkedHashSet) set) : ((jp3) yhaVar.o).b((LinkedHashSet) set);
        ArrayList arrayList = new ArrayList(q23.H(listB, 10));
        Iterator it = listB.iterator();
        while (it.hasNext()) {
            arrayList.add(new l3e((e2e) it.next(), !z));
        }
        return arrayList;
    }
}
