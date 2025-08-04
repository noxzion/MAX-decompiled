package defpackage;

import android.net.Uri;

/* loaded from: classes2.dex */
public final class oz extends cl7 {
    public j8e Y;

    @Override // defpackage.cl7
    public final void a() {
        super.a();
        j8e j8eVar = this.Y;
        if (j8eVar != null) {
            tic.b((c97) j8eVar.o);
        }
        this.Y = null;
    }

    @Override // defpackage.cl7
    public final void c() {
        Uri uri;
        pwc pwcVar = this.b;
        tk7 tk7Var = this.X;
        kpa kpaVarE = pwcVar.e(tk7Var);
        if (kpaVarE == null) {
            uri = Uri.parse(tk7Var.o);
        } else {
            uri = kpaVarE.Y;
            if (uri == null && (uri = kpaVarE.b) == null && (uri = kpaVarE.a) == null) {
                uri = Uri.parse(tk7Var.o);
            }
        }
        this.a.O(tk7Var, uri, 0, kpaVarE != null ? kpaVarE.X : null);
    }
}
