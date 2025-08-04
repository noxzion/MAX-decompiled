package defpackage;

import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.lang.ref.WeakReference;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import one.me.messages.list.loader.MessageModel;
import one.me.messages.list.ui.MessagesListWidget;
import one.me.sdk.lists.widgets.EndlessRecyclerView2;

/* loaded from: classes2.dex */
public final /* synthetic */ class b09 implements u16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ MessagesListWidget b;

    public /* synthetic */ b09(MessagesListWidget messagesListWidget, int i) {
        this.a = i;
        this.b = messagesListWidget;
    }

    @Override // defpackage.u16
    public final Object invoke(Object obj) {
        int i = 4;
        ru3 ru3Var = ru3.b;
        int i2 = 1;
        Continuation continuation = null;
        jue jueVar = jue.a;
        MessagesListWidget messagesListWidget = this.b;
        switch (this.a) {
            case 0:
                u1f u1fVar = (u1f) obj;
                k77[] k77VarArr = MessagesListWidget.b1;
                zz8 zz8VarT0 = messagesListWidget.t0();
                zz8VarT0.getClass();
                zz8VarT0.q1.o1(zz8VarT0, zz8.I1[6], taf.n(zz8VarT0, null, ru3Var, new oz8(zz8VarT0, u1fVar, null), 1));
                messagesListWidget.t0().G(u1fVar.c, u1fVar.a, null);
                return jueVar;
            case 1:
                FrameLayout frameLayout = (FrameLayout) obj;
                k77[] k77VarArr2 = MessagesListWidget.b1;
                EndlessRecyclerView2 endlessRecyclerView2 = new EndlessRecyclerView2(frameLayout.getContext(), null, 6);
                endlessRecyclerView2.setId(a7a.Q);
                endlessRecyclerView2.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                endlessRecyclerView2.setLayoutManager(messagesListWidget.n0());
                uw8 uw8Var = messagesListWidget.E0;
                endlessRecyclerView2.setAdapter(uw8Var);
                endlessRecyclerView2.setHasFixedSize(true);
                endlessRecyclerView2.setItemAnimator(null);
                endlessRecyclerView2.setThreshold(20);
                endlessRecyclerView2.setIgnoreRefreshingFlagsForScrollEvent(true);
                endlessRecyclerView2.setPager(new mb1(16, messagesListWidget));
                endlessRecyclerView2.m(messagesListWidget.Q0);
                endlessRecyclerView2.m(messagesListWidget.R0);
                endlessRecyclerView2.m(messagesListWidget.S0);
                endlessRecyclerView2.k(new i87(i2, messagesListWidget));
                d04 d04Var = new d04(new b09(messagesListWidget, i));
                messagesListWidget.K0 = d04Var;
                ryd rydVar = new ryd(endlessRecyclerView2, uw8Var, d04Var);
                endlessRecyclerView2.j(rydVar);
                messagesListWidget.L0 = rydVar;
                wue wueVar = new wue(uw8Var, endlessRecyclerView2);
                endlessRecyclerView2.j(wueVar);
                messagesListWidget.J0 = wueVar;
                c7e c7eVar = new c7e(xv8.a.getAccessor().d(cn0.class), new WeakReference(endlessRecyclerView2), messagesListWidget.requireActivity(), new a09(messagesListWidget, 7), new b09(messagesListWidget, 5));
                messagesListWidget.C0 = c7eVar;
                d19 d19Var = new d19(messagesListWidget, c7eVar);
                messagesListWidget.D0 = d19Var;
                d19Var.i(endlessRecyclerView2);
                urd.B(new z9((Object) messagesListWidget, continuation, 23, false), endlessRecyclerView2);
                frameLayout.addView(endlessRecyclerView2);
                frameLayout.addView(messagesListWidget.m0());
                k77 k77Var = MessagesListWidget.b1[13];
                frameLayout.addView((dzb) messagesListWidget.Y0.getValue());
                zoc zocVar = new zoc(frameLayout.getContext());
                zocVar.setId(a7a.R);
                zocVar.setOnClickListener(new b09(messagesListWidget, 3));
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                layoutParams.setMargins(((ViewGroup.MarginLayoutParams) layoutParams).leftMargin, ((ViewGroup.MarginLayoutParams) layoutParams).topMargin, a24.X(6 * dh4.c().getDisplayMetrics().density), a24.X(4 * dh4.c().getDisplayMetrics().density));
                layoutParams.gravity = 8388693;
                frameLayout.addView(zocVar, layoutParams);
                return jueVar;
            case 2:
                long jLongValue = ((Long) obj).longValue();
                k77[] k77VarArr3 = MessagesListWidget.b1;
                messagesListWidget.t0().E(jLongValue);
                return jueVar;
            case 3:
                k77[] k77VarArr4 = MessagesListWidget.b1;
                int iOrdinal = ((toc) obj).ordinal();
                if (iOrdinal == 0) {
                    MessageModel messageModelK = messagesListWidget.E0.K(messagesListWidget.q0().getLinearLayoutManager().Y0());
                    if (messageModelK != null) {
                        zz8 zz8VarT02 = messagesListWidget.t0();
                        zz8VarT02.K(xs7.D(zz8VarT02.a, zz8VarT02.G0, ru3Var, new iz8(zz8VarT02, messageModelK, null)));
                    }
                } else if (iOrdinal == 1) {
                    zz8 zz8VarT03 = messagesListWidget.t0();
                    zz8VarT03.K(xs7.D(zz8VarT03.a, zz8VarT03.G0, ru3Var, new ny8(zz8VarT03, null)));
                } else {
                    if (iOrdinal != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    zz8 zz8VarT04 = messagesListWidget.t0();
                    zz8VarT04.K(xs7.D(zz8VarT04.a, zz8VarT04.G0, ru3Var, new fz8(zz8VarT04, null)));
                }
                return jueVar;
            case 4:
                MessageModel messageModelK2 = messagesListWidget.E0.K(((Integer) obj).intValue());
                CharSequence charSequence = messageModelK2 != null ? messageModelK2.Y : null;
                if (charSequence == null || charSequence.length() == 0) {
                    return null;
                }
                return charSequence;
            default:
                int iIntValue = ((Integer) obj).intValue();
                k77[] k77VarArr5 = MessagesListWidget.b1;
                messagesListWidget.u0();
                MessageModel messageModelK3 = messagesListWidget.E0.K(iIntValue);
                if (messageModelK3 != null) {
                    nx8 nx8VarR0 = messagesListWidget.r0();
                    nx8VarR0.getClass();
                    taf.o(nx8VarR0.x0, new lx8(messageModelK3.a));
                }
                return jueVar;
        }
    }
}
