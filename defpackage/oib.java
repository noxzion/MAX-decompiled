package defpackage;

import java.util.List;

/* loaded from: classes2.dex */
public final class oib implements wzc {
    public final t97 a;
    public final t97 b;

    public oib(t97 t97Var, t97 t97Var2) {
        this.a = t97Var;
        this.b = t97Var2;
    }

    @Override // defpackage.wzc
    public final void a(String str, String str2) {
        udd.q("oib", "onProxyEnableChange: oldValue=" + str + ", newValue=" + str2);
        ((yae) this.a.getValue()).f(str2);
        if (str2 == null || str2.length() == 0) {
            return;
        }
        ((pv3) this.b.getValue()).b("proxy", str2);
    }

    @Override // defpackage.wzc
    public final void b(List list, List list2) {
        udd.q("oib", "onProxyDomainsChanged: oldValue=" + list + ", newValue=" + list2);
        yae yaeVar = (yae) this.a.getValue();
        synchronized (yaeVar) {
            yaeVar.g = list2;
        }
        if (!list2.isEmpty()) {
            ((pv3) this.b.getValue()).b("proxyDomains", o23.c0(list2, null, null, null, null, 63));
        }
    }
}
