package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class p87 implements g1e {
    public List a;

    public /* synthetic */ p87(List list) {
        this.a = list;
    }

    public r33 a(int i, String str) {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            hge hgeVarA = ((tze) it.next()).a(i, str);
            if (hgeVarA != null) {
                arrayList.add(hgeVarA);
            }
        }
        if (!(!arrayList.isEmpty())) {
            arrayList = null;
        }
        if (arrayList != null) {
            return new r33(arrayList);
        }
        return null;
    }

    @Override // defpackage.g1e
    public int h(long j) {
        return j < 0 ? 0 : -1;
    }

    @Override // defpackage.g1e
    public long k(int i) {
        swb.e(i == 0);
        return 0L;
    }

    @Override // defpackage.g1e
    public List q(long j) {
        return j >= 0 ? this.a : Collections.emptyList();
    }

    @Override // defpackage.g1e
    public int u() {
        return 1;
    }
}
