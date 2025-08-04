package defpackage;

import android.net.Uri;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class da7 implements kv0 {
    public final LinkedHashMap a;

    public da7(Map map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(ju7.S(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            linkedHashMap.put(entry.getKey(), new ca7(((Number) entry.getValue()).longValue()));
        }
        this.a = linkedHashMap;
    }

    public static m68 e(String str) {
        Integer numG;
        Uri uri = Uri.parse(str);
        m68.a.getClass();
        String queryParameter = uri.getQueryParameter("MediaItemType");
        return ns7.c((queryParameter == null || (numG = o0e.G(queryParameter)) == null) ? -1 : numG.intValue());
    }

    @Override // defpackage.kv0
    public final void a(av0 av0Var, wv0 wv0Var) {
        ca7 ca7Var = (ca7) this.a.get(e(wv0Var.a));
        if (ca7Var != null) {
            ca7Var.a(av0Var, wv0Var);
        }
    }

    @Override // defpackage.kv0
    public final void b(av0 av0Var, wv0 wv0Var) {
        ca7 ca7Var = (ca7) this.a.get(e(wv0Var.a));
        if (ca7Var != null) {
            ca7Var.b(av0Var, wv0Var);
        }
    }

    @Override // defpackage.kv0
    public final void c(av0 av0Var, String str, long j, long j2) {
        ca7 ca7Var = (ca7) this.a.get(e(str));
        if (ca7Var != null) {
            ca7Var.c(av0Var, str, j, j2);
        }
    }

    @Override // defpackage.kv0
    public final void d(av0 av0Var, wv0 wv0Var, pgd pgdVar) {
        a(av0Var, wv0Var);
        b(av0Var, pgdVar);
    }
}
