package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import one.me.folders.list.FoldersListScreen;

/* loaded from: classes.dex */
public final class j27 extends n27 {
    public final h27 Y;

    public j27(h27 h27Var) {
        super(3, 0);
        this.Y = h27Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.n27
    public final void a(RecyclerView recyclerView, b7c b7cVar) {
        super.a(recyclerView, b7cVar);
        if (b7cVar instanceof p27) {
            zye zyeVar = (zye) ((p27) b7cVar);
            ((yye) zyeVar.a).animate().translationZ(0.0f);
            za6 za6Var = zyeVar.J0;
            if (za6Var != null) {
                os5 os5VarL0 = ((FoldersListScreen) za6Var.a).l0();
                int iG = zyeVar.g() - 1;
                String str = os5VarL0.w0;
                if (str == null || str.length() == 0) {
                    return;
                }
                xs7.E(os5VarL0.a, ((n3a) os5VarL0.c).c().getImmediate(), null, new ns5(os5VarL0, str, iG, null), 2);
                os5VarL0.w0 = null;
            }
        }
    }

    @Override // defpackage.n27
    public final boolean i(b7c b7cVar, b7c b7cVar2) {
        this.Y.V(b7cVar.h(), b7cVar2.h());
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.n27
    public final void j(b7c b7cVar, int i) {
        if (i == 0 || !(b7cVar instanceof p27)) {
            return;
        }
        ((yye) ((zye) ((p27) b7cVar)).a).animate().translationZ(dh4.c().getDisplayMetrics().density * 20.0f);
    }
}
