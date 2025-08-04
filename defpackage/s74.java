package defpackage;

import android.net.Uri;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.apache.http.protocol.HTTP;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public final class s74 implements j75 {
    public static final int[] a = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 14};
    public static final afc b = new afc(15);

    public static void c(ArrayList arrayList, int i) {
        Constructor constructor;
        d75 d75Var = null;
        switch (i) {
            case 0:
                arrayList.add(new r3());
                return;
            case 1:
                arrayList.add(new v3());
                return;
            case 2:
                arrayList.add(new ec());
                return;
            case 3:
                arrayList.add(new zc());
                return;
            case 4:
                afc afcVar = b;
                synchronized (((AtomicBoolean) afcVar.a)) {
                    if (((AtomicBoolean) afcVar.a).get()) {
                        constructor = (Constructor) afcVar.b;
                    } else {
                        try {
                            if (Boolean.TRUE.equals(Class.forName("com.google.android.exoplayer2.ext.flac.FlacLibrary").getMethod("isAvailable", null).invoke(null, null))) {
                                afcVar.b = Class.forName("com.google.android.exoplayer2.ext.flac.FlacExtractor").asSubclass(d75.class).getConstructor(Integer.TYPE);
                            }
                        } catch (ClassNotFoundException unused) {
                        } catch (Exception e) {
                            throw new RuntimeException("Error instantiating FLAC extension", e);
                        }
                        ((AtomicBoolean) afcVar.a).set(true);
                        constructor = (Constructor) afcVar.b;
                    }
                }
                if (constructor != null) {
                    try {
                        d75Var = (d75) constructor.newInstance(0);
                    } catch (Exception e2) {
                        throw new IllegalStateException("Unexpected error creating FLAC extractor", e2);
                    }
                }
                if (d75Var != null) {
                    arrayList.add(d75Var);
                    return;
                } else {
                    arrayList.add(new oi5());
                    return;
                }
            case 5:
                arrayList.add(new to5());
                return;
            case 6:
                arrayList.add(new xw7(0));
                return;
            case 7:
                arrayList.add(new l79());
                return;
            case 8:
                arrayList.add(new my5(0, null, Collections.emptyList(), null));
                arrayList.add(new p79());
                return;
            case 9:
                arrayList.add(new fw9());
                return;
            case 10:
                arrayList.add(new uib());
                return;
            case 11:
                arrayList.add(new lse());
                return;
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                arrayList.add(new uef());
                return;
            case 13:
            default:
                return;
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                arrayList.add(new x47());
                return;
        }
    }

    @Override // defpackage.j75
    public final synchronized d75[] a() {
        return b(Uri.EMPTY, new HashMap());
    }

    @Override // defpackage.j75
    public final synchronized d75[] b(Uri uri, Map map) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList(14);
            List list = (List) map.get(HTTP.CONTENT_TYPE);
            int iJ = hwf.j((list == null || list.isEmpty()) ? null : (String) list.get(0));
            if (iJ != -1) {
                c(arrayList, iJ);
            }
            int iK = hwf.k(uri);
            if (iK != -1 && iK != iJ) {
                c(arrayList, iK);
            }
            int[] iArr = a;
            for (int i = 0; i < 14; i++) {
                int i2 = iArr[i];
                if (i2 != iJ && i2 != iK) {
                    c(arrayList, i2);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return (d75[]) arrayList.toArray(new d75[arrayList.size()]);
    }
}
