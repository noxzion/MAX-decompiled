package defpackage;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import kotlin.coroutines.Continuation;
import one.me.calls.ui.ui.call.panels.CallEventsWidget;

/* loaded from: classes.dex */
public final class v41 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ CallEventsWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v41(Continuation continuation, CallEventsWidget callEventsWidget) {
        super(2, continuation);
        this.Y = callEventsWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        v41 v41Var = (v41) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        v41Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        v41 v41Var = new v41(continuation, this.Y);
        v41Var.X = obj;
        return v41Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        f6c adapter;
        wx3.H(obj);
        List list = (List) this.X;
        CallEventsWidget callEventsWidget = this.Y;
        u41 u41Var = callEventsWidget.o;
        int size = list.size();
        RecyclerView recyclerView = u41Var.a;
        if (recyclerView != null && (adapter = recyclerView.getAdapter()) != null && adapter.j() > size) {
            int height = recyclerView.getHeight();
            RecyclerView recyclerView2 = u41Var.a;
            if (recyclerView2 != null) {
                ViewGroup.LayoutParams layoutParams = recyclerView2.getLayoutParams();
                if (layoutParams == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                }
                layoutParams.height = height;
                recyclerView2.setLayoutParams(layoutParams);
            }
        }
        callEventsWidget.a.E(list);
        return jue.a;
    }
}
