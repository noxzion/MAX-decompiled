package defpackage;

import bolts.Task;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class kde implements dr3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ kde(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.dr3
    public final Object a(Task task) {
        switch (this.a) {
            case 0:
                jde jdeVar = (jde) this.b;
                jdeVar.getClass();
                boolean zIsCancelled = task.isCancelled();
                wde wdeVar = jdeVar.b;
                if (zIsCancelled) {
                    wdeVar.a();
                    return null;
                }
                if (task.isFaulted()) {
                    wdeVar.b(task.getError());
                    return null;
                }
                wdeVar.c(task.getResult());
                return null;
            default:
                Collection collection = (Collection) this.b;
                if (collection.size() == 0) {
                    return Collections.emptyList();
                }
                ArrayList arrayList = new ArrayList();
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    arrayList.add(((Task) it.next()).getResult());
                }
                return arrayList;
        }
    }
}
