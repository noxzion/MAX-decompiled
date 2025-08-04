package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;

/* loaded from: classes.dex */
public interface qz3 extends jz3 {
    long G(yz3 yz3Var);

    void H(cqe cqeVar);

    default Map a() {
        return Collections.emptyMap();
    }

    void close();

    Uri getUri();
}
