package defpackage;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public abstract class l0b {
    public static final int a = hqb.pooling_container_listener_holder_tag;
    public static final int b = hqb.is_pooling_container_tag;

    public static final void a(View view) {
        gyc gycVarR = r1g.r((i26) pfa.o(view).b);
        while (gycVarR.hasNext()) {
            View view2 = (View) gycVarR.next();
            int i = a;
            m0b m0bVar = (m0b) view2.getTag(i);
            if (m0bVar == null) {
                m0bVar = new m0b();
                view2.setTag(i, m0bVar);
            }
            ArrayList arrayList = m0bVar.a;
            int iA = p23.A(arrayList);
            if (-1 < iA) {
                hr1.r(arrayList.get(iA));
                throw null;
            }
        }
    }
}
