package defpackage;

import android.view.View;
import one.me.members.list.MembersListWidget;
import one.me.profileedit.screens.changelink.ProfileChangeLinkScreen;

/* loaded from: classes2.dex */
public final /* synthetic */ class e12 implements u16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ u16 b;

    public /* synthetic */ e12(int i, u16 u16Var) {
        this.a = i;
        this.b = u16Var;
    }

    @Override // defpackage.u16
    public final Object invoke(Object obj) {
        jue jueVar = jue.a;
        u16 u16Var = this.b;
        switch (this.a) {
            case 0:
                u16Var.invoke((CharSequence) obj);
                break;
            case 1:
                u16Var.invoke((String) obj);
                break;
            case 2:
                break;
            case 3:
                Integer num = (Integer) obj;
                num.intValue();
                k77[] k77VarArr = MembersListWidget.H0;
                break;
            case 4:
                Integer num2 = (Integer) obj;
                num2.intValue();
                k77[] k77VarArr2 = MembersListWidget.H0;
                ei8 ei8Var = (ei8) u16Var.invoke(num2);
                break;
            case 5:
                k77[] k77VarArr3 = ProfileChangeLinkScreen.z0;
                u16Var.invoke((View) obj);
                break;
            default:
                k77[] k77VarArr4 = ProfileChangeLinkScreen.z0;
                u16Var.invoke((View) obj);
                break;
        }
        return jueVar;
    }
}
