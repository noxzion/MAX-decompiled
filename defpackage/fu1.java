package defpackage;

import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public interface fu1 {
    Set a();

    int b();

    boolean c();

    String d();

    yh7 e();

    default fu1 f() {
        return this;
    }

    int g();

    kje h();

    default wu1 i() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(new zt1() { // from class: eu1
            @Override // defpackage.zt1
            public final List a(List list) {
                String strD = this.b.d();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    fu1 fu1Var = (fu1) it.next();
                    e07.k(fu1Var instanceof fu1);
                    if (fu1Var.d().equals(strD)) {
                        return Collections.singletonList(fu1Var);
                    }
                }
                throw new IllegalStateException(wn6.i("Unable to find camera with id ", strD, " from list of available cameras."));
            }
        });
        linkedHashSet.add(new db7(g()));
        return new wu1(linkedHashSet);
    }

    String j();

    List k(int i);

    int l(int i);

    boolean m();

    void n(mh4 mh4Var, wq1 wq1Var);

    yx4 o();

    xe6 p();

    List q(int i);

    yh7 r();

    void s(ps1 ps1Var);
}
