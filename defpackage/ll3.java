package defpackage;

import kotlin.NoWhenBranchMatchedException;
import one.me.contactlist.ContactListWidget;
import one.me.sdk.lists.widgets.EndlessRecyclerView2;

/* loaded from: classes.dex */
public final /* synthetic */ class ll3 implements s16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ContactListWidget b;

    public /* synthetic */ ll3(ContactListWidget contactListWidget, int i) {
        this.a = i;
        this.b = contactListWidget;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        int i = 6;
        hea heaVar = null;
        ql3 ql3Var = ql3.a;
        int i2 = 1;
        int i3 = 2;
        ContactListWidget contactListWidget = this.b;
        switch (this.a) {
            case 0:
                k77[] k77VarArr = ContactListWidget.S0;
                k77 k77Var = k77VarArr[7];
                if (((Boolean) contactListWidget.P0.a(contactListWidget)).booleanValue()) {
                    ((EndlessRecyclerView2) contactListWidget.F0.T0(contactListWidget, k77VarArr[2])).x0(0);
                    k77 k77Var2 = k77VarArr[7];
                    contactListWidget.P0.b(contactListWidget, Boolean.FALSE);
                }
                return jue.a;
            case 1:
                k77[] k77VarArr2 = ContactListWidget.S0;
                return Boolean.valueOf(((bk3) contactListWidget.o0().B0.a.getValue()).b());
            case 2:
                k77[] k77VarArr3 = ContactListWidget.S0;
                return contactListWidget.getRouter();
            case 3:
                k77[] k77VarArr4 = ContactListWidget.S0;
                nea neaVar = new nea(contactListWidget.getContext(), 6);
                neaVar.setId(p2a.t);
                int iOrdinal = contactListWidget.o0().b.ordinal();
                if (iOrdinal == 0) {
                    neaVar.setForm(fea.a);
                    neaVar.setTitle(ltb.contact_list_call_contact_title);
                } else {
                    if (iOrdinal != 1) {
                        throw new NoWhenBranchMatchedException();
                    }
                    neaVar.setForm(fea.b);
                    neaVar.setTitle(cic.O);
                }
                if (rl3.$EnumSwitchMapping$1[contactListWidget.o0().b.ordinal()] == 1) {
                    neaVar.setLeftActions(new vda(new ml3(contactListWidget, i3)));
                }
                iea ieaVar = new iea(new mb1(i, contactListWidget));
                int iOrdinal2 = contactListWidget.o0().b.ordinal();
                if (iOrdinal2 != 0) {
                    if (iOrdinal2 != 1) {
                        throw new NoWhenBranchMatchedException();
                    }
                    heaVar = new hea(phc.M0, 0, new ml3(contactListWidget, i2), 14);
                }
                neaVar.setRightActions(new aea(ieaVar, heaVar));
                raa searchView = neaVar.getSearchView();
                if (searchView != null) {
                    searchView.setSearchHint(d8.u(neaVar.getContext(), q2a.j));
                    if (contactListWidget.p0()) {
                        searchView.setExpandWithAnimation(false);
                        searchView.d();
                        searchView.setExpandWithAnimation(true);
                        searchView.setSearchText(contactListWidget.m0());
                    }
                }
                return neaVar;
            case 4:
                k77[] k77VarArr5 = ContactListWidget.S0;
                return new ul3(contactListWidget);
            case 5:
                k77[] k77VarArr6 = ContactListWidget.S0;
                ql3 ql3Var2 = contactListWidget.o0().b;
                ql3Var2.getClass();
                return new xf0(ql3Var2 == ql3Var ? zf0.a.getAccessor().d(wn3.class) : zf0.a.getAccessor().d(kp3.class), ((Boolean) contactListWidget.C0.getValue()).booleanValue(), new ll3(contactListWidget, i2), 14);
            case 6:
                k77[] k77VarArr7 = ContactListWidget.S0;
                return new hba(contactListWidget);
            case 7:
                k77[] k77VarArr8 = ContactListWidget.S0;
                return new we1(new r7e(new ll3(contactListWidget, i3)), new jrf(contactListWidget, 0));
            default:
                k77[] k77VarArr9 = ContactListWidget.S0;
                ql3 ql3Var3 = contactListWidget.o0().b;
                ql3Var3.getClass();
                if (ql3Var3 == ql3Var) {
                    return mnc.CALL_NEW_CALL;
                }
                return null;
        }
    }
}
