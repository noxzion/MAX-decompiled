package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.function.UnaryOperator;

/* loaded from: classes.dex */
public final /* synthetic */ class at5 implements UnaryOperator {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ at5(Object obj, int i, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.a) {
            case 0:
                sg5 sg5VarL = myc.L(new es(2, (List) this.b), new gw2(15, (ft5) this.c));
                bt5 bt5Var = bt5.a;
                Iterator it = sg5VarL.iterator();
                if (!it.hasNext()) {
                    return qw4.a;
                }
                Object objInvoke = bt5Var.invoke(it.next());
                if (!it.hasNext()) {
                    return Collections.singleton(objInvoke);
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                linkedHashSet.add(objInvoke);
                while (it.hasNext()) {
                    linkedHashSet.add(bt5Var.invoke(it.next()));
                }
                return linkedHashSet;
            case 1:
                Iterator it2 = ((Set) ((j54) this.b).b).iterator();
                while (true) {
                    boolean zHasNext = it2.hasNext();
                    Set set = (Set) this.c;
                    if (!zHasNext) {
                        return set;
                    }
                    set.add(new zta(((Number) it2.next()).longValue(), yta.a));
                }
            default:
                List list = (List) this.b;
                ArrayList arrayList = new ArrayList(q23.H(list, 10));
                Iterator it3 = list.iterator();
                while (it3.hasNext()) {
                    arrayList.add(cwd.q((cwd) this.c, (osd) it3.next()));
                }
                return arrayList;
        }
    }
}
