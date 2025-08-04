package defpackage;

import androidx.recyclerview.widget.LinearLayoutManager;
import one.me.calllist.ui.page.CallHistoryPageScreen;
import one.me.sdk.lists.widgets.EndlessRecyclerView2;

/* loaded from: classes.dex */
public final /* synthetic */ class q61 implements s16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ CallHistoryPageScreen b;

    public /* synthetic */ q61(CallHistoryPageScreen callHistoryPageScreen, int i) {
        this.a = i;
        this.b = callHistoryPageScreen;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        int i = 5;
        int i2 = 0;
        CallHistoryPageScreen callHistoryPageScreen = this.b;
        switch (this.a) {
            case 0:
                kk9 kk9Var = CallHistoryPageScreen.y0;
                return new w61(callHistoryPageScreen.requireActivity().getApplicationContext(), callHistoryPageScreen.l0(), (we1) callHistoryPageScreen.c.getValue());
            case 1:
                kk9 kk9Var2 = CallHistoryPageScreen.y0;
                return new we1(new r7e(new q61(callHistoryPageScreen, i)), new jrf(callHistoryPageScreen, 0));
            case 2:
                kk9 kk9Var3 = CallHistoryPageScreen.y0;
                if (callHistoryPageScreen.l0() != g71.o) {
                    return null;
                }
                p4a p4aVar = new p4a(callHistoryPageScreen.getContext(), null);
                p4aVar.setVisibility(8);
                p4aVar.setId(sob.call_history_page_empty);
                p4aVar.setIcon(phc.f0);
                p4aVar.setTitle(new hge(ctb.call_history_missed_calls_empty_state_title));
                return p4aVar;
            case 3:
                kk9 kk9Var4 = CallHistoryPageScreen.y0;
                EndlessRecyclerView2 endlessRecyclerView2 = new EndlessRecyclerView2(callHistoryPageScreen.getContext(), null, 6);
                endlessRecyclerView2.setId(sob.call_history_list);
                endlessRecyclerView2.getContext();
                endlessRecyclerView2.setLayoutManager(new LinearLayoutManager());
                endlessRecyclerView2.setAdapter((o61) callHistoryPageScreen.Z.getValue());
                callHistoryPageScreen.o = gp0.l(endlessRecyclerView2);
                p4a p4aVar2 = (p4a) callHistoryPageScreen.X.getValue();
                if (p4aVar2 != null) {
                    endlessRecyclerView2.setEmptyView(p4aVar2);
                }
                endlessRecyclerView2.setPager(new t61(callHistoryPageScreen, i2));
                endlessRecyclerView2.setIgnoreRefreshingFlagsForScrollEvent(true);
                endlessRecyclerView2.setThreshold(10);
                endlessRecyclerView2.setClipToPadding(false);
                float f = 0;
                float f2 = 10;
                endlessRecyclerView2.setPadding(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(f * dh4.c().getDisplayMetrics().density), a24.X(f2 * dh4.c().getDisplayMetrics().density));
                return endlessRecyclerView2;
            case 4:
                kk9 kk9Var5 = CallHistoryPageScreen.y0;
                return new o61(new mod(5, callHistoryPageScreen), nqc.a.p().b());
            default:
                kk9 kk9Var6 = CallHistoryPageScreen.y0;
                return callHistoryPageScreen.getRouter();
        }
    }
}
