package defpackage;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public final class wj3 extends lbe implements co7 {
    public final List c;

    public wj3(List list) {
        this.c = list;
    }

    @Override // defpackage.co7
    public final String a(boolean z, boolean z2) {
        return "CONTACT_INFO.Response(contacts=" + gwf.A(this.c, z, z2) + ')';
    }

    public final List c() {
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.c) {
            if (((uj3) obj) != sj3.E0) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof wj3) && hhd.f(this.c, ((wj3) obj).c);
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    @Override // defpackage.eae
    public final String toString() {
        return a(false, false);
    }
}
