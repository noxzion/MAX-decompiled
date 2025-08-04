package defpackage;

import android.util.SparseBooleanArray;
import java.util.HashSet;

/* loaded from: classes.dex */
public final class gc8 {
    public static final w1d d;
    public static final eya e;
    public final w1d a;
    public final eya b;
    public final ws6 c;

    static {
        HashSet hashSet = new HashSet();
        e8c e8cVar = v1d.d;
        for (int i = 0; i < e8cVar.o; i++) {
            hashSet.add(new v1d(((Integer) e8cVar.get(i)).intValue()));
        }
        d = new w1d(hashSet);
        HashSet hashSet2 = new HashSet();
        e8c e8cVar2 = v1d.e;
        for (int i2 = 0; i2 < e8cVar2.o; i2++) {
            hashSet2.add(new v1d(((Integer) e8cVar2.get(i2)).intValue()));
        }
        for (int i3 = 0; i3 < e8cVar.o; i3++) {
            hashSet2.add(new v1d(((Integer) e8cVar.get(i3)).intValue()));
        }
        new w1d(hashSet2);
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        for (int i4 : ea6.o) {
            oyb.k(!false);
            sparseBooleanArray.append(i4, true);
        }
        oyb.k(!false);
        e = new eya(new wi5(sparseBooleanArray));
    }

    public gc8(w1d w1dVar, eya eyaVar, ws6 ws6Var) {
        this.a = w1dVar;
        this.b = eyaVar;
        this.c = ws6Var;
    }
}
