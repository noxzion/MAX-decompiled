package defpackage;

import java.util.Iterator;
import java.util.LinkedHashSet;

/* loaded from: classes2.dex */
public final class ig6 implements hg6 {
    public final t97 a;
    public final LinkedHashSet b = new LinkedHashSet();
    public boolean c;
    public fg6 d;

    public ig6(t97 t97Var) {
        this.a = t97Var;
    }

    public final void a(fg6 fg6Var) {
        this.d = fg6Var;
        Iterator it = this.b.iterator();
        boolean z = false;
        boolean z2 = false;
        while (it.hasNext()) {
            boolean zQ = ((ao8) ((gg6) it.next())).Q(fg6Var, new zv(2, this, ig6.class, "processText", "processText(Ljava/lang/String;Ljava/util/List;)Ljava/util/List;", 0, 23));
            if (!z2) {
                z2 = zQ;
            }
        }
        if (fg6Var != null && !z2) {
            z = true;
        }
        this.c = z;
    }
}
