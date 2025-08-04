package defpackage;

import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes2.dex */
public final /* synthetic */ class oyd implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ ryd b;

    public /* synthetic */ oyd(ryd rydVar, int i) {
        this.a = i;
        this.b = rydVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                RecyclerView recyclerView = this.b.X;
                if (!recyclerView.Z()) {
                    recyclerView.Y();
                    break;
                }
                break;
            default:
                this.b.z0.set(true);
                break;
        }
    }
}
