package defpackage;

import kotlin.coroutines.Continuation;
import one.me.chats.picker.members.PickerMembersListWidget;
import one.me.sdk.lists.widgets.EndlessRecyclerView2;

/* loaded from: classes.dex */
public final class gua extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ PickerMembersListWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gua(PickerMembersListWidget pickerMembersListWidget, Continuation continuation) {
        super(2, continuation);
        this.Y = pickerMembersListWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        gua guaVar = (gua) n((String) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        guaVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        gua guaVar = new gua(this.Y, continuation);
        guaVar.X = obj;
        return guaVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        String str = (String) this.X;
        PickerMembersListWidget pickerMembersListWidget = this.Y;
        if (str == null || h0e.c0(str)) {
            k77[] k77VarArr = PickerMembersListWidget.B0;
            f6c adapter = pickerMembersListWidget.o0().getAdapter();
            gra graVar = pickerMembersListWidget.Y;
            if (!hhd.f(adapter, graVar)) {
                ibe ibeVar = pickerMembersListWidget.y0;
                if (ibeVar != null) {
                    ibeVar.B(pickerMembersListWidget.o0());
                }
                pickerMembersListWidget.o0().M0(graVar, false);
                pickerMembersListWidget.y0 = gp0.l(pickerMembersListWidget.o0());
                if (pickerMembersListWidget.m0()) {
                    EndlessRecyclerView2 endlessRecyclerView2O0 = pickerMembersListWidget.o0();
                    xj6 xj6Var = pickerMembersListWidget.z0;
                    if (xj6Var != null) {
                        endlessRecyclerView2O0.p0(xj6Var);
                    }
                    pickerMembersListWidget.z0 = null;
                    ryd rydVar = pickerMembersListWidget.A0;
                    if (rydVar != null) {
                        endlessRecyclerView2O0.p0(rydVar);
                    }
                    pickerMembersListWidget.A0 = null;
                    pickerMembersListWidget.l0(pickerMembersListWidget.o0());
                }
            }
        } else {
            k77[] k77VarArr2 = PickerMembersListWidget.B0;
            f6c adapter2 = pickerMembersListWidget.o0().getAdapter();
            gra graVar2 = pickerMembersListWidget.Z;
            if (!hhd.f(adapter2, graVar2)) {
                ibe ibeVar2 = pickerMembersListWidget.y0;
                if (ibeVar2 != null) {
                    ibeVar2.B(pickerMembersListWidget.o0());
                }
                pickerMembersListWidget.o0().M0(graVar2, false);
                pickerMembersListWidget.y0 = gp0.l(pickerMembersListWidget.o0());
                if (pickerMembersListWidget.m0()) {
                    EndlessRecyclerView2 endlessRecyclerView2O02 = pickerMembersListWidget.o0();
                    xj6 xj6Var2 = pickerMembersListWidget.z0;
                    if (xj6Var2 != null) {
                        endlessRecyclerView2O02.p0(xj6Var2);
                    }
                    pickerMembersListWidget.z0 = null;
                    ryd rydVar2 = pickerMembersListWidget.A0;
                    if (rydVar2 != null) {
                        endlessRecyclerView2O02.p0(rydVar2);
                    }
                    pickerMembersListWidget.A0 = null;
                }
            }
        }
        return jue.a;
    }
}
