package defpackage;

import java.net.HttpCookie;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.apache.http.cookie.SM;

/* loaded from: classes2.dex */
public final class it3 {
    public static final xhd a = new xhd();

    public static void a(ds dsVar) {
        Object next;
        List list;
        ArrayList arrayList = new ArrayList();
        Iterator it = dsVar.iterator();
        while (true) {
            u1 u1Var = (u1) it;
            if (!u1Var.hasNext()) {
                break;
            }
            Object next2 = u1Var.next();
            if (SM.SET_COOKIE.equals(((hm6) next2).a)) {
                arrayList.add(next2);
            }
        }
        ArrayList arrayList2 = new ArrayList(q23.H(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            try {
                list = HttpCookie.parse(((hm6) it2.next()).b);
            } catch (Exception unused) {
                list = hw4.a;
            }
            arrayList2.add(list);
        }
        ArrayList arrayListI = q23.I(arrayList2);
        ArrayList arrayList3 = new ArrayList(q23.H(arrayListI, 10));
        Iterator it3 = arrayListI.iterator();
        while (it3.hasNext()) {
            HttpCookie httpCookie = (HttpCookie) it3.next();
            httpCookie.toString();
            arrayList3.add(httpCookie);
        }
        Iterator it4 = arrayList3.iterator();
        while (true) {
            if (!it4.hasNext()) {
                next = null;
                break;
            } else {
                next = it4.next();
                if ("vdt".equals(((HttpCookie) next).getName())) {
                    break;
                }
            }
        }
        HttpCookie httpCookie2 = (HttpCookie) next;
        if (httpCookie2 != null) {
            httpCookie2.getName();
            httpCookie2.getValue();
        }
    }
}
