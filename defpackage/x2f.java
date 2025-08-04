package defpackage;

import android.util.LruCache;

/* loaded from: classes2.dex */
public final class x2f {
    public static final LruCache a = new LruCache(1000);

    public static v2f a(String str) {
        LruCache lruCache = a;
        w2f w2fVar = (w2f) lruCache.get(str);
        if (w2fVar == null) {
            return null;
        }
        if (w2fVar.b + 3600000 > System.currentTimeMillis()) {
            return w2fVar.a;
        }
        lruCache.remove(str);
        return null;
    }
}
