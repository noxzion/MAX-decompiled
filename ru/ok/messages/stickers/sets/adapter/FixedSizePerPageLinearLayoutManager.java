package ru.ok.messages.stickers.sets.adapter;

import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import defpackage.n6c;

/* loaded from: classes2.dex */
public class FixedSizePerPageLinearLayoutManager extends LinearLayoutManager {
    @Override // androidx.recyclerview.widget.a
    public final boolean g(n6c n6cVar) {
        if (n6cVar != null) {
            return ((ViewGroup.MarginLayoutParams) n6cVar).width == Math.round(((float) (this.p == 0 ? this.n : this.o)) / ((float) 0));
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.a
    public final n6c s() {
        n6c n6cVarS = super.s();
        int iRound = Math.round((this.p == 0 ? this.n : this.o) / 0);
        if (this.p == 0) {
            ((ViewGroup.MarginLayoutParams) n6cVarS).width = iRound;
        } else {
            ((ViewGroup.MarginLayoutParams) n6cVarS).height = iRound;
        }
        return n6cVarS;
    }

    @Override // androidx.recyclerview.widget.a
    public final n6c u(ViewGroup.LayoutParams layoutParams) {
        n6c n6cVarU = super.u(layoutParams);
        int iRound = Math.round((this.p == 0 ? this.n : this.o) / 0);
        if (this.p == 0) {
            ((ViewGroup.MarginLayoutParams) n6cVarU).width = iRound;
        } else {
            ((ViewGroup.MarginLayoutParams) n6cVarU).height = iRound;
        }
        return n6cVarU;
    }
}
