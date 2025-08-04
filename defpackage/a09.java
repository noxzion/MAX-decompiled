package defpackage;

import android.app.Application;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import one.me.messages.list.loader.MessageModel;
import one.me.messages.list.ui.MessagesListWidget;
import one.me.messages.list.ui.recycler.MessagesLayoutManager;
import ru.ok.tamtam.android.prefs.PmsKey;

/* loaded from: classes2.dex */
public final /* synthetic */ class a09 implements s16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ MessagesListWidget b;

    public /* synthetic */ a09(MessagesListWidget messagesListWidget, int i) {
        this.a = i;
        this.b = messagesListWidget;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        boolean z = false;
        MessagesListWidget messagesListWidget = this.b;
        switch (this.a) {
            case 0:
                k77[] k77VarArr = MessagesListWidget.b1;
                return Boolean.valueOf(messagesListWidget.t0().A().d());
            case 1:
                k77[] k77VarArr2 = MessagesListWidget.b1;
                return new ij5((Application) xv8.a.getAccessor().c(Application.class), new b09(messagesListWidget, 2));
            case 2:
                k77[] k77VarArr3 = MessagesListWidget.b1;
                return new cx8(messagesListWidget.q0(), new a09(messagesListWidget, 5));
            case 3:
                k77[] k77VarArr4 = MessagesListWidget.b1;
                a09 a09Var = new a09(messagesListWidget, 4);
                vqc vqcVar = (vqc) ((xzc) xv8.a.getAccessor().c(xzc.class));
                vqcVar.getClass();
                int iO = (int) vqcVar.o(PmsKey.f80msggetreactionspagesize, 40);
                return new d2b(a09Var, iO > 0 ? iO : 40, ((pyb) messagesListWidget.p0().q().n.getValue()).compareTo(pyb.b) >= 0, (qf3) messagesListWidget.p0().q().o.getValue());
            case 4:
                k77[] k77VarArr5 = MessagesListWidget.b1;
                List list = ((tw8) messagesListWidget.t0().s1.getValue()).a;
                ArrayList arrayList = new ArrayList(q23.H(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(Long.valueOf(((MessageModel) it.next()).b));
                }
                return arrayList;
            case 5:
                k77[] k77VarArr6 = MessagesListWidget.b1;
                if ((((tw8) messagesListWidget.t0().s1.getValue()).b || ((tw8) messagesListWidget.t0().s1.getValue()).c) && !messagesListWidget.q0().O0()) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 6:
                k77[] k77VarArr7 = MessagesListWidget.b1;
                return messagesListWidget.getRouter();
            case 7:
                k77[] k77VarArr8 = MessagesListWidget.b1;
                zz8 zz8VarT0 = messagesListWidget.t0();
                i22 i22Var = (i22) zz8VarT0.r1.a.getValue();
                if (i22Var != null && (zz8VarT0.A().d() || !i22Var.R(((gn8) zz8VarT0.K0.getValue()).g()) || !i22Var.b.g())) {
                    z = true;
                }
                return Boolean.valueOf(!z);
            case 8:
                k77[] k77VarArr9 = MessagesListWidget.b1;
                messagesListWidget.getContext();
                return new MessagesLayoutManager();
            case 9:
                k77[] k77VarArr10 = MessagesListWidget.b1;
                return new f29(messagesListWidget.q0(), messagesListWidget.t0().b, messagesListWidget.t0().A1, messagesListWidget.E0, messagesListWidget.r0());
            case 10:
                k77[] k77VarArr11 = MessagesListWidget.b1;
                FrameLayout frameLayout = new FrameLayout(messagesListWidget.getContext());
                frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                return frameLayout;
            case 11:
                k77[] k77VarArr12 = MessagesListWidget.b1;
                dzb dzbVar = new dzb(messagesListWidget.getContext());
                dzbVar.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                return dzbVar;
            default:
                k77[] k77VarArr13 = MessagesListWidget.b1;
                return new we1(new r7e(new a09(messagesListWidget, 6)), new jrf(messagesListWidget, 0));
        }
    }
}
