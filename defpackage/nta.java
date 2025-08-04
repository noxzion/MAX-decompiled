package defpackage;

import java.util.Set;
import one.me.chats.picker.contacts.PickerContactsListWidget;

/* loaded from: classes.dex */
public final /* synthetic */ class nta implements u16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ PickerContactsListWidget b;

    public /* synthetic */ nta(PickerContactsListWidget pickerContactsListWidget, int i) {
        this.a = i;
        this.b = pickerContactsListWidget;
    }

    @Override // defpackage.u16
    public final Object invoke(Object obj) {
        ira iraVar;
        int i = this.a;
        int iIntValue = ((Integer) obj).intValue();
        switch (i) {
            case 0:
                PickerContactsListWidget pickerContactsListWidget = this.b;
                int iJ = pickerContactsListWidget.Z.j();
                gra graVar = pickerContactsListWidget.X;
                int iJ2 = graVar.j() + iJ;
                CharSequence charSequence = (CharSequence) pickerContactsListWidget.m0().y0.a.getValue();
                if (!(!(charSequence == null || charSequence.length() == 0)) && iIntValue >= iJ && iIntValue < iJ2 && (iraVar = (ira) graVar.G(iIntValue - iJ)) != null) {
                    return iraVar.c;
                }
                return null;
            case 1:
                PickerContactsListWidget pickerContactsListWidget2 = this.b;
                int iJ3 = pickerContactsListWidget2.Z.j();
                int iJ4 = pickerContactsListWidget2.X.j() + iJ3;
                CharSequence charSequence2 = (CharSequence) pickerContactsListWidget2.m0().y0.a.getValue();
                boolean z = false;
                if ((!(charSequence2 == null || charSequence2.length() == 0)) || (iIntValue >= iJ3 && iIntValue < iJ4)) {
                    z = true;
                }
                return Boolean.valueOf(z);
            default:
                PickerContactsListWidget pickerContactsListWidget3 = this.b;
                int iJ5 = pickerContactsListWidget3.Z.j();
                gra graVar2 = pickerContactsListWidget3.X;
                int iJ6 = graVar2.j() + iJ5;
                CharSequence charSequence3 = (CharSequence) pickerContactsListWidget3.m0().y0.a.getValue();
                ira iraVar2 = (charSequence3 == null || charSequence3.length() == 0) ^ true ? (ira) pickerContactsListWidget3.Y.G(iIntValue) : (iIntValue >= iJ5 && iIntValue < iJ6) ? (ira) graVar2.G(iIntValue - iJ5) : null;
                return Boolean.valueOf(iraVar2 != null ? ((Set) pickerContactsListWidget3.m0().Z.a.getValue()).contains(Long.valueOf(iraVar2.a)) : false);
        }
    }
}
