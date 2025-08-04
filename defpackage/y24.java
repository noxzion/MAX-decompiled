package defpackage;

import android.net.Uri;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class y24 {
    public final LinkedHashMap a = new LinkedHashMap();

    public y24(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            z24 z24Var = (z24) it.next();
            Iterator it2 = z24Var.a().a.iterator();
            while (it2.hasNext()) {
                this.a.put((c34) it2.next(), z24Var);
            }
        }
    }

    public final wia a(Uri uri) {
        String strA = k34.a(uri);
        for (Map.Entry entry : this.a.entrySet()) {
            c34 c34Var = (c34) entry.getKey();
            z24 z24Var = (z24) entry.getValue();
            if (k34.a(c34Var.a).equals(strA)) {
                return new wia(c34Var, z24Var);
            }
        }
        return null;
    }
}
