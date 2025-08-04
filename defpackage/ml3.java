package defpackage;

import android.view.View;
import one.me.contactlist.ContactListWidget;

/* loaded from: classes.dex */
public final /* synthetic */ class ml3 implements u16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ContactListWidget b;

    public /* synthetic */ ml3(ContactListWidget contactListWidget, int i) {
        this.a = i;
        this.b = contactListWidget;
    }

    @Override // defpackage.u16
    public final Object invoke(Object obj) {
        jue jueVar = jue.a;
        ContactListWidget contactListWidget = this.b;
        switch (this.a) {
            case 0:
                int iIntValue = ((Integer) obj).intValue();
                int iJ = contactListWidget.x0.j();
                cpf cpfVar = contactListWidget.X;
                int iJ2 = cpfVar.j() + iJ;
                cpf cpfVar2 = contactListWidget.Z;
                int iJ3 = cpfVar2.j() + iJ2;
                int iJ4 = contactListWidget.w0.j();
                CharSequence charSequenceM0 = contactListWidget.m0();
                if (!(true ^ (charSequenceM0 == null || charSequenceM0.length() == 0)) && iIntValue >= iJ && iIntValue >= iJ4) {
                    if (iIntValue >= iJ2) {
                        if (iIntValue < iJ3) {
                            break;
                        }
                    } else {
                        break;
                    }
                }
                break;
            case 1:
                k77[] k77VarArr = ContactListWidget.S0;
                pfa.a(1).j((View) obj).e(contactListWidget.H0).b().build().q(contactListWidget);
                break;
            default:
                k77[] k77VarArr2 = ContactListWidget.S0;
                contactListWidget.getRouter().B(contactListWidget);
                break;
        }
        return jueVar;
    }
}
