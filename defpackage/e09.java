package defpackage;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import one.me.messages.list.ui.MessagesListWidget;

/* loaded from: classes2.dex */
public final class e09 extends r6c {
    public final int a = a24.X(80 * dh4.c().getDisplayMetrics().density);
    public Boolean b;
    public boolean c;
    public final /* synthetic */ MessagesListWidget d;

    public e09(MessagesListWidget messagesListWidget) {
        this.d = messagesListWidget;
    }

    @Override // defpackage.r6c
    public final void a(RecyclerView recyclerView, int i) {
        this.c = i != 0;
    }

    @Override // defpackage.r6c
    public final void b(RecyclerView recyclerView, int i, int i2) {
        grd grdVar;
        Object value;
        f6c adapter;
        grd grdVar2;
        Object value2;
        int iComputeVerticalScrollOffset = recyclerView.computeVerticalScrollOffset();
        int iComputeVerticalScrollRange = recyclerView.computeVerticalScrollRange();
        int iComputeVerticalScrollExtent = recyclerView.computeVerticalScrollExtent();
        int height = recyclerView.getHeight();
        int i3 = this.a;
        if (iComputeVerticalScrollRange < height + i3) {
            return;
        }
        LinearLayoutManager linearLayoutManagerQ = gp0.q(recyclerView);
        MessagesListWidget messagesListWidget = this.d;
        if (linearLayoutManagerQ != null && (adapter = recyclerView.getAdapter()) != null) {
            int iJ = adapter.j();
            Integer numValueOf = Integer.valueOf(iJ);
            if (iJ <= 0) {
                numValueOf = null;
            }
            if (numValueOf != null && linearLayoutManagerQ.r(numValueOf.intValue() - 1) != null && iComputeVerticalScrollRange - (iComputeVerticalScrollOffset + iComputeVerticalScrollExtent) < i3) {
                Boolean bool = this.b;
                if (bool == null || bool.equals(Boolean.TRUE)) {
                    k77[] k77VarArr = MessagesListWidget.b1;
                    zz8 zz8VarT0 = messagesListWidget.t0();
                    do {
                        grdVar2 = zz8VarT0.v1;
                        value2 = grdVar2.getValue();
                    } while (!grdVar2.b(value2, jpc.a((jpc) value2, 0, false, false, null, 13)));
                    this.b = Boolean.FALSE;
                    return;
                }
                return;
            }
        }
        Boolean bool2 = this.b;
        if (bool2 == null || bool2.equals(Boolean.FALSE)) {
            k77[] k77VarArr2 = MessagesListWidget.b1;
            zz8 zz8VarT02 = messagesListWidget.t0();
            do {
                grdVar = zz8VarT02.v1;
                value = grdVar.getValue();
            } while (!grdVar.b(value, jpc.a((jpc) value, 0, true, false, null, 13)));
            this.b = Boolean.TRUE;
        }
    }
}
