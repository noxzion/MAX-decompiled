package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;

/* loaded from: classes.dex */
public interface oz3 extends iz3 {
    long N(xz3 xz3Var);

    void O(bqe bqeVar);

    default Map a() {
        return Collections.emptyMap();
    }

    void close();

    Uri getUri();
}
