package defpackage;

import android.view.LayoutInflater;
import android.view.ViewGroup;

/* loaded from: classes2.dex */
public final class bje extends ig7 {
    public bje() {
        super(w04.m);
        A(true);
    }

    @Override // defpackage.f6c
    public final long k(int i) {
        return ((zie) C(i)).a;
    }

    @Override // defpackage.f6c
    public final void r(b7c b7cVar, int i) {
        ((aje) b7cVar).J0.setText(((zie) C(i)).b);
    }

    @Override // defpackage.f6c
    public final b7c t(ViewGroup viewGroup, int i) {
        return new aje(LayoutInflater.from(viewGroup.getContext()).inflate(qrb.number_item, viewGroup, false));
    }
}
