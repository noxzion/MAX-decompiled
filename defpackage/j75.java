package defpackage;

import android.net.Uri;
import java.util.Map;

/* loaded from: classes.dex */
public interface j75 {
    d75[] a();

    default d75[] b(Uri uri, Map map) {
        return a();
    }
}
