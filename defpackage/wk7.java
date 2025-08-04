package defpackage;

import android.content.ContentResolver;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes2.dex */
public final class wk7 {
    public static final /* synthetic */ int h = 0;
    public final tt0 a;
    public final ku3 b;
    public final gl7 c;
    public final pae d;
    public final ContextScope e;
    public final pwc f;
    public Map g;

    public wk7(tt0 tt0Var, ku3 ku3Var, g2b g2bVar, gl7 gl7Var, pae paeVar, ContentResolver contentResolver, bf5 bf5Var) {
        this.a = tt0Var;
        this.b = ku3Var;
        this.c = gl7Var;
        this.d = paeVar;
        n3a n3aVar = (n3a) paeVar;
        ContextScope contextScopeA = n1g.a(n3aVar.a());
        this.e = contextScopeA;
        j2b j2bVar = (j2b) g2bVar;
        this.f = new pwc(j2bVar.c, j2bVar.e, new otf(contentResolver, bf5Var));
        this.g = iw4.a;
        ez3.N(ez3.J(new ck5(((bv6) gl7Var).A0, new uk7(this, null), 5), n3aVar.a()), n1g.M(contextScopeA, ku3Var));
    }

    public final List a(String str) {
        hw4 hw4Var = hw4.a;
        if (str == null) {
            return hw4Var;
        }
        if (str.equals("SELECTED_MEDIA_ALBUM")) {
            pwc pwcVar = this.f;
            pwcVar.getClass();
            ArrayList arrayList = new ArrayList();
            Iterator it = pwcVar.a.iterator();
            while (it.hasNext()) {
                rwc rwcVar = (rwc) it.next();
                if (rwcVar.f) {
                    arrayList.add(rwcVar.a);
                }
            }
            return arrayList;
        }
        o46 o46Var = (o46) this.g.get(str);
        if (o46Var == null) {
            return hw4Var;
        }
        List listC = ((bv6) this.c).c(o46Var.a);
        ArrayList arrayList2 = new ArrayList(q23.H(listC, 10));
        Iterator it2 = listC.iterator();
        while (it2.hasNext()) {
            arrayList2.add(kjd.N((yk7) it2.next()));
        }
        return arrayList2;
    }
}
