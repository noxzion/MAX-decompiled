package defpackage;

import android.util.LruCache;

/* loaded from: classes2.dex */
public final class nhe {
    public static final LruCache a = new LruCache(5);

    public static void a(ud0 ud0Var, rhe rheVar) {
        if (ud0Var == null) {
            return;
        }
        udd.q("ThemeBackgroundCache", "Save theme " + ud0Var + " to cache.");
        a.put(ud0Var, rheVar);
    }
}
