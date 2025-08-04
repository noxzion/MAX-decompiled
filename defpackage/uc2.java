package defpackage;

import android.view.View;
import java.util.Collection;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import one.me.profile.screens.media.ChatMediaListWidget;

/* loaded from: classes2.dex */
public final class uc2 extends l5e implements i26 {
    public final /* synthetic */ ChatMediaListWidget X;
    public final /* synthetic */ rh8 Y;
    public final /* synthetic */ View Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uc2(ChatMediaListWidget chatMediaListWidget, rh8 rh8Var, View view, Continuation continuation) {
        super(2, continuation);
        this.X = chatMediaListWidget;
        this.Y = rh8Var;
        this.Z = view;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        uc2 uc2Var = (uc2) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        uc2Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new uc2(this.X, this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        Collection collectionA;
        int i;
        wx3.H(obj);
        ChatMediaListWidget chatMediaListWidget = this.X;
        rh8 rh8Var = this.Y;
        chatMediaListWidget.a = rh8Var;
        mq3 mq3VarJ = pfa.a(1).a().j(this.Z);
        gf2 gf2VarM0 = chatMediaListWidget.m0();
        gf2VarM0.getClass();
        boolean z = rh8Var instanceof oh8;
        r7e r7eVar = gf2VarM0.K0;
        if (z) {
            gb2 gb2Var = (gb2) r7eVar.getValue();
            gb2Var.getClass();
            lg7 lg7VarC = hwf.c();
            lg7VarC.add((pq3) gb2Var.b.getValue());
            lg7VarC.add(gb2.a(l8a.v1));
            lg7VarC.add((pq3) gb2Var.a.getValue());
            collectionA = hwf.a(lg7VarC);
        } else if (rh8Var instanceof ph8) {
            gb2 gb2Var2 = (gb2) r7eVar.getValue();
            gb2Var2.getClass();
            lg7 lg7VarC2 = hwf.c();
            lg7VarC2.add(new pq3(j8a.V, new hge(l8a.s1), Integer.valueOf(l9a.e), (Integer) null, 20));
            lg7VarC2.add(new pq3(j8a.c0, new hge(l8a.D1), Integer.valueOf(l9a.z), (Integer) null, 20));
            lg7VarC2.add((pq3) gb2Var2.b.getValue());
            lg7VarC2.add(gb2.a(l8a.x1));
            lg7VarC2.add((pq3) gb2Var2.a.getValue());
            collectionA = hwf.a(lg7VarC2);
        } else {
            boolean z2 = rh8Var instanceof qh8;
            if (z2) {
                gb2 gb2Var3 = (gb2) r7eVar.getValue();
                gb2Var3.getClass();
                if (z2) {
                    qh8 qh8Var = (qh8) rh8Var;
                    int iT = hr1.t(qh8Var.X);
                    if (iT == 0) {
                        i = l8a.y1;
                    } else if (iT == 1) {
                        i = l8a.z1;
                    } else {
                        if (iT != 2) {
                            throw new NoWhenBranchMatchedException();
                        }
                        i = l8a.w1;
                    }
                    lg7 lg7VarC3 = hwf.c();
                    lg7VarC3.add(new pq3(j8a.b0, new hge(l8a.C1), Integer.valueOf(l9a.f), (Integer) null, 20));
                    lg7VarC3.add((pq3) gb2Var3.b.getValue());
                    lg7VarC3.add(gb2.a(i));
                    if (!qh8Var.w0) {
                        lg7VarC3.add((pq3) gb2Var3.a.getValue());
                    }
                    collectionA = hwf.a(lg7VarC3);
                } else {
                    collectionA = hw4.a;
                }
            } else {
                if (!(rh8Var instanceof jh8)) {
                    throw new NoWhenBranchMatchedException();
                }
                gb2 gb2Var4 = (gb2) r7eVar.getValue();
                gb2Var4.getClass();
                lg7 lg7VarC4 = hwf.c();
                lg7VarC4.add((pq3) gb2Var4.b.getValue());
                lg7VarC4.add(gb2.a(l8a.u1));
                lg7VarC4.add((pq3) gb2Var4.a.getValue());
                collectionA = hwf.a(lg7VarC4);
            }
        }
        mq3VarJ.e(collectionA).build().q(chatMediaListWidget);
        return jue.a;
    }
}
