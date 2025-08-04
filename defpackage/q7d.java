package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.BitSet;

/* loaded from: classes2.dex */
public final class q7d extends chd {
    public f7d J0;

    @Override // defpackage.chd
    public final void A(pg7 pg7Var) {
        ((n7d) this.a).setModelItem((e7d) pg7Var);
    }

    @Override // defpackage.chd
    public final void D() {
        this.J0 = null;
    }

    @Override // defpackage.chd
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public final void B(e7d e7dVar, Object obj) {
        c7d c7dVar = obj instanceof c7d ? (c7d) obj : null;
        View view = this.a;
        if (c7dVar == null) {
            ((n7d) view).setModelItem(e7dVar);
            return;
        }
        BitSet bitSet = (BitSet) c7dVar.b;
        bitSet.get(0);
        if (bitSet.get(1)) {
            ((n7d) view).setTitle(e7dVar.getTitle());
        }
        if (bitSet.get(2)) {
            ((n7d) view).setType(e7dVar.getType());
        }
        if (bitSet.get(3)) {
            ((n7d) view).setDescription(e7dVar.c());
        }
        if (bitSet.get(4)) {
            Integer numB = e7dVar.b();
            if (numB != null) {
                ((n7d) view).setStartIcon(numB.intValue());
            } else {
                ((n7d) view).setStartIcon((Drawable) null);
            }
        }
        if (bitSet.get(5)) {
            n7d n7dVar = (n7d) view;
            n7dVar.setOnSwitchListener(null);
            n7dVar.setEndView(e7dVar.f());
            if (e7dVar.f() instanceof z6d) {
                n7dVar.setOnSwitchCheckedListener(new bk(14, this));
            }
        }
        if (bitSet.get(6)) {
            ((n7d) view).setCounter(e7dVar.d());
        }
        if (bitSet.get(7)) {
            ((n7d) view).setUpperText(e7dVar.e());
        }
        if (bitSet.get(8)) {
            ((n7d) view).setStartIconPadding(e7dVar.q());
        }
    }
}
