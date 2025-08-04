package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import kotlin.coroutines.Continuation;
import one.me.profile.screens.addadmins.fromcontacts.AdminsFromContactsScreen;
import one.me.sdk.uikit.common.views.EmptySearchView;

/* loaded from: classes2.dex */
public final class sb extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ AdminsFromContactsScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sb(Continuation continuation, AdminsFromContactsScreen adminsFromContactsScreen) {
        super(2, continuation);
        this.Y = adminsFromContactsScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        sb sbVar = (sb) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        sbVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        sb sbVar = new sb(continuation, this.Y);
        sbVar.X = obj;
        return sbVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        List list = (List) this.X;
        k77[] k77VarArr = AdminsFromContactsScreen.y0;
        AdminsFromContactsScreen adminsFromContactsScreen = this.Y;
        boolean zQ = ((cc) adminsFromContactsScreen.c.getValue()).q();
        if (zQ) {
            RecyclerView recyclerViewM0 = adminsFromContactsScreen.m0();
            ryd rydVar = adminsFromContactsScreen.Z;
            if (rydVar != null) {
                recyclerViewM0.p0(rydVar);
            }
            adminsFromContactsScreen.Z = null;
        } else {
            RecyclerView recyclerViewM02 = adminsFromContactsScreen.m0();
            ryd rydVar2 = adminsFromContactsScreen.Z;
            if (rydVar2 != null) {
                recyclerViewM02.p0(rydVar2);
            }
            adminsFromContactsScreen.Z = null;
            adminsFromContactsScreen.l0(adminsFromContactsScreen.m0());
        }
        boolean z = zQ && list.isEmpty();
        ((EmptySearchView) adminsFromContactsScreen.X.T0(adminsFromContactsScreen, AdminsFromContactsScreen.y0[2])).setVisibility(z ? 0 : 8);
        adminsFromContactsScreen.m0().setVisibility(z ^ true ? 0 : 8);
        adminsFromContactsScreen.x0.E(list);
        return jue.a;
    }
}
