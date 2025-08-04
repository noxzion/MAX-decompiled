package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import kotlin.coroutines.Continuation;
import one.me.chats.picker.contacts.PickerContactsListWidget;

/* loaded from: classes.dex */
public final class sta extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ PickerContactsListWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sta(PickerContactsListWidget pickerContactsListWidget, Continuation continuation) {
        super(2, continuation);
        this.Y = pickerContactsListWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        sta staVar = (sta) n((String) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        staVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        sta staVar = new sta(this.Y, continuation);
        staVar.X = obj;
        return staVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        boolean zC0 = h0e.c0((String) this.X);
        PickerContactsListWidget pickerContactsListWidget = this.Y;
        if (zC0) {
            k77[] k77VarArr = PickerContactsListWidget.C0;
            f6c adapter = pickerContactsListWidget.n0().getAdapter();
            t93 t93Var = pickerContactsListWidget.w0;
            if (!hhd.f(adapter, t93Var)) {
                ibe ibeVar = pickerContactsListWidget.z0;
                if (ibeVar != null) {
                    ibeVar.B(pickerContactsListWidget.n0());
                }
                pickerContactsListWidget.n0().setAdapter(t93Var);
                pickerContactsListWidget.z0 = gp0.l(pickerContactsListWidget.n0());
                RecyclerView recyclerViewN0 = pickerContactsListWidget.n0();
                xj6 xj6Var = pickerContactsListWidget.A0;
                if (xj6Var != null) {
                    recyclerViewN0.p0(xj6Var);
                }
                pickerContactsListWidget.A0 = null;
                ryd rydVar = pickerContactsListWidget.B0;
                if (rydVar != null) {
                    recyclerViewN0.p0(rydVar);
                }
                pickerContactsListWidget.B0 = null;
                pickerContactsListWidget.l0(pickerContactsListWidget.n0());
            }
        } else {
            k77[] k77VarArr2 = PickerContactsListWidget.C0;
            f6c adapter2 = pickerContactsListWidget.n0().getAdapter();
            gra graVar = pickerContactsListWidget.Y;
            if (!hhd.f(adapter2, graVar)) {
                ibe ibeVar2 = pickerContactsListWidget.z0;
                if (ibeVar2 != null) {
                    ibeVar2.B(pickerContactsListWidget.n0());
                }
                pickerContactsListWidget.n0().setAdapter(graVar);
                pickerContactsListWidget.z0 = gp0.l(pickerContactsListWidget.n0());
                RecyclerView recyclerViewN02 = pickerContactsListWidget.n0();
                xj6 xj6Var2 = pickerContactsListWidget.A0;
                if (xj6Var2 != null) {
                    recyclerViewN02.p0(xj6Var2);
                }
                pickerContactsListWidget.A0 = null;
                ryd rydVar2 = pickerContactsListWidget.B0;
                if (rydVar2 != null) {
                    recyclerViewN02.p0(rydVar2);
                }
                pickerContactsListWidget.B0 = null;
            }
        }
        return jue.a;
    }
}
