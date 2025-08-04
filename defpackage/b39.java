package defpackage;

import android.content.Context;
import com.google.android.datatransport.cct.CctBackendFactory;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class b39 {
    public final b2b a;
    public final ew3 b;
    public final HashMap c;

    public b39(Context context, ew3 ew3Var) {
        b2b b2bVar = new b2b(context);
        this.c = new HashMap();
        this.a = b2bVar;
        this.b = ew3Var;
    }

    public final synchronized qre a(String str) {
        if (this.c.containsKey(str)) {
            return (qre) this.c.get(str);
        }
        CctBackendFactory cctBackendFactoryW = this.a.w(str);
        if (cctBackendFactoryW == null) {
            return null;
        }
        ew3 ew3Var = this.b;
        qre qreVarCreate = cctBackendFactoryW.create(new a90(ew3Var.a, ew3Var.b, ew3Var.c, str));
        this.c.put(str, qreVarCreate);
        return qreVarCreate;
    }
}
