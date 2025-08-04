package defpackage;

import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes.dex */
public final class cld extends r6c {
    public boolean a = false;
    public final /* synthetic */ e04 b;

    public cld(e04 e04Var) {
        this.b = e04Var;
    }

    @Override // defpackage.r6c
    public final void a(RecyclerView recyclerView, int i) {
        if (i == 0 && this.a) {
            this.a = false;
            this.b.o();
        }
    }

    @Override // defpackage.r6c
    public final void b(RecyclerView recyclerView, int i, int i2) {
        if (i == 0 && i2 == 0) {
            return;
        }
        this.a = true;
    }
}
