package defpackage;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import one.me.keyboardmedia.emoji.KeyboardEmojiWidget;

/* loaded from: classes.dex */
public final class v77 extends gc6 {
    public final /* synthetic */ int c = 1;
    public final Object d;
    public final Object e;

    public v77(GridLayoutManager gridLayoutManager, f6c f6cVar) {
        this.d = gridLayoutManager;
        this.e = f6cVar;
    }

    @Override // defpackage.gc6
    public final int c(int i) {
        GridLayoutManager gridLayoutManagerP;
        int iL;
        switch (this.c) {
            case 0:
                KeyboardEmojiWidget keyboardEmojiWidget = (KeyboardEmojiWidget) this.d;
                if (i >= keyboardEmojiWidget.X.j() || keyboardEmojiWidget.X.l(i) != x5a.q || (gridLayoutManagerP = gp0.p((RecyclerView) this.e)) == null) {
                    return 1;
                }
                return gridLayoutManagerP.F;
            default:
                f6c f6cVar = (f6c) this.e;
                if (i >= f6cVar.j() || !((iL = f6cVar.l(i)) == gaa.k || iL == gaa.l || iL == x5a.r)) {
                    return 1;
                }
                return ((GridLayoutManager) this.d).F;
        }
    }

    public v77(KeyboardEmojiWidget keyboardEmojiWidget, RecyclerView recyclerView) {
        this.d = keyboardEmojiWidget;
        this.e = recyclerView;
    }
}
