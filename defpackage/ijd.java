package defpackage;

import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class ijd {
    public final ArrayList a = new ArrayList();

    public final void a(w67... w67VarArr) {
        ArrayList arrayList = new ArrayList();
        for (w67 w67Var : w67VarArr) {
            String canonicalName = ((vy2) w67Var).a().getCanonicalName();
            if (canonicalName != null) {
                arrayList.add(canonicalName);
            }
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        this.a.add(o23.T(cs.g0((String[]) Arrays.copyOf(strArr, strArr.length))));
    }
}
