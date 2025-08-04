package defpackage;

import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes2.dex */
public final class i27 extends n27 {
    public final i26 Y;
    public final u16 Z;

    public i27(bk bkVar, wwd wwdVar) {
        super(3, 0);
        this.Y = bkVar;
        this.Z = wwdVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.n27
    public final void a(RecyclerView recyclerView, b7c b7cVar) {
        super.a(recyclerView, b7cVar);
        if (b7cVar instanceof tm4) {
            ((dud) ((tm4) b7cVar)).a.animate().translationZ(0.0f);
            this.Z.invoke(b7cVar);
        }
    }

    @Override // defpackage.n27
    public final boolean i(b7c b7cVar, b7c b7cVar2) {
        this.Y.invoke(Integer.valueOf(b7cVar.g()), Integer.valueOf(b7cVar2.g()));
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.n27
    public final void j(b7c b7cVar, int i) {
        if (i == 0 || !(b7cVar instanceof tm4)) {
            return;
        }
        ((dud) ((tm4) b7cVar)).a.animate().translationZ(dh4.c().getDisplayMetrics().density * 20.0f);
    }
}
