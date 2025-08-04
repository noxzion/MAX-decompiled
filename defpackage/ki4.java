package defpackage;

import android.util.SparseIntArray;
import java.util.ArrayList;
import one.me.rlottie.RLottie;

/* loaded from: classes2.dex */
public final class ki4 {
    public static ArrayList j;
    public static ki4 k;
    public static final ArrayList l = new ArrayList();
    public static final qzf m = new qzf(2);
    public final int d;
    public int e;
    public int g;
    public boolean h;
    public final ArrayList a = new ArrayList(10);
    public final SparseIntArray b = new SparseIntArray();
    public final ArrayList c = new ArrayList(10);
    public final re i = new re(17, this);
    public final int f = ji4.j.nextInt();

    public ki4(int i) {
        this.d = i;
    }

    public static void a(Runnable runnable, boolean z) {
        if (!je.b()) {
            RLottie.getLogger().o(new RuntimeException("wrong thread"));
            return;
        }
        ArrayList arrayList = j;
        qzf qzfVar = m;
        if (arrayList == null) {
            ArrayList arrayList2 = l;
            if (arrayList2.isEmpty()) {
                j = new ArrayList(100);
            } else {
                j = (ArrayList) arrayList2.remove(arrayList2.size() - 1);
            }
            if (!z) {
                je.d(qzfVar);
            }
        }
        j.add(runnable);
        if (z) {
            je.a.removeCallbacks(qzfVar);
            qzfVar.run();
        }
    }
}
