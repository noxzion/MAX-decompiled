package defpackage;

import android.hardware.camera2.params.DynamicRangeProfiles;
import android.support.v4.media.session.PlaybackStateCompat;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class ar4 {
    public static final HashMap a;
    public static final HashMap b;

    static {
        zq4 zq4Var;
        HashMap map = new HashMap();
        a = map;
        HashMap map2 = new HashMap();
        b = map2;
        zq4 zq4Var2 = zq4.d;
        map.put(1L, zq4Var2);
        map2.put(zq4Var2, Collections.singletonList(1L));
        map.put(2L, zq4.e);
        map2.put((zq4) map.get(2L), Collections.singletonList(2L));
        zq4 zq4Var3 = zq4.f;
        map.put(4L, zq4Var3);
        map2.put(zq4Var3, Collections.singletonList(4L));
        zq4 zq4Var4 = zq4.g;
        map.put(8L, zq4Var4);
        map2.put(zq4Var4, Collections.singletonList(8L));
        List listAsList = Arrays.asList(64L, 128L, 16L, 32L);
        Iterator it = listAsList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            zq4Var = zq4.h;
            if (!zHasNext) {
                break;
            }
            a.put((Long) it.next(), zq4Var);
        }
        b.put(zq4Var, listAsList);
        List listAsList2 = Arrays.asList(Long.valueOf(PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID), Long.valueOf(PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH), 256L, 512L);
        Iterator it2 = listAsList2.iterator();
        while (true) {
            boolean zHasNext2 = it2.hasNext();
            zq4 zq4Var5 = zq4.i;
            if (!zHasNext2) {
                b.put(zq4Var5, listAsList2);
                return;
            } else {
                a.put((Long) it2.next(), zq4Var5);
            }
        }
    }

    public static Long a(zq4 zq4Var, DynamicRangeProfiles dynamicRangeProfiles) {
        List<Long> list = (List) b.get(zq4Var);
        if (list == null) {
            return null;
        }
        Set supportedProfiles = dynamicRangeProfiles.getSupportedProfiles();
        for (Long l : list) {
            if (supportedProfiles.contains(l)) {
                return l;
            }
        }
        return null;
    }
}
