package defpackage;

import android.net.Uri;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class iac extends kac {
    public final String Y;
    public final nxb Z;
    public final za6 w0;

    public iac(long j, xu5 xu5Var, List list, uuc uucVar, ArrayList arrayList) {
        super(xu5Var, list, uucVar, arrayList);
        Uri.parse(((hj0) list.get(0)).a);
        long j2 = uucVar.e;
        nxb nxbVar = j2 <= 0 ? null : new nxb(uucVar.d, null, j2);
        this.Z = nxbVar;
        this.Y = null;
        this.w0 = nxbVar == null ? new za6(new nxb(0L, null, -1L)) : null;
    }

    @Override // defpackage.kac
    public final String a() {
        return this.Y;
    }

    @Override // defpackage.kac
    public final wy3 c() {
        return this.w0;
    }

    @Override // defpackage.kac
    public final nxb d() {
        return this.Z;
    }
}
