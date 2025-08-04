package defpackage;

import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes2.dex */
public final class l16 {
    public final ConcurrentHashMap a;

    public /* synthetic */ l16(ConcurrentHashMap concurrentHashMap) {
        this.a = concurrentHashMap;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof l16) {
            return hhd.f(this.a, ((l16) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "FtsCache(titles=" + this.a + ")";
    }
}
