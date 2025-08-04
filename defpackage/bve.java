package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import scout.exception.IllegalOverridesException;
import scout.exception.ScopeInitializationException;

/* loaded from: classes2.dex */
public class bve {
    public final String a;
    public final jk9 b = oyb.h;
    public final ArrayList c = new ArrayList();
    public final HashMap d = new HashMap();
    public final HashMap e = new HashMap();
    public final HashMap f = new HashMap();
    public final HashSet g = new HashSet();
    public final ArrayList h = new ArrayList();

    public bve(String str) {
        this.a = str;
    }

    public hnc a() {
        jk9 jk9Var = this.b;
        String str = this.a;
        if (jk9Var != null) {
            try {
                if (hr1.b(2, 2) >= 0) {
                    jk9.j(jk9Var, "Start initialization of scope \"" + str + '\"');
                }
            } catch (Exception e) {
                throw new ScopeInitializationException(str, e);
            }
        }
        ArrayList arrayList = this.h;
        if (!arrayList.isEmpty()) {
            throw new IllegalOverridesException(str, arrayList);
        }
        hnc hncVar = new hnc(this.a, this.c, this.d, this.e, this.f, this.g);
        if (jk9Var != null) {
            if (hr1.b(2, 2) >= 0) {
                jk9.j(jk9Var, "Finish initialization of \"" + str + '\"');
            }
        }
        return hncVar;
    }

    public /* bridge */ void b(Class cls, wy6 wy6Var) {
        c(cls, wy6Var);
    }

    public void c(Class cls, wy6 wy6Var) {
        HashMap map = this.e;
        Object arrayList = map.get(cls);
        if (arrayList == null) {
            arrayList = new ArrayList();
            map.put(cls, arrayList);
        }
        ((List) arrayList).add(wy6Var);
    }

    public /* bridge */ void d(Class cls, wy6 wy6Var) {
        e(cls, wy6Var);
    }

    public void e(Class cls, wy6 wy6Var) {
        if (this.d.put(cls, wy6Var) != null) {
            this.h.add(cls);
        }
    }
}
