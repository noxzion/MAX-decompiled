package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class mre {
    public final View b;
    public final HashMap a = new HashMap();
    public final ArrayList c = new ArrayList();

    public mre(View view) {
        this.b = view;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof mre)) {
            return false;
        }
        mre mreVar = (mre) obj;
        return this.b == mreVar.b && this.a.equals(mreVar.a);
    }

    public final int hashCode() {
        return this.a.hashCode() + (this.b.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sbN = me4.n("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n", "    view = ");
        sbN.append(this.b);
        sbN.append("\n");
        String strG = hr1.g(sbN.toString(), "    values:");
        HashMap map = this.a;
        for (String str : map.keySet()) {
            strG = strG + "    " + str + ": " + map.get(str) + "\n";
        }
        return strG;
    }
}
