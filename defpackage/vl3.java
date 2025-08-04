package defpackage;

import kotlin.coroutines.Continuation;
import one.me.contactlist.ContactListWidget;

/* loaded from: classes.dex */
public final class vl3 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ContactListWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vl3(ContactListWidget contactListWidget, Continuation continuation) {
        super(2, continuation);
        this.Y = contactListWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        vl3 vl3Var = (vl3) n((mge) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        vl3Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        vl3 vl3Var = new vl3(this.Y, continuation);
        vl3Var.X = obj;
        return vl3Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        mge mgeVar = (mge) this.X;
        ContactListWidget contactListWidget = this.Y;
        CharSequence charSequenceA = mgeVar.a(contactListWidget.getContext());
        String string = charSequenceA != null ? charSequenceA.toString() : null;
        if (string == null) {
            string = "";
        }
        raa searchView = contactListWidget.n0().getSearchView();
        if (searchView != null) {
            searchView.setSearchHint(string);
        }
        return jue.a;
    }
}
