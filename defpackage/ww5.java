package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final class ww5 implements sac {
    public final ArrayList a;

    public ww5(Set set) {
        if (set == null) {
            this.a = new ArrayList();
            return;
        }
        ArrayList arrayList = new ArrayList(set.size());
        this.a = arrayList;
        for (Object obj : set) {
            if (obj != null) {
                arrayList.add(obj);
            }
        }
    }

    @Override // defpackage.c5b
    public final void a(z4b z4bVar, String str, Map map) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            try {
                ((sac) it.next()).a(z4bVar, str, map);
            } catch (Exception e) {
                m75.c("ForwardingRequestListener2", "InternalListener exception in onProducerFinishWithSuccess", e);
            }
        }
    }

    @Override // defpackage.c5b
    public final void b(z4b z4bVar) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            try {
                ((sac) it.next()).b(z4bVar);
            } catch (Exception e) {
                m75.c("ForwardingRequestListener2", "InternalListener exception in onIntermediateChunkStart", e);
            }
        }
    }

    @Override // defpackage.sac
    public final void c(z4b z4bVar) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            try {
                ((sac) it.next()).c(z4bVar);
            } catch (Exception e) {
                m75.c("ForwardingRequestListener2", "InternalListener exception in onRequestStart", e);
            }
        }
    }

    @Override // defpackage.c5b
    public final void d(z4b z4bVar, String str, Throwable th, Map map) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            try {
                ((sac) it.next()).d(z4bVar, str, th, map);
            } catch (Exception e) {
                m75.c("ForwardingRequestListener2", "InternalListener exception in onProducerFinishWithFailure", e);
            }
        }
    }

    @Override // defpackage.c5b
    public final void e(z4b z4bVar, String str, boolean z) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            try {
                ((sac) it.next()).e(z4bVar, str, z);
            } catch (Exception e) {
                m75.c("ForwardingRequestListener2", "InternalListener exception in onProducerFinishWithSuccess", e);
            }
        }
    }

    @Override // defpackage.sac
    public final void f(z4b z4bVar, Throwable th) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            try {
                ((sac) it.next()).f(z4bVar, th);
            } catch (Exception e) {
                m75.c("ForwardingRequestListener2", "InternalListener exception in onRequestFailure", e);
            }
        }
    }

    @Override // defpackage.sac
    public final void g(z4b z4bVar) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            try {
                ((sac) it.next()).g(z4bVar);
            } catch (Exception e) {
                m75.c("ForwardingRequestListener2", "InternalListener exception in onRequestSuccess", e);
            }
        }
    }

    @Override // defpackage.sac
    public final void h(z4b z4bVar) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            try {
                ((sac) it.next()).h(z4bVar);
            } catch (Exception e) {
                m75.c("ForwardingRequestListener2", "InternalListener exception in onRequestCancellation", e);
            }
        }
    }

    @Override // defpackage.c5b
    public final boolean i(z4b z4bVar, String str) {
        ArrayList arrayList = this.a;
        if ((arrayList instanceof Collection) && arrayList.isEmpty()) {
            return false;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (((sac) it.next()).i(z4bVar, str)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.c5b
    public final void j(z4b z4bVar, String str) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            try {
                ((sac) it.next()).j(z4bVar, str);
            } catch (Exception e) {
                m75.c("ForwardingRequestListener2", "InternalListener exception in onProducerStart", e);
            }
        }
    }

    @Override // defpackage.c5b
    public final void k(z4b z4bVar, String str) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            try {
                ((sac) it.next()).k(z4bVar, str);
            } catch (Exception e) {
                m75.c("ForwardingRequestListener2", "InternalListener exception in onProducerFinishWithCancellation", e);
            }
        }
    }
}
