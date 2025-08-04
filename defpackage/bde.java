package defpackage;

import java.util.HashMap;
import java.util.concurrent.ThreadFactory;

/* loaded from: classes2.dex */
public final class bde implements cde {
    public final cde a;
    public final HashMap b = new HashMap();

    public bde(cde cdeVar) {
        this.a = cdeVar;
    }

    @Override // defpackage.cde
    public final ThreadFactory a(String str) {
        HashMap map = this.b;
        ThreadFactory threadFactory = (ThreadFactory) map.get(str);
        if (threadFactory != null) {
            return threadFactory;
        }
        ThreadFactory threadFactoryA = this.a.a(str);
        map.put(str, threadFactoryA);
        return threadFactoryA;
    }
}
