package defpackage;

import android.widget.EdgeEffect;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes2.dex */
public final class uha extends j6c {
    public final int a;
    public final float b = 0.5f;
    public final float c = 0.5f;

    public uha(int i) {
        this.a = i;
    }

    @Override // defpackage.j6c
    public final EdgeEffect a(RecyclerView recyclerView, int i) {
        return new tha(i, this, recyclerView, recyclerView.getContext());
    }
}
