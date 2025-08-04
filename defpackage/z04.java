package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes2.dex */
public final class z04 extends ig7 {
    @Override // defpackage.f6c
    public final long k(int i) {
        return ((v04) C(i)).a;
    }

    @Override // defpackage.f6c
    public final void r(b7c b7cVar, int i) {
        ((y04) b7cVar).J0.setText(((v04) C(i)).X);
    }

    @Override // defpackage.f6c
    public final b7c t(ViewGroup viewGroup, int i) {
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(qrb.day_item, viewGroup, false);
        viewInflate.setPivotX(0.0f);
        return new y04(viewInflate);
    }
}
