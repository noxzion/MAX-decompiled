package defpackage;

import android.net.Uri;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class hac extends jac {
    public final String Y;
    public final mxb Z;
    public final ea6 w0;

    public hac(long j, vu5 vu5Var, List list, tuc tucVar, ArrayList arrayList) {
        super(vu5Var, list, tucVar, arrayList);
        Uri.parse(((gj0) list.get(0)).a);
        long j2 = tucVar.e;
        mxb mxbVar = j2 <= 0 ? null : new mxb(tucVar.d, null, j2);
        this.Z = mxbVar;
        this.Y = null;
        this.w0 = mxbVar == null ? new ea6(27, new mxb(0L, null, -1L)) : null;
    }

    @Override // defpackage.jac
    public final String a() {
        return this.Y;
    }

    @Override // defpackage.jac
    public final vy3 c() {
        return this.w0;
    }

    @Override // defpackage.jac
    public final mxb d() {
        return this.Z;
    }
}
