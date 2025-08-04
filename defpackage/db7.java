package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class db7 implements zt1 {
    public final int b;

    public db7(int i) {
        this.b = i;
    }

    @Override // defpackage.zt1
    public final List a(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            fu1 fu1Var = (fu1) it.next();
            e07.j("The camera info doesn't contain internal implementation.", fu1Var instanceof fu1);
            if (fu1Var.g() == this.b) {
                arrayList.add(fu1Var);
            }
        }
        return arrayList;
    }
}
