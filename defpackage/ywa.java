package defpackage;

import android.content.Context;
import android.net.Uri;
import com.facebook.fresco.ui.common.ImagePerfDataListener;
import java.util.Set;

/* loaded from: classes.dex */
public final class ywa extends n0 {
    public final fr6 p;
    public final kv2 q;
    public ImagePerfDataListener r;

    public ywa(Context context, kv2 kv2Var, fr6 fr6Var, Set set, Set set2) {
        super(context, set, set2);
        this.p = fr6Var;
        this.q = kv2Var;
    }

    public final void c(Uri uri) {
        if (uri == null) {
            this.e = null;
            return;
        }
        ur6 ur6VarD = ur6.d(uri);
        ur6VarD.e = rfc.c;
        this.e = ur6VarD.a();
    }
}
